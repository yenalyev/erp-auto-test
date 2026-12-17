# API та browser відповіді основного сценарію

```json
[
  {
    "test": "[TC-LRA-UI-007] recipientOnlyRegionIsVisibleInCard",
    "attachment": "TC-LRA-UI-007 — browser regions response",
    "data": {
      "content": [
        {
          "regionId": 280,
          "name": "ra-region--loc_1795615270761_T1",
          "accessMode": "FULL_ACCESS",
          "roles": [
            "RECIPIENT"
          ]
        },
        {
          "regionId": 281,
          "name": "ra-region--loc_1795615271570_T1",
          "accessMode": "REGIONS",
          "roles": [
            "RECIPIENT"
          ]
        }
      ],
      "page": {
        "size": 10,
        "number": 0,
        "totalElements": 2,
        "totalPages": 1
      }
    }
  },
  {
    "test": "[TC-LRA-UI-007] recipientOnlyRegionIsVisibleInCard",
    "attachment": "TC-LRA-UI-007 — browser regions response",
    "data": {
      "content": [
        {
          "regionId": 280,
          "name": "ra-region--loc_1795615270761_T1",
          "accessMode": "FULL_ACCESS",
          "roles": [
            "RECIPIENT"
          ]
        },
        {
          "regionId": 281,
          "name": "ra-region--loc_1795615271570_T1",
          "accessMode": "REGIONS",
          "roles": [
            "RECIPIENT"
          ]
        }
      ],
      "page": {
        "size": 10,
        "number": 0,
        "totalElements": 2,
        "totalPages": 1
      }
    }
  },
  {
    "test": "[TC-LRA-API-009] recipientOnlyRegionsAreListedBeforeAndAfterArchive",
    "attachment": "Location 10044 regions page=0 size=500",
    "data": {
      "content": [
        {
          "regionId": 250,
          "name": "ra-region--loc_1795614947562_T1",
          "accessMode": "FULL_ACCESS",
          "roles": [
            "RECIPIENT"
          ]
        },
        {
          "regionId": 251,
          "name": "ra-region--loc_1795614948412_T1",
          "accessMode": "REGIONS",
          "roles": [
            "RECIPIENT"
          ]
        }
      ],
      "page": {
        "size": 500,
        "number": 0,
        "totalElements": 2,
        "totalPages": 1
      }
    }
  },
  {
    "test": "[TC-LRA-API-009] recipientOnlyRegionsAreListedBeforeAndAfterArchive",
    "attachment": "Location 10044 regions page=0 size=1",
    "data": {
      "content": [
        {
          "regionId": 250,
          "name": "ra-region--loc_1795614947562_T1",
          "accessMode": "FULL_ACCESS",
          "roles": [
            "RECIPIENT"
          ]
        }
      ],
      "page": {
        "size": 1,
        "number": 0,
        "totalElements": 2,
        "totalPages": 2
      }
    }
  },
  {
    "test": "[TC-LRA-API-009] recipientOnlyRegionsAreListedBeforeAndAfterArchive",
    "attachment": "Location 10044 regions page=1 size=1",
    "data": {
      "content": [
        {
          "regionId": 251,
          "name": "ra-region--loc_1795614948412_T1",
          "accessMode": "REGIONS",
          "roles": [
            "RECIPIENT"
          ]
        }
      ],
      "page": {
        "size": 1,
        "number": 1,
        "totalElements": 2,
        "totalPages": 2
      }
    }
  },
  {
    "test": "[TC-LRA-API-009] recipientOnlyRegionsAreListedBeforeAndAfterArchive",
    "attachment": "Location 10045 regions page=0 size=500",
    "data": {
      "content": [
        {
          "regionId": 252,
          "name": "ra-region--loc_1795614949216_T1",
          "accessMode": "FULL_ACCESS",
          "roles": [
            "RECIPIENT"
          ]
        }
      ],
      "page": {
        "size": 500,
        "number": 0,
        "totalElements": 1,
        "totalPages": 1
      }
    }
  },
  {
    "test": "[TC-LRA-API-009] recipientOnlyRegionsAreListedBeforeAndAfterArchive",
    "attachment": "Location 10044 regions page=0 size=500",
    "data": {
      "content": [
        {
          "regionId": 250,
          "name": "ra-region--loc_1795614947562_T1",
          "accessMode": "FULL_ACCESS",
          "roles": [
            "RECIPIENT"
          ]
        },
        {
          "regionId": 251,
          "name": "ra-region--loc_1795614948412_T1",
          "accessMode": "REGIONS",
          "roles": [
            "RECIPIENT"
          ]
        }
      ],
      "page": {
        "size": 500,
        "number": 0,
        "totalElements": 2,
        "totalPages": 1
      }
    }
  },
  {
    "test": "[TC-LRA-API-009] recipientOnlyRegionsAreListedBeforeAndAfterArchive",
    "attachment": "Location 10044 regions page=0 size=1",
    "data": {
      "content": [
        {
          "regionId": 250,
          "name": "ra-region--loc_1795614947562_T1",
          "accessMode": "FULL_ACCESS",
          "roles": [
            "RECIPIENT"
          ]
        }
      ],
      "page": {
        "size": 1,
        "number": 0,
        "totalElements": 2,
        "totalPages": 2
      }
    }
  },
  {
    "test": "[TC-LRA-API-009] recipientOnlyRegionsAreListedBeforeAndAfterArchive",
    "attachment": "Location 10044 regions page=1 size=1",
    "data": {
      "content": [
        {
          "regionId": 251,
          "name": "ra-region--loc_1795614948412_T1",
          "accessMode": "REGIONS",
          "roles": [
            "RECIPIENT"
          ]
        }
      ],
      "page": {
        "size": 1,
        "number": 1,
        "totalElements": 2,
        "totalPages": 2
      }
    }
  },
  {
    "test": "[TC-LRA-API-009] recipientOnlyRegionsAreListedBeforeAndAfterArchive",
    "attachment": "Location 10045 regions page=0 size=500",
    "data": {
      "content": [
        {
          "regionId": 252,
          "name": "ra-region--loc_1795614949216_T1",
          "accessMode": "FULL_ACCESS",
          "roles": [
            "RECIPIENT"
          ]
        }
      ],
      "page": {
        "size": 500,
        "number": 0,
        "totalElements": 1,
        "totalPages": 1
      }
    }
  }
]
```
