# Доступність джерела звичайного списання

ERP dev config: use.database=false, ssh.enabled=false. Наявна fixture FLIGHT потребує JDBC seed. Read-only TCP probe candyshop-db.dev.cukerochka.sbs:5432 (timeout 5 s):

```text
TimeoutError: timed out
```
