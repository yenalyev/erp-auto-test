import json
from collections import Counter
from pathlib import Path
from tempfile import TemporaryDirectory
from threading import Barrier, Event
from types import SimpleNamespace
import unittest
from unittest.mock import Mock, patch
import uuid
import xml.etree.ElementTree as etree

from run_local_parallel import (REPOSITORY, REGRESSION_SUITE, Run, allow_nameless_worker_profiles,
                                historical_class_durations, main, plan_regression, write_json)


class BackendReadinessTest(unittest.TestCase):
    def test_two_workers_wait_for_migrations_but_reject_unhealthy_backend(self):
        run = Run.__new__(Run)
        run.args = SimpleNamespace(workers=2)
        run.wait = Mock(return_value={"status": "DOWN"})
        with self.assertRaisesRegex(RuntimeError, "ERP backend health is not UP"):
            run.verify_products({}, "unused", "unused")
        run.wait.assert_called_once()
        self.assertEqual(run.wait.call_args.args[0], "ERP backend")
        self.assertGreaterEqual(run.wait.call_args.kwargs["seconds"], 300)


class EquipmentMigrationTest(unittest.TestCase):
    def test_isolated_migrations_use_manifest_commit_and_keep_failures(self):
        with TemporaryDirectory() as tmp:
            root = Path(tmp)
            worker = {"folder": root}
            run = Run.__new__(Run)
            run.check_cancel = Mock()
            run.args = SimpleNamespace(equipment_backend_repo=root)
            run.manifest = {"aut": {"backend": {"commit": "a" * 40}}}
            xml = root / "job.xml"
            with patch("run_local_parallel.subprocess.run") as execute:
                for body in ("<suite/>", "<suite>FixtureDryRunListener EquipmentAssignmentMigrationTest</suite>"):
                    xml.write_text(body, encoding="utf-8")
                    self.assertEqual(run.equipment_migrations(xml, worker, 1), [])
                execute.assert_not_called()
                xml.write_text('<class name="com.erp.tests.functional.equipment.EquipmentAssignmentMigrationTest"/>',
                               encoding="utf-8")
                execute.return_value.returncode = 1
                args = run.equipment_migrations(xml, worker, 2)
                self.assertEqual(execute.call_count, 3)
                for call in execute.call_args_list:
                    self.assertEqual(call.args[0][-2:], ["-Revision", "a" * 40])
                self.assertIn("-Dequipment.migration.results=/artifacts/equipment-migrations-2", args)
                self.assertEqual((root / "equipment-migrations-2" /
                                  "test-equipment-assignment-backfill.ps1.exit").read_text(), "1")


class WorkerPreparationTest(unittest.TestCase):
    def test_worker_user_profile_preserves_custom_fields_and_verification(self):
        provider_type = "org.keycloak.userprofile.UserProfileProvider"
        config_key = "kc.user.profile.config"
        profile = {
            "attributes": [
                {"name": "firstName", "required": {"roles": ["user"]},
                 "validations": {"length": {"max": 255}}},
                {"name": "lastName", "required": {"roles": ["user"]}},
                {"name": "email", "required": {"roles": ["user"]}, "validations": {"email": {}}},
                {"name": "team", "required": {"roles": ["admin"]}},
            ],
            "groups": [{"name": "custom"}],
        }
        config = {config_key: [json.dumps(profile)], "custom-setting": ["on"]}
        action = {"alias": "VERIFY_PROFILE", "enabled": True}
        realm = {"components": {provider_type: [
            {"providerId": "declarative-user-profile", "config": config},
        ]}, "requiredActions": [action]}

        allow_nameless_worker_profiles(realm)

        for attribute in profile["attributes"][:2]:
            del attribute["required"]
        self.assertEqual(json.loads(config[config_key][0]), profile)
        self.assertEqual(config["custom-setting"], ["on"])
        self.assertEqual(realm["requiredActions"], [action])

    def test_minimal_realm_keeps_required_email_and_name_validators(self):
        realm = {}
        allow_nameless_worker_profiles(realm)
        profile, = realm["components"]["org.keycloak.userprofile.UserProfileProvider"]
        self.assertEqual(profile["providerId"], "declarative-user-profile")
        attributes = json.loads(profile["config"]["kc.user.profile.config"][0])["attributes"]
        by_name = {attribute["name"]: attribute for attribute in attributes}
        self.assertEqual(by_name["email"]["required"], {"roles": ["user"]})
        for name in ("firstName", "lastName"):
            self.assertNotIn("required", by_name[name])
            self.assertIn("person-name-prohibited-characters", by_name[name]["validations"])

    def test_retries_atomic_json_replace_on_windows_sharing_error(self):
        with TemporaryDirectory() as folder:
            destination = Path(folder) / "progress.json"
            shared_file = PermissionError("File is temporarily locked")
            shared_file.winerror = 5
            with patch.object(type(destination), "replace", side_effect=[shared_file, None]) as replace:
                write_json(destination, {"phase": "TESTS"})
            self.assertEqual(replace.call_count, 2)

    def test_cli_enables_cached_seed_for_regression(self):
        arguments = ["run_local_parallel.py", "--suite", "regression", "--workers", "4",
                     "--cache-db-seed", "--restore-jobs", "2", "--manifest", "manifest.json",
                     "--dump", "dev.dump", "--realm", "realm.json", "--output", "target/run"]
        with (patch("run_local_parallel.sys.argv", arguments), patch("run_local_parallel.signal.signal"),
              patch("erp_resources.managed_run"), patch("run_local_parallel.Run") as runner):
            main()
            self.assertTrue(runner.call_args.args[0].cache_database_seed)
            self.assertEqual(runner.call_args.args[0].restore_jobs, 2)

    def test_regression_worker_count_and_nonempty_assignments(self):
        for count in (1, 4, 12, 2**31-1):
            with self.subTest(count=count):
                run = self.make_run(workers=count, startup_workers=10)
                run.snapshot()
                data = json.loads((run.output / "progress.json").read_text(encoding="utf-8"))
                self.assertEqual(data["requestedWorkers"], count)
                blocks = run.regression_plan["testBlocks"]
                self.assertEqual(data["plannedWorkers"], min(count, blocks))
                self.assertEqual(len(run.workers), min(count, blocks))
                self.assertEqual(run.startup_concurrency, min(10, count, blocks))
                self.assertTrue(all(w["testBlocks"] for w in run.workers))
                self.assertEqual(sum(len(w["testBlocks"]) for w in run.workers), blocks)
        for count in (0, -1):
            with self.assertRaises(ValueError):
                plan_regression(REPOSITORY, count)

    def test_cli_only_accepts_positive_regression_worker_counts(self):
        base = ["parallel", "--manifest", "manifest", "--dump", "dump", "--realm", "realm", "--output", "out"]
        with (patch("run_local_parallel.signal.signal"), patch("erp_resources.managed_run"),
              patch("run_local_parallel.Run") as runner):
            with patch("run_local_parallel.sys.argv", base + ["--workers", "12", "--startup-workers", "6"]):
                main()
                self.assertEqual(runner.call_args.args[0].workers, 12)
                self.assertEqual(runner.call_args.args[0].suite, "regression")
            for option in (["--workers","0"], ["--workers","-1"], ["--workers","1.5"], ["--suite","pilot"]):
                with patch("run_local_parallel.sys.argv", base + option), patch("sys.stderr"), self.assertRaises(SystemExit):
                    main()
            runner.assert_called_once()

    def make_run(self, startup_workers=2, keep_workers=False, dynamic_dispatch=False, workers=3):
        folder = TemporaryDirectory()
        self.addCleanup(folder.cleanup)
        root = Path(folder.name)
        (root / "test-cache").mkdir()
        self.enterContext(patch("erp_resources.ROOT", root / "test-cache"))
        manifest = root / "manifest.json"
        manifest.write_text('{"aut": {}}', encoding="utf-8")
        run = Run(SimpleNamespace(
            workers=workers, startup_workers=startup_workers, suite="regression", run_id=str(uuid.uuid4()),
            timeout=30, keep_workers_on_cancel=keep_workers, output=root / "run", manifest=manifest,
            dynamic_dispatch=dynamic_dispatch,
        ))
        run.validate_inputs = Mock()
        run.reuse_candidates = Mock(return_value={})
        run.verify_isolation = Mock()
        run.cleanup = Mock()
        run.collect = Mock()
        return run

    def make_dynamic_run(self):
        run = self.make_run(dynamic_dispatch=True)
        run.prepare = lambda worker: worker.update(state="READY")
        run.dynamic_jobs = [{"id": index, "state": "QUEUED", "testBlocks": [f"test-{index}"],
                            "classDeclarations": 1, "estimatedDurationMs": 1000, "suiteXml": "<suite />",
                            "afterJob": 1 if index == 5 else None} for index in range(1, 6)]
        return run

    @staticmethod
    def write_report(worker, index, passed=0, failed=0, skipped=0, configuration_failure=False):
        folder = worker["folder"] / f"surefire-{index}"
        folder.mkdir()
        config = '<test-method is-config="true" status="FAIL" />' if configuration_failure else ""
        (folder / "testng-results.xml").write_text(
            f'<testng-results total="{passed + failed + skipped}" passed="{passed}" failed="{failed}" '
            f'skipped="{skipped}"><suite>{config}</suite></testng-results>', encoding="utf-8",
        )

    def test_dynamic_plan_preserves_declarations_and_known_order(self):
        _, plan = plan_regression(REPOSITORY, 4, dynamic=True)
        master = etree.parse(REPOSITORY / REGRESSION_SUITE).getroot()

        def classes(suite):
            return Counter((block.attrib["name"], etree.tostring(node, encoding="unicode").strip())
                           for block in suite.findall("test") for node in block.findall("./classes/class"))

        expected = classes(master)
        actual = Counter()
        duplicate_class_jobs = []
        for job in plan["jobs"]:
            shard = etree.fromstring(job["suiteXml"])
            actual.update(classes(shard))
            self.assertEqual(shard.attrib, master.attrib)
            self.assertEqual([node.attrib for node in shard.findall("./listeners/listener")],
                             [node.attrib for node in master.findall("./listeners/listener")])
            if "RelocationAmountSeparatorsUiTest" in job["suiteXml"]:
                duplicate_class_jobs.append(job)
        self.assertEqual(actual, expected)
        self.assertEqual(len(duplicate_class_jobs), 1)
        self.assertGreater(sum("UI Relocation" in job["testBlocks"] for job in plan["jobs"]), 1)
        dictionary = plan["jobs"][0]
        self.assertEqual(dictionary["testBlocks"], ["Dictionary API"])
        for job in plan["jobs"]:
            if {"Inventory API", "UI Inventory"}.intersection(job["testBlocks"]):
                self.assertEqual(job["afterJob"], dictionary["id"])

    def test_dynamic_snapshot_does_not_iterate_live_jobs(self):
        class Job(dict):
            def items(self):
                raise RuntimeError("Job changed size during iteration")

        run = self.make_dynamic_run()
        run.dynamic_jobs = [Job(id=1, state="TESTS", suiteXml="<suite />")]
        snapshot, = run.job_snapshots()
        run.dynamic_jobs[0]["state"] = "COMPLETED"
        self.assertEqual(snapshot, {"id": 1, "state": "TESTS"})

    def test_dynamic_dispatch_reuses_free_workers_and_collects_each_result(self):
        run = self.make_dynamic_run()
        timeline = []
        reports = {1: {"passed": 1}, 2: {"failed": 1}, 3: {"passed": 1, "configuration_failure": True},
                   4: {"skipped": 2}, 5: {"passed": 2}}
        run.collect = lambda: Run.collect(run)

        def launch(worker, suite, index, suite_file):
            job_id = worker["activeJob"]["id"]
            timeline.append(("start", job_id, worker["name"]))
            self.assertTrue(suite_file.is_file())
            worker["state"] = "TESTS"
            write_json(worker["folder"] / f"progress-{index}.json", {"passed": 99})
            self.write_report(worker, index, **reports[job_id])
            allure = worker["folder"] / "allure-results"
            allure.mkdir(exist_ok=True)
            (allure / f"{uuid.uuid4()}-result.json").write_text("{}", encoding="utf-8")
            with (worker["folder"] / "tcm-results.jsonl").open("a", encoding="utf-8") as outbox:
                outbox.write(json.dumps({"remoteRunId": run.args.run_id}) + "\n")
                outbox.write(json.dumps({"testCaseId": f"TC-{job_id}"}) + "\n")
            waits = iter([None, None, None] if job_id == 1 else [])

            def poll():
                if next(waits, False) is None:
                    return None
                timeline.append(("finish", job_id, worker["name"]))
                return int(job_id in (2, 3))

            return Mock(poll=poll)

        run.launch = launch
        with patch("run_local_parallel.time.sleep"):
            self.assertEqual(run.execute(), 1)
        starts = {job: worker for action, job, worker in timeline if action == "start"}
        self.assertEqual(Counter(job for action, job, _ in timeline if action == "start"), Counter(range(1, 6)))
        self.assertEqual(starts[2], starts[4])
        self.assertLess(timeline.index(("start", 4, starts[4])), timeline.index(("finish", 1, starts[1])))
        self.assertLess(timeline.index(("finish", 1, starts[1])), timeline.index(("start", 5, starts[5])))
        summary = read_summary(run)
        self.assertEqual({key: summary[key] for key in ("total", "passed", "failed", "skipped", "configurationFailures")},
                         {"total": 7, "passed": 4, "failed": 1, "skipped": 2, "configurationFailures": 1})
        self.assertEqual(len(list((run.output / "target" / "allure-results").glob("*-result.json"))), 5)
        cases = (run.output / "tcm-results.jsonl").read_text(encoding="utf-8").splitlines()
        self.assertEqual({json.loads(line)["testCaseId"] for line in cases}, {f"TC-{job}" for job in range(1, 6)})

    def test_dynamic_dispatch_retires_worker_with_missing_report(self):
        run = self.make_dynamic_run()

        def launch(worker, suite, index, suite_file):
            job_id = worker["activeJob"]["id"]
            if job_id == 2:
                write_json(worker["folder"] / f"progress-{index}.json", {"passed": 8, "completed": 8})
                return Mock(poll=Mock(return_value=125))
            self.write_report(worker, index, passed=1)
            return Mock(poll=Mock(return_value=0))

        run.launch = launch
        self.assertEqual(run.execute(), 1)
        summary = read_summary(run)
        broken = next(job for job in summary["jobs"] if job["id"] == 2)
        self.assertEqual(broken["state"], "INFRA_ERROR")
        self.assertEqual(broken["partialProgress"], {"passed": 8, "completed": 8})
        self.assertEqual(summary["passed"], 4)
        self.assertEqual([job["id"] for job in summary["jobs"] if job["worker"] == broken["worker"]], [2])

    def test_dynamic_dispatch_preserves_unstarted_jobs_after_file_failure(self):
        for broken_workers in (1, 3):
            with self.subTest(broken_workers=broken_workers):
                run = self.make_dynamic_run()
                write_text = type(run.output).write_text

                def reject_files(path, *args, **kwargs):
                    if (path.name.startswith("regression-job-")
                            and int(path.parent.name.split("-")[-1]) <= broken_workers):
                        raise OSError("Worker could not create the suite XML")
                    return write_text(path, *args, **kwargs)

                def launch(worker, suite, index, suite_file):
                    self.write_report(worker, index, passed=1)
                    return Mock(poll=Mock(return_value=0))

                run.launch = launch
                with patch.object(type(run.output), "write_text", reject_files):
                    self.assertEqual(run.execute(), 1)
                summary = read_summary(run)
                if broken_workers == 1:
                    self.assertEqual(summary["passed"], 5)
                    self.assertTrue(all(job["state"] == "COMPLETED" for job in summary["jobs"]))
                else:
                    self.assertIn("No healthy worker", summary["error"])
                    self.assertTrue(all(job["state"] == "ABORTED" for job in summary["jobs"]))

    def test_dynamic_cancellation_preserves_reports_and_marks_undispatched_jobs(self):
        run = self.make_dynamic_run()

        def launch(worker, suite, index, suite_file):
            if worker["activeJob"]["id"] == 1:
                self.write_report(worker, index, passed=1)

            def poll():
                (run.output / "cancel.requested").touch()
                return None

            return Mock(poll=poll)

        run.launch = launch
        with patch("run_local_parallel.time.sleep"):
            self.assertEqual(run.execute(), 130)
        summary = read_summary(run)
        self.assertEqual(summary["passed"], 1)
        self.assertTrue(all(job["state"] == "CANCELLED" for job in summary["jobs"]))
        self.assertEqual(sum("worker" in job for job in summary["jobs"]), 3)

    def test_database_seed_is_reused_for_the_same_dump(self):
        run = self.make_run()
        run.manifest.update(seedSha256="a" * 64, schemaVersion=212)
        run.images = {"postgres": "sha256:" + "b" * 64}
        volume = f"erp-pilot-{run.args.run_id}-db-seed-pg"

        def build(key, record):
            write_json(record, {"resourceRunId": run.args.run_id})
            return volume

        run.build_database_seed = Mock(side_effect=build)
        run.prepare_database_seed()
        self.assertEqual(run.database_seed_state, "CACHE_BUILT")

        with patch("run_local_parallel.docker", side_effect=[volume,"ready"]):
            run.prepare_database_seed()

        self.assertEqual(run.database_seed_state, "CACHE_HIT")
        self.assertEqual(run.database_seed_volume, volume)
        run.build_database_seed.assert_called_once()

    def test_uses_completed_local_testng_reports_for_sharding(self):
        run = self.make_run()
        for worker in run.workers[:2]:
            report = worker["folder"] / "surefire-1" / "testng-results.xml"
            report.parent.mkdir()
            report.write_text(
                f'<testng-results><class name="{worker["name"]}">'
                '<test-method duration-ms="1234" /></class></testng-results>', encoding="utf-8",
            )
        write_json(run.output / "summary.json", {
            "suite": "regression",
            "workers": [{"name": "worker-1", "state": "COMPLETED", "completed": 1},
                        {"name": "worker-2", "state": "INFRA_ERROR", "completed": 1}],
        })

        self.assertEqual(historical_class_durations(run.output, run.output.parent), {"worker-1": 1234})

    def test_single_startup_slot_prepares_workers_in_order(self):
        run = self.make_run(startup_workers=1)
        run.prepare = Mock()

        run.prepare_workers()

        self.assertEqual([call.args[0]["name"] for call in run.prepare.call_args_list],
                         ["worker-1", "worker-2", "worker-3"])

    def test_prepares_fresh_and_retained_stacks_before_starting_tests(self):
        run = self.make_run()
        retained = {"resourceRunId": str(uuid.uuid4())}
        run.reuse_candidates.return_value = {"worker-2": retained}
        first_pair_started = Event()
        first_pair = Barrier(2, action=first_pair_started.set, timeout=5)

        def prepare(worker):
            if worker["name"] == "worker-1":
                first_pair.wait()
            else:
                self.assertTrue(first_pair_started.is_set())
            worker["state"] = "READY"

        def attach(worker, entry):
            self.assertIs(entry, retained)
            first_pair.wait()
            worker["state"] = "READY"

        def verify_isolation():
            self.assertEqual([worker["state"] for worker in run.workers], ["READY"] * 3)

        def tests():
            run.verify_isolation.assert_called_once()
            for worker in run.workers:
                worker.update(state="COMPLETED", exitCode=0)

        run.prepare = prepare
        run.attach = attach
        run.verify_isolation.side_effect = verify_isolation
        run.tests = tests

        self.assertEqual(run.execute(), 0)
        summary = json.loads((run.output / "summary.json").read_text(encoding="utf-8"))
        self.assertEqual(summary["startupConcurrency"], 2)
        self.assertIsNotNone(summary["preparationSeconds"])
        self.assertTrue(all(worker["preparationSeconds"] is not None for worker in summary["workers"]))

    def test_failure_and_cancellation_drain_active_workers_before_cleanup(self):
        for cancelled, enabled in ((False, False), (False, True), (True, False), (True, True)):
            with self.subTest(cancelled=cancelled, maintenance=enabled):
                run = self.make_run(keep_workers=True)
                write_json(run.output.parent / "test-cache" / "policy.json", {"enabled": enabled})
                first_pair = Barrier(2, timeout=5)
                peer_finished = Event()

                def prepare(worker):
                    self.assertIn(worker["name"], ("worker-1", "worker-2"))
                    worker["state"] = "RESTORE_DATABASE"
                    first_pair.wait()
                    if worker["name"] == "worker-1":
                        if cancelled:
                            (run.output / "cancel.requested").touch()
                            run.check_cancel()
                        raise RuntimeError("Restore failed")
                    try:
                        self.assertTrue(run.stop_preparation.wait(5))
                        run.check_cancel()
                        self.fail("Worker continued after startup ended")
                    finally:
                        peer_finished.set()

                run.prepare = Mock(side_effect=prepare)
                run.tests = Mock()
                run.cleanup.side_effect = lambda preserve: self.assertTrue(peer_finished.is_set())

                self.assertEqual(run.execute(), 130 if cancelled else 1)
                self.assertEqual(run.error, "Run cancelled" if cancelled else "Restore failed")
                self.assertEqual(run.prepare.call_count, 2)
                run.verify_isolation.assert_not_called()
                run.tests.assert_not_called()
                run.cleanup.assert_called_once_with(preserve=cancelled or enabled)
                self.assertEqual(run.workers[2]["state"], "CANCELLED" if cancelled else "ABORTED")


def read_summary(run):
    return json.loads((run.output / "summary.json").read_text(encoding="utf-8"))


if __name__ == "__main__":
    unittest.main()
