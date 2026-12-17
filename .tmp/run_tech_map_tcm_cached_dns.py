"""Run the existing TCM procedure with process-local DNS caching.

The endpoint, HTTP Host, tokens, requests and readback checks are unchanged.
Avoid repeated slow mDNS resolution of tcm.local during one execution only.
"""
import functools
import runpy
import socket
import sys
from pathlib import Path

socket.getaddrinfo = functools.lru_cache(maxsize=32)(socket.getaddrinfo)
root = Path(__file__).resolve().parents[1]
script = root / 'scripts/sync_tcm_tech_map_excel.py'
sys.path.insert(0, str(script.parent))
sys.argv[0] = str(script)
runpy.run_path(str(script), run_name='__main__')
