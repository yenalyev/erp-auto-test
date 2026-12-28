from pathlib import Path
from tempfile import TemporaryDirectory
from unittest import TestCase
from unittest.mock import patch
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
        for state,hours in (("failed",48), ("retained",168), ("abandoned",24), ("active",24)):
            self.assertFalse(self.row(state,hours-1))
            self.assertTrue(self.row(state,hours))
            self.assertFalse(self.row(state,hours,busy=True))
            self.assertFalse(self.row(state,hours,pinned=True))
        self.assertFalse(self.row("unrecognised",9999))
        self.assertTrue(self.row("success",0))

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
        name = "erp-pilot-"+self.owner+"-1-pg"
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
