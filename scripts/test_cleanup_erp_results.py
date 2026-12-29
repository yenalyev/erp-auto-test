import json
import os
from pathlib import Path
from tempfile import TemporaryDirectory
import time
from types import SimpleNamespace
import unittest
import uuid

import cleanup_erp_results as er


class ResultRetention(unittest.TestCase):
    def setUp(self):
        temp = TemporaryDirectory(dir=Path(__file__).resolve().parent)
        self.addCleanup(temp.cleanup)
        self.root = Path(temp.name).resolve() / "target"
        self.root.mkdir()
        self.registry = self.root.parent / "registry"
        (self.registry / "runs").mkdir(parents=True)
        self.now = time.time() + er.AGE + 3600
        self.name = f"{uuid.uuid4()}-result.json"

    def file(self, relative, text="x"):
        path = self.root / relative
        path.parent.mkdir(parents=True, exist_ok=True)
        path.write_text(text, encoding="utf-8")
        return path

    def test_seven_full_days_and_both_dates(self):
        for created, changed, expected in [(99, 99, True), (100, 99, False), (99, 100, False)]:
            info = SimpleNamespace(st_birthtime=created, st_ctime=0, st_mtime=changed)
            self.assertEqual(er.old(info, 100), expected)
        self.assertEqual(er.AGE, 604800)

    def test_preview_and_allowlist(self):
        expired = [self.file(name) for name in (
            "allure-results/" + self.name, f"custom/{uuid.uuid4()}-attachment.png",
            f"custom/{uuid.uuid4()}-container.json", "surefire-reports/TEST-Example.xml",
            "nested/surefire-1/testng-results.xml")]
        keep = [self.file(name) for name in (
            "report.md", "summary.json", "manifest.json", "tests.log", "testng-results.xml",
            "backup/" + self.name, "src/" + self.name, "surefire-reports/notes.txt",
            "allure-results/manual.png", "local-parallel/restore.log", "dev.dump")]
        recent = self.file(f"custom/{uuid.uuid4()}-result.json")
        os.utime(recent, (self.now, self.now))
        preview = er.cleanup(self.root, self.registry, self.now)
        self.assertEqual(preview["eligible"], len(expired))
        self.assertTrue(all(f.exists() for f in expired))
        result = er.cleanup(self.root, self.registry, self.now, apply=True)
        self.assertEqual(result["removed"], len(expired))
        self.assertFalse(any(f.exists() for f in expired))
        self.assertTrue(all(f.exists() for f in keep + [recent]))
        self.assertEqual(er.cleanup(self.root, self.registry, self.now, True)["removed"], 0)

    def test_only_finished_unprotected_workers(self):
        for state in ("active", "pinned", "incomplete", "just-finished", "finished"):
            run = str(uuid.uuid4())
            base = Path("local-parallel") / run
            if state != "incomplete":
                summary = self.file(base / "summary.json")
            if state == "pinned":
                (self.registry / "policy.json").write_text(json.dumps({"pins": ["run:" + run]}))
            if state in ("active", "just-finished"):
                (self.registry / "runs" / (run + ".json")).write_text(json.dumps({
                    "state": "active" if state == "active" else "failed",
                    "lastUsed": 0 if state == "active" else self.now}))
            log = self.file(base / "worker-1/maven.log")
            artifact = self.file(base / "worker-1/allure-results" / self.name)
            er.cleanup(self.root, self.registry, self.now, True)
            self.assertEqual(log.exists(), state != "finished")
            self.assertEqual(artifact.exists(), state != "finished")
            if state != "incomplete":
                self.assertTrue(summary.exists())

    def test_redirect_is_ignored(self):
        outside = self.file(Path("../outside") / self.name)
        link = self.root / "linked"
        if os.name == "nt":
            import _winapi
            try:
                _winapi.CreateJunction(str(outside.parent.resolve()), str(link))
            except PermissionError:
                self.skipTest("Windows sandbox does not permit directory junctions")
        else:
            link.symlink_to(outside.parent.resolve(), target_is_directory=True)
        er.cleanup(self.root, self.registry, self.now, True)
        self.assertTrue(outside.exists())
        with self.assertRaises(ValueError):
            er.cleanup(link, self.registry, self.now, True)


if __name__ == "__main__":
    unittest.main()
