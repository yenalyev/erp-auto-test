# Fresh Forgejo fetch and read revisions

19.12.2026 Europe/Kyiv. Both git fetch forgejo calls completed successfully. Remote URLs verified before fetch. No checkout update: both working trees are dirty. Read via git show forgejo/develop. No deployment performed.

## https://forgejo.faita.army/CandyShop/candyshop-backend.git

```
git branch --show-current
codex/planerka
git rev-parse HEAD
6a68b563ff5365ac38b79e34ad2c56f1e898ae7b
git rev-parse forgejo/develop
95fb2fcbca2021196264ed01b66856eb5e4164b7
git rev-list --left-right --count develop...forgejo/develop
0	493
```

Working tree dirty: True

## https://forgejo.faita.army/CandyShop/candyshop-frontend.git

```
git branch --show-current
codex/planerka
git rev-parse HEAD
06a511c0d797c26fc0a7dc6f9188ea3a9f1a00e9
git rev-parse forgejo/develop
41d25c31f4c184c614a2d65963ed42423e9506d6
git rev-list --left-right --count develop...forgejo/develop
0	590
```

Working tree dirty: True
