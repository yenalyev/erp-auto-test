# Ревізії SUT

```json
[
  {
    "repository": "tk",
    "url": "https://forgejo.faita.army/CandyShop/candyshop-backend.git",
    "branch": "codex/planerka",
    "head": "6a68b563ff5365ac38b79e34ad2c56f1e898ae7b",
    "forgejoDevelop": "da7e4b23f3ea528d343b317451fc218c3cd8ed59",
    "developDivergence": "0\t220",
    "dirty": true,
    "readRevision": "da7e4b23f3ea528d343b317451fc218c3cd8ed59",
    "fetch": "FAILED: Forgejo rejected credentials; freshness unconfirmed",
    "checkout": "Not updated: dirty worktree; read using git show/grep forgejo/develop"
  },
  {
    "repository": "tk-ui",
    "url": "https://forgejo.faita.army/CandyShop/candyshop-frontend.git",
    "branch": "codex/planerka",
    "head": "06a511c0d797c26fc0a7dc6f9188ea3a9f1a00e9",
    "forgejoDevelop": "d7fa28c1420b7618bbe875c2d37f296719ae11cf",
    "developDivergence": "0\t316",
    "dirty": true,
    "readRevision": "d7fa28c1420b7618bbe875c2d37f296719ae11cf",
    "fetch": "SUCCESS",
    "checkout": "Not updated: dirty worktree; read using git show/grep forgejo/develop"
  }
]
```

Frontend fetch підтверджено під час цього виклику. Backend ref кешований; його SHA не є доказом актуального develop або розгорнутої версії ERP. HEAD робочих дерев не використовувався як контракт фічі.
