"""Extract only nsp-output UUID-scoped objects from this exact run's redacted responses."""
import json
import re
import sys
from pathlib import Path

run=Path(sys.argv[1])
objects=[]
for f in (run/'allure-results').glob('*-attachment.txt'):
    text=f.read_text(encoding='utf-8',errors='replace')
    if 'nsp-output-' not in text: continue
    for match in re.finditer(r'(?m)^[\[{]',text):
        try: root,_=json.JSONDecoder().raw_decode(text[match.start():])
        except ValueError: continue
        def walk(value):
            if isinstance(value,dict):
                name=value.get('name','')
                product=value.get('product','')
                if value.get('id') and (re.match(r'^nsp-output-[0-9a-f-]{36}',name) or re.match(r'^nsp-output-[0-9a-f-]{36}',product)):
                    objects.append(value)
                for child in value.values():walk(child)
            elif isinstance(value,list):
                for child in value:walk(child)
        walk(root)
        break
dest=Path(sys.argv[2]); dest.write_text(json.dumps(objects,ensure_ascii=False,indent=2),encoding='utf-8')
print(json.dumps(dict(objects=len(objects),path=str(dest))))
