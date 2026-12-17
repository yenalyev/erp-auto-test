# Initial run cleanup recheck

ERP dev; only IDs from saved run evidence.

- Historical map 6084: explicit deactivate PASS; GET recipe=2 unchanged, versions GET contains ID, active list excludes ID.
- Historical map 6091: explicit deactivate PASS; GET recipe=2 unchanged, versions GET contains ID, active list excludes ID.
- Storage 16218: GET active=false.
- Storage 16219: GET active=false.
- Storage 16220: GET active=false.
- Storage 16221: GET active=false.
- Storage 16222: GET active=false.
- Storage 16223: GET active=false.
- Storage 16224: GET active=false.
- Storage 16225: GET active=false.
- Resource 17929: GET active=false.
- Resource 17930: GET active=false.
- Resource 17931: GET active=false.
- Resource 17932: GET active=false.
- Resource 17933: GET active=false.
- Resource 17934: GET active=false.
- Resource 17935: GET active=false.
- Resource 17936: GET active=false.
- Resource 17937: GET active=false.
- Resource 17938: GET active=false.

All assertions PASS. GET tech-map DTO exposes no active flag; historical status checked by explicit deactivate plus versions/active-list GET.
