"""Reject credential-bearing inputs without printing any matched text."""
import re
import sys
from pathlib import Path

SECRET = r"[\w.-]+(?:password|secret|api[.-]token)"
ASSIGN = re.compile(rf"^[ \t]*{SECRET}[ \t]*[:=][ \t]*\S", re.I | re.M)
DEFAULT = re.compile(rf'@Key\("{SECRET}"\)\s*@DefaultValue\("[^"]+', re.I)
PRIVATE = re.compile(r"-----BEGIN (?:[A-Z0-9]+ )*PRIVATE KEY-----")

def check(root):
    failures = []
    for path in (root / "src").rglob("*"):
        if path.is_symlink() or path.name.startswith(".env") or path.name == "google-credentials.json" or path.suffix in (".pem", ".key", ".p12"):
            failures.append(path)
        elif path.is_file():
            text = path.read_text(encoding="utf-8", errors="ignore")
            if PRIVATE.search(text) or DEFAULT.search(text) or (path.suffix == ".properties" and ASSIGN.search(text)):
                failures.append(path)
    for path in failures:
        print("Unsafe image input:", path.relative_to(root), file=sys.stderr)
    if failures:
        raise SystemExit(1)

if __name__ == "__main__":
    check(Path(__file__).resolve().parents[1])
