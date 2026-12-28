"""Build a local OCI archive from one tracked revision, without registry writes."""
import argparse
import json
from pathlib import Path
import re
import subprocess
import sys
import tarfile
import tempfile

ROOT = Path(__file__).resolve().parents[1]

def output(*args, cwd=ROOT):
    return subprocess.check_output(args, cwd=cwd, text=True).strip()

def main():
    parser = argparse.ArgumentParser()
    parser.add_argument("repository", help="Registry/repository without a tag")
    parser.add_argument("--platform", default="linux/amd64", choices=["linux/amd64", "linux/arm64"])
    args = parser.parse_args()
    if not re.fullmatch(r"[a-z0-9.-]+(?::\d+)?/[a-z0-9._/-]+", args.repository):
        parser.error("Expected registry/repository")
    if output("git", "status", "--porcelain"):
        parser.error("Commit the release inputs first")
    revision = output("git", "rev-parse", "HEAD")
    dest = ROOT / "target" / revision
    dest.mkdir(parents=True, exist_ok=True)
    with tempfile.TemporaryDirectory() as tmp:
        folder = Path(tmp)
        archive = folder / "source.tar"
        source = folder / "source"
        subprocess.run(["git", "archive", "-o", archive, revision, "src", "scripts", "Dockerfile",
                        ".dockerignore", "pom.xml"], cwd=ROOT, check=True)
        with tarfile.open(archive) as tar:
            tar.extractall(source, filter="data")
        subprocess.run([sys.executable, "scripts/check_image_inputs.py"], cwd=source, check=True)
        fingerprint = output(sys.executable, "scripts/run_local_parallel.py", "--framework-fingerprint", cwd=source)
        meta = folder / "metadata.json"
        tag = args.repository + ":" + revision
        subprocess.run(["docker", "buildx", "build", "--platform", args.platform, "-t", tag,
                        "--build-arg", "VCS_REF=" + revision,
                        "--build-arg", "FRAMEWORK_SOURCE_SHA256=" + fingerprint,
                        "--metadata-file", meta, "--output", f"type=oci,dest={dest / 'tests.tar'}", "."],
                       cwd=source, check=True)
        digest = json.loads(meta.read_text())["containerimage.digest"]
        if not re.fullmatch(r"sha256:[a-f0-9]{64}", digest):
            raise ValueError("Missing OCI manifest digest")
        with tarfile.open(dest / "tests.tar") as tar:
            if not any(m["digest"] == digest for m in json.load(tar.extractfile("index.json"))["manifests"]):
                raise ValueError("Unexpected OCI archive digest")
        manifest = dict(tag=tag, revision=revision, sourceSha256=fingerprint, platform=args.platform,
                        image=args.repository + "@" + digest, executionVersion=1)
        (dest / "release.json").write_text(json.dumps(manifest, indent=2) + "\n")
        print(dest / "release.json")

if __name__ == "__main__":
    main()
