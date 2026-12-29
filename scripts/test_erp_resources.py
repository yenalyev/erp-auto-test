from pathlib import Path
from tempfile import TemporaryDirectory
from types import SimpleNamespace
from unittest import TestCase
from unittest.mock import Mock, call, patch
import time
import uuid
import erp_resources as er


class MaintenanceTests(TestCase):
    def setUp(self):
        temp = TemporaryDirectory()
        self.addCleanup(temp.cleanup)
        root = patch.object(er, "ROOT", Path(temp.name))
        root.start()
        self.addCleanup(root.stop)
        self.owner = str(uuid.uuid4())
        self.now = int(time.time())
        self.policy = er.DEFAULTS | {"enabled": True}
        er.write(er.ROOT / "policy.json", self.policy)

    def row(self, state, hours, busy=False, pinned=False):
        key = "run:" + self.owner
        item = dict(id=key, owner=self.owner, seed=None, busy=busy, created=1)
        er.write(er.state_file(self.owner), dict(state=state, lastUsed=self.now-hours*3600))
        er.classify({key:item}, self.policy | {"pins":[key] if pinned else []}, self.now)
        return item["eligible"]

    def test_ttl_and_guards(self):
        for state,hours in (("retained",168), ("abandoned",24), ("active",24)):
            self.assertFalse(self.row(state,hours-1))
            self.assertTrue(self.row(state,hours))
            self.assertFalse(self.row(state,hours,busy=True))
            self.assertFalse(self.row(state,hours,pinned=True))
        self.assertFalse(self.row("unrecognised",9999))
        self.assertTrue(self.row("success",0))

    def test_only_latest_stopped_failure_survives(self):
        self.assertFalse(self.row("failed", 9999))
        groups = {}
        for age in (3, 1, 4, 2):
            owner = str(uuid.uuid4())
            er.write(er.state_file(owner), dict(state="failed", lastUsed=self.now-age))
            key = "run:" + owner
            groups[key] = dict(id=key, owner=owner, seed=None, busy=age == 2, created=1)
        newest_free, pinned, older_free, busy = groups
        policy = self.policy | {"pins": [pinned]}
        er.classify(groups, policy, self.now)
        self.assertEqual([older_free], [k for k, item in groups.items() if item["eligible"]])
        self.assertEqual("failed", groups[newest_free]["reason"])
        self.assertEqual("pinned", groups[pinned]["reason"])
        self.assertEqual("busy", groups[busy]["reason"])
        er.write(er.state_file(groups[older_free]["owner"]), dict(state="failed", lastUsed=self.now))
        er.classify(groups, policy, self.now)
        self.assertEqual([newest_free], [k for k, item in groups.items() if item["eligible"]])

    def test_legacy_failure_hours_are_retired(self):
        legacy = self.policy | {"failedHours": 48}
        er.write(er.ROOT / "policy.json", legacy)
        self.assertEqual(self.policy, er.settings())
        er.maintain(dict(action="configure", policy=legacy))
        self.assertEqual(self.policy, er.read(er.ROOT / "policy.json"))

    def test_stale_selection(self):
        with patch.object(er,"scan",return_value={}), patch.object(er,"docker",return_value="Docker Desktop"):
            with self.assertRaises(ValueError):
                er.maintain(dict(action="apply",preview="invalid",selected=["run:"+self.owner]))

    def test_run_lock(self):
        self.row("active",0)
        with patch.object(er,"docker",return_value="Docker Desktop"):
            with self.assertRaises(RuntimeError):
                er.maintain(dict(action="daily"))
        with er.gate():
            with self.assertRaises(RuntimeError):
                with er.gate(timeout=0):
                    self.fail("concurrent lock")

    def test_unknown_volume_and_external_reference(self):
        name = "erp-pilot-"+self.owner+"-123-pg"
        labels = {er.OWNER:self.owner}
        volume = dict(Name=name,Labels=labels,CreatedAt="2026-01-01T00:00:00Z", Driver="local")
        outsider = dict(Name="other",Mounts=[dict(Type="volume",Name=name)],Image="img",Config={})
        with patch.object(er,"docker",return_value=""), patch.object(er,"inspect",
                side_effect=[[outsider],[],[volume,volume | dict(Name="tcm-local_tcm_pgdata", Labels={})]]):
            groups,_ = er.inventory()
        self.assertEqual(list(groups),["run:"+self.owner])
        self.assertTrue(groups["run:"+self.owner]["busy"])

    def test_pressure_and_invalid_thresholds(self):
        with patch.object(er,"disk_info",return_value=dict(level="critical",dockerFree=None)):
            with self.assertRaises(RuntimeError):
                er.check_space("regression")
            er.check_space("pilot")
        with self.assertRaises(ValueError):
            er.validate(self.policy | {"warnGiB":12})

    def test_seed_rotation(self):
        items = {}
        for age in (1, 2, 3):
            owner, seed = str(uuid.uuid4()), str(age)*64
            key = "seed:" + owner
            er.write(er.ROOT/"seed-use"/(owner+".json"),dict(key=seed,lastUsed=self.now-age))
            er.write(er.ROOT/"seeds"/(seed+".json"),dict(resourceRunId=owner))
            items[key]=dict(id=key,owner=owner,seed=seed,busy=False,created=1)
        er.classify(items,self.policy,self.now)
        self.assertEqual([False,False,True],[v["eligible"] for v in items.values()])

    def test_daily_once(self):
        request=dict(day="2026-12-28",hour=7)
        with patch.object(er,"maintain",return_value={"ok":True}) as perform:
            er.tick(request)
            er.tick(request)
            perform.assert_called_once_with(dict(action="daily"))

    def test_protected_image_and_versions(self):
        images = [dict(Id="sha256:"+str(n)*64,RepoTags=[f"tcm-local-tcm:before-2026120{n}-110000"],
                       Created="2026-12-28T00:00:00Z") for n in range(1,6)]
        with patch.object(er,"docker",return_value=""), patch.object(er,"inspect",return_value=images):
            items = er.image_groups(self.policy, {images[0]["Id"]}, self.now)
        self.assertEqual([i["name"] if "name" in i else i["members"][0][1] for i in items.values() if i["eligible"]],
                         [images[1]["RepoTags"][0]])


class FinishCleanupTests(TestCase):
    """Exercise the shared registry, actual gate, classifier and journal, never a real daemon."""
    def setUp(self):
        temp = self.enterContext(TemporaryDirectory())
        self.enterContext(patch.object(er, "ROOT", Path(temp)))
        self.enterContext(patch.dict(er.os.environ, {"ERP_IN_RUNNER": ""}))
        self.docker = self.enterContext(patch.object(er, "docker", return_value="Docker Desktop"))
        self.enterContext(patch.object(er, "disk_info", return_value={"level": "ok", "dockerFree": None}))
        self.enterContext(patch.object(er, "sizes", return_value={}))
        self.groups = {}
        self.enterContext(patch.object(er, "inventory", return_value=(self.groups, set())))
        self.policy = er.DEFAULTS | {"enabled": True}
        er.write(er.ROOT / "policy.json", self.policy)
        self.request = dict(day="2026-12-29", hour=11, finished=False)
        er.write(er.ROOT / "schedule.json", dict(at=int(time.time()), daily=self.request["day"]))

    def environment(self, state="failed", age=60, busy=False):
        owner = str(uuid.uuid4())
        if state:
            er.write(er.state_file(owner), dict(state=state, lastUsed=time.time()-age))
        base = f"erp-pilot-{owner}-1"
        members = [("container", base+"-postgres", "db-"+owner, "date"),
                   ("network", base, "net-"+owner, "date"),
                   ("volume", base+"-pg", base+"-pg", "date")]
        key = "run:" + owner
        self.groups[key] = dict(id=key, owner=owner, seed=None, created=1, busy=busy, members=members)
        return owner

    def run_stub(self, owner, code):
        return SimpleNamespace(args=SimpleNamespace(run_id=owner), reuse_workers_from=None,
                               keep_workers_on_cancel=False, suite_name="regression",
                               execute=Mock(return_value=code))

    def test_cli_rotates_only_old_stopped_environments_after_recording_result(self):
        old = self.environment()
        pinned = self.environment()
        self.environment(busy=True)
        self.environment("retained")
        self.environment("unknown")
        self.environment("abandoned", age=100*86400)
        er.write(er.ROOT / "policy.json", self.policy | {"pins": ["run:" + pinned]})
        latest = self.environment(None)
        self.assertEqual(er.managed_run(self.run_stub(latest, 1)), 1)
        self.assertEqual(er.read(er.state_file(latest))["state"], "failed")
        self.assertEqual(self.docker.call_args_list, [
            call("info", "--format", "{{.OperatingSystem}}"),
            call("container", "rm", "db-"+old),
            call("network", "rm", "net-"+old),
            call("volume", "rm", f"erp-pilot-{old}-1-pg")])
        event, = er.command(dict(action="events"))["events"]
        self.assertEqual((event["action"], event["actor"], event["errors"]), ("finished", "Local CLI", []))
        self.assertEqual(er.tick(self.request)["skipped"], "not due")
        self.assertEqual(er.maintain(dict(action="finished"))["skipped"], "already checked")

    def test_legacy_cli_completion_observed_without_runner_queue_change(self):
        self.environment(age=200)
        self.environment(age=100)
        active = self.environment("active")
        self.assertEqual(er.tick(self.request)["skipped"], "disabled or active")
        self.docker.assert_not_called()
        er.write(er.state_file(active), dict(state="failed", lastUsed=time.time()))
        result = er.tick(self.request)
        self.assertEqual(result["action"], "finished")
        self.assertEqual(len(result["removed"]), 6)
        self.assertFalse(any(active in name for name in result["removed"]))
        self.assertIsNone(er.pending_finish())

    def test_overlapping_runs_defer_until_last_finishes_even_if_successful(self):
        oldest = self.environment(age=500)
        active = self.environment("active", age=0)
        latest = self.environment(None)
        er.managed_run(self.run_stub(latest, 1))
        self.docker.assert_not_called()
        self.assertIsNotNone(er.pending_finish())
        del self.groups["run:" + active]
        er.write(er.state_file(active), dict(state="success", lastUsed=time.time()))
        self.assertEqual(len(er.tick(self.request)["removed"]), 3)
        self.docker.assert_any_call("container", "rm", "db-"+oldest)

    def test_cleanup_errors_preserve_exit_and_are_retried(self):
        self.environment(age=200)
        self.environment(age=100)
        with patch.object(er, "remove_environment", side_effect=RuntimeError("changed")), patch("sys.stderr"):
            self.assertEqual(er.managed_run(self.run_stub(str(uuid.uuid4()), 0)), 0)
        self.assertIsNotNone(er.pending_finish())
        self.assertEqual(len(er.tick(self.request)["removed"]), 3)
        self.assertIsNone(er.pending_finish())

    def test_disabled_and_queue_managed_runs_do_not_start_inline_cleanup(self):
        er.write(er.ROOT / "policy.json", self.policy | {"enabled": False})
        er.managed_run(self.run_stub(str(uuid.uuid4()), 1))
        er.write(er.ROOT / "policy.json", self.policy)
        with patch.dict(er.os.environ, {"ERP_IN_RUNNER": "true"}):
            er.managed_run(self.run_stub(str(uuid.uuid4()), 1))
        self.docker.assert_not_called()
