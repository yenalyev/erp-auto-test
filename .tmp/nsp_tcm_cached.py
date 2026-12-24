import sys, socket, runpy
from pathlib import Path
original = socket.getaddrinfo
cache = {}
def resolve(host, port, *args, **kwargs):
    if host != 'tcm.local':
        return original(host, port, *args, **kwargs)
    key = (host, port, args, tuple(sorted(kwargs.items())))
    if key not in cache:
        cache[key] = original(host, port, *args, **kwargs)
    return cache[key]
socket.getaddrinfo = resolve
sys.path.insert(0, str(Path('scripts').resolve()))
sys.argv = ['scripts/sync_tcm_nsp_stock_options.py', *sys.argv[1:]]
runpy.run_path(sys.argv[0], run_name='__main__')
