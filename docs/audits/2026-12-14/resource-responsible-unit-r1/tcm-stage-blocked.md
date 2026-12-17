# Stage TCM недоступний

Endpoint: http://localhost:18100, project 1. Повторна перевірка з мережевим доступом 2026-12-14.

```text
Traceback (most recent call last):
  File "C:\Users\gigam\IdeaProjects\erp-auto-test\scripts\sync_tcm_resource_responsible_unit.py", line 114, in <module>
    else: sync(a.environment)
          ~~~~^^^^^^^^^^^^^^^
  File "C:\Users\gigam\IdeaProjects\erp-auto-test\scripts\sync_tcm_resource_responsible_unit.py", line 72, in sync
    configure(); c=client(environment); result=core.sync(c)
                                               ~~~~~~~~~^^^
  File "C:\Users\gigam\IdeaProjects\erp-auto-test\scripts\sync_tcm_relocation_batch_accounting.py", line 336, in sync
    existing_feature = client.get_optional(feature_path)
  File "C:\Users\gigam\IdeaProjects\erp-auto-test\scripts\sync_tcm_relocation_batch_accounting.py", line 308, in get_optional
    return self.request("GET", path)
           ~~~~~~~~~~~~^^^^^^^^^^^^^
  File "C:\Users\gigam\IdeaProjects\erp-auto-test\scripts\sync_tcm_resource_responsible_unit.py", line 37, in request
    self.connection.request(method,path,body=data,headers={'X-TCM-Ai-Token':self.token,'Accept':'application/json','Content-Type':'application/json; charset=utf-8'})
    ~~~~~~~~~~~~~~~~~~~~~~~^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^
  File "C:\Python314\Lib\http\client.py", line 1358, in request
    self._send_request(method, url, body, headers, encode_chunked)
    ~~~~~~~~~~~~~~~~~~^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^
  File "C:\Python314\Lib\http\client.py", line 1404, in _send_request
    self.endheaders(body, encode_chunked=encode_chunked)
    ~~~~~~~~~~~~~~~^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^
  File "C:\Python314\Lib\http\client.py", line 1353, in endheaders
    self._send_output(message_body, encode_chunked=encode_chunked)
    ~~~~~~~~~~~~~~~~~^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^
  File "C:\Python314\Lib\http\client.py", line 1113, in _send_output
    self.send(msg)
    ~~~~~~~~~^^^^^
  File "C:\Python314\Lib\http\client.py", line 1057, in send
    self.connect()
    ~~~~~~~~~~~~^^
  File "C:\Python314\Lib\http\client.py", line 1023, in connect
    self.sock = self._create_connection(
                ~~~~~~~~~~~~~~~~~~~~~~~^
        (self.host,self.port), self.timeout, self.source_address)
        ^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^
  File "C:\Python314\Lib\socket.py", line 870, in create_connection
    raise exceptions[0]
  File "C:\Python314\Lib\socket.py", line 855, in create_connection
    sock.connect(sa)
    ~~~~~~~~~~~~^^^^
ConnectionRefusedError: [WinError 10061] No connection could be made because the target machine actively refused it

```

Не синхронізовано REQ-RES-SERVICE, 8 AC, 11 кейсів, оновлення документації експорту та фактичні прогони. Машинні payload збережено в сусідніх *tcm-payload.md; повторити scripts/sync_tcm_resource_responsible_unit.py --environment stage та --import-results після відновлення endpoint.
