# Verified isolated run summary

```json
{
  "runId": "d4a5334b-0314-4be1-9c2f-7181da06cc20",
  "suite": "pilot",
  "phase": "DONE",
  "updatedAt": "2026-12-16T07:36:02.259905+00:00",
  "elapsedSeconds": 424,
  "keepWorkersOnCancel": false,
  "reuseWorkersFrom": null,
  "retainedWorkers": 0,
  "requestedWorkers": 1,
  "startupConcurrency": 1,
  "preparationSeconds": 164.0,
  "restoreJobs": 2,
  "databaseSeedState": null,
  "databaseSeedSeconds": null,
  "activeWorkers": 0,
  "etaSeconds": null,
  "aut": {
    "backend": {
      "commit": "c81ebdd93f574d3ef46a4e7b40e164648de0fa8d",
      "imageId": "sha256:aef13c31d74b0152ba55c499c09e0d64fa68cd0d30a57ab3e888cab70d7c112d"
    },
    "frontend": {
      "commit": "edca5f01d3c5f39cca6722cb7b4ddf1ddb938681",
      "imageId": "sha256:5da56ca415bdf7165d7515fad2a8e7849a0e7f7b5348233a621162876a2d53fb",
      "buildId": "edca5f01d3c5f39cca6722cb7b4ddf1ddb938681"
    }
  },
  "framework": {
    "gitRevision": "4bbf3d5c0c11fab0fb5d347fb7c4d75117ea7398",
    "sourceSha256": "3eddd159e0a3674c4fb0e38cfc04746e80c82af1ada7cf9870968e7871e9b5d7",
    "imageId": "sha256:d2aa0af2c535b329a5d2c27a1c91c4a594b4d5d2280ec0041d102575417e23ee",
    "worktreeChanges": true,
    "sourceSnapshot": "C:\\Users\\gigam\\IdeaProjects\\erp-auto-test\\target\\resource-pagination-isolated-20261215-r1\\framework-source"
  },
  "workers": [
    {
      "name": "worker-1",
      "state": "COMPLETED",
      "profile": "mixed",
      "suites": [
        "resource-excel-export"
      ],
      "total": 4,
      "completed": 4,
      "passed": 4,
      "failed": 0,
      "skipped": 0,
      "currentTest": "resourcesDownloadHasIdAsFirstColumn",
      "currentTestCaseId": "TC-RES-XLS-ID-UI-001",
      "exitCode": 0,
      "error": null,
      "autVerified": true,
      "reusedFromRunId": null,
      "preparationSeconds": 164.0,
      "databaseSource": "DUMP",
      "databasePreparationSeconds": 77.1,
      "testSeconds": 144.3
    }
  ],
  "metrics": [
    {
      "at": "2026-12-16T07:29:02.514393+00:00",
      "availableBytes": 16732368896,
      "usedSwapBytes": 0,
      "containers": [
        {
          "BlockIO": "0B / 40.5MB",
          "CPUPerc": "33.38%",
          "Container": "erp-pilot-d4a5334b-0314-4be1-9c2f-7181da06cc20-1-postgres",
          "ID": "c8d5b5e19a96",
          "MemPerc": "0.17%",
          "MemUsage": "30.28MiB / 17.56GiB",
          "Name": "erp-pilot-d4a5334b-0314-4be1-9c2f-7181da06cc20-1-postgres",
          "NetIO": "1.44kB / 126B",
          "PIDs": "6",
          "worker": "worker-1"
        }
      ]
    },
    {
      "at": "2026-12-16T07:29:07.792345+00:00",
      "availableBytes": 16695721984,
      "usedSwapBytes": 0,
      "containers": []
    },
    {
      "at": "2026-12-16T07:29:11.975168+00:00",
      "availableBytes": 16653352960,
      "usedSwapBytes": 0,
      "containers": []
    },
    {
      "at": "2026-12-16T07:29:16.148818+00:00",
      "availableBytes": 16610279424,
      "usedSwapBytes": 0,
      "containers": []
    },
    {
      "at": "2026-12-16T07:29:20.418649+00:00",
      "availableBytes": 16577798144,
      "usedSwapBytes": 0,
      "containers": []
    },
    {
      "at": "2026-12-16T07:29:24.654577+00:00",
      "availableBytes": 16550866944,
      "usedSwapBytes": 0,
      "containers": []
    },
    {
      "at": "2026-12-16T07:29:28.837701+00:00",
      "availableBytes": 16543670272,
      "usedSwapBytes": 0,
      "containers": []
    },
    {
      "at": "2026-12-16T07:29:33.008831+00:00",
      "availableBytes": 16593215488,
      "usedSwapBytes": 0,
      "containers": []
    },
    {
      "at": "2026-12-16T07:29:37.173764+00:00",
      "availableBytes": 16557322240,
      "usedSwapBytes": 0,
      "containers": []
    },
    {
      "at": "2026-12-16T07:29:41.339936+00:00",
      "availableBytes": 16512475136,
      "usedSwapBytes": 0,
      "containers": []
    },
    {
      "at": "2026-12-16T07:29:45.516479+00:00",
      "availableBytes": 16495611904,
      "usedSwapBytes": 0,
      "containers": []
    },
    {
      "at": "2026-12-16T07:29:49.759604+00:00",
      "availableBytes": 16480727040,
      "usedSwapBytes": 0,
      "containers": []
    },
    {
      "at": "2026-12-16T07:29:53.941610+00:00",
      "availableBytes": 16475561984,
      "usedSwapBytes": 0,
      "containers": []
    },
    {
      "at": "2026-12-16T07:29:58.133658+00:00",
      "availableBytes": 16476958720,
      "usedSwapBytes": 0,
      "containers": []
    },
    {
      "at": "2026-12-16T07:30:02.311392+00:00",
      "availableBytes": 16439336960,
      "usedSwapBytes": 0,
      "containers": []
    },
    {
      "at": "2026-12-16T07:30:06.518798+00:00",
      "availableBytes": 16377036800,
      "usedSwapBytes": 0,
      "containers": []
    },
    {
      "at": "2026-12-16T07:30:10.673780+00:00",
      "availableBytes": 16379568128,
      "usedSwapBytes": 0,
      "containers": []
    },
    {
      "at": "2026-12-16T07:30:14.833621+00:00",
      "availableBytes": 16437911552,
      "usedSwapBytes": 0,
      "containers": []
    },
    {
      "at": "2026-12-16T07:30:19.039454+00:00",
      "availableBytes": 16590340096,
      "usedSwapBytes": 0,
      "containers": []
    },
    {
      "at": "2026-12-16T07:30:23.233116+00:00",
      "availableBytes": 16373846016,
      "usedSwapBytes": 0,
      "containers": []
    },
    {
      "at": "2026-12-16T07:30:27.430829+00:00",
      "availableBytes": 16206331904,
      "usedSwapBytes": 0,
      "containers": []
    },
    {
      "at": "2026-12-16T07:30:31.601394+00:00",
      "availableBytes": 16047697920,
      "usedSwapBytes": 0,
      "containers": []
    },
    {
      "at": "2026-12-16T07:30:35.760359+00:00",
      "availableBytes": 16074301440,
      "usedSwapBytes": 0,
      "containers": [
        {
          "BlockIO": "0B / 9.53GB",
          "CPUPerc": "8.54%",
          "Container": "erp-pilot-d4a5334b-0314-4be1-9c2f-7181da06cc20-1-postgres",
          "ID": "c8d5b5e19a96",
          "MemPerc": "13.29%",
          "MemUsage": "2.335GiB / 17.56GiB",
          "Name": "erp-pilot-d4a5334b-0314-4be1-9c2f-7181da06cc20-1-postgres",
          "NetIO": "2.05kB / 126B",
          "PIDs": "7",
          "worker": "worker-1"
        },
        {
          "BlockIO": "0B / 163MB",
          "CPUPerc": "218.46%",
          "Container": "erp-pilot-d4a5334b-0314-4be1-9c2f-7181da06cc20-1-keycloak",
          "ID": "b23d26cecd56",
          "MemPerc": "0.64%",
          "MemUsage": "115.9MiB / 17.56GiB",
          "Name": "erp-pilot-d4a5334b-0314-4be1-9c2f-7181da06cc20-1-keycloak",
          "NetIO": "1.67kB / 642B",
          "PIDs": "20",
          "worker": "worker-1"
        },
        {
          "BlockIO": "0B / 0B",
          "CPUPerc": "5.66%",
          "Container": "erp-pilot-d4a5334b-0314-4be1-9c2f-7181da06cc20-1-tests",
          "ID": "012a4034ba65",
          "MemPerc": "0.00%",
          "MemUsage": "476KiB / 17.56GiB",
          "Name": "erp-pilot-d4a5334b-0314-4be1-9c2f-7181da06cc20-1-tests",
          "NetIO": "1.47kB / 802B",
          "PIDs": "1",
          "worker": "worker-1"
        }
      ]
    },
    {
      "at": "2026-12-16T07:30:42.042959+00:00",
      "availableBytes": 16341078016,
      "usedSwapBytes": 0,
      "containers": []
    },
    {
      "at": "2026-12-16T07:30:46.241894+00:00",
      "availableBytes": 16246857728,
      "usedSwapBytes": 0,
      "containers": []
    },
    {
      "at": "2026-12-16T07:30:50.519816+00:00",
      "availableBytes": 16179507200,
      "usedSwapBytes": 0,
      "containers": []
    },
    {
      "at": "2026-12-16T07:30:54.731224+00:00",
      "availableBytes": 16136388608,
      "usedSwapBytes": 0,
      "containers": []
    },
    {
      "at": "2026-12-16T07:30:58.899555+00:00",
      "availableBytes": 16129069056,
      "usedSwapBytes": 0,
      "containers": []
    },
    {
      "at": "2026-12-16T07:31:03.102054+00:00",
      "availableBytes": 15878926336,
      "usedSwapBytes": 0,
      "containers": []
    },
    {
      "at": "2026-12-16T07:31:07.263245+00:00",
      "availableBytes": 15626416128,
      "usedSwapBytes": 0,
      "containers": []
    },
    {
      "at": "2026-12-16T07:31:11.442937+00:00",
      "availableBytes": 15499722752,
      "usedSwapBytes": 0,
      "containers": []
    },
    {
      "at": "2026-12-16T07:31:15.630233+00:00",
      "availableBytes": 15404068864,
      "usedSwapBytes": 0,
      "containers": []
    },
    {
      "at": "2026-12-16T07:31:19.900522+00:00",
      "availableBytes": 15390408704,
      "usedSwapBytes": 0,
      "containers": []
    },
    {
      "at": "2026-12-16T07:31:24.079444+00:00",
      "availableBytes": 15267553280,
      "usedSwapBytes": 0,
      "containers": []
    },
    {
      "at": "2026-12-16T07:31:28.259598+00:00",
      "availableBytes": 15220228096,
      "usedSwapBytes": 0,
      "containers": []
    },
    {
      "at": "2026-12-16T07:31:32.457465+00:00",
      "availableBytes": 15216758784,
      "usedSwapBytes": 0,
      "containers": []
    },
    {
      "at": "2026-12-16T07:31:36.665541+00:00",
      "availableBytes": 15171158016,
      "usedSwapBytes": 0,
      "containers": []
    },
    {
      "at": "2026-12-16T07:31:40.831002+00:00",
      "availableBytes": 15147446272,
      "usedSwapBytes": 0,
      "containers": []
    },
    {
      "at": "2026-12-16T07:31:45.011074+00:00",
      "availableBytes": 15117561856,
      "usedSwapBytes": 0,
      "containers": []
    },
    {
      "at": "2026-12-16T07:31:49.234432+00:00",
      "availableBytes": 14860443648,
      "usedSwapBytes": 0,
      "containers": []
    },
    {
      "at": "2026-12-16T07:31:53.418836+00:00",
      "availableBytes": 14515941376,
      "usedSwapBytes": 0,
      "containers": []
    },
    {
      "at": "2026-12-16T07:31:57.621612+00:00",
      "availableBytes": 14357716992,
      "usedSwapBytes": 0,
      "containers": []
    },
    {
      "at": "2026-12-16T07:32:01.847336+00:00",
      "availableBytes": 14235377664,
      "usedSwapBytes": 0,
      "containers": []
    },
    {
      "at": "2026-12-16T07:32:06.057050+00:00",
      "availableBytes": 14203105280,
      "usedSwapBytes": 0,
      "containers": [
        {
          "BlockIO": "0B / 10.9GB",
          "CPUPerc": "0.70%",
          "Container": "erp-pilot-d4a5334b-0314-4be1-9c2f-7181da06cc20-1-postgres",
          "ID": "c8d5b5e19a96",
          "MemPerc": "13.58%",
          "MemUsage": "2.385GiB / 17.56GiB",
          "Name": "erp-pilot-d4a5334b-0314-4be1-9c2f-7181da06cc20-1-postgres",
          "NetIO": "174kB / 3.39MB",
          "PIDs": "9",
          "worker": "worker-1"
        },
        {
          "BlockIO": "0B / 165MB",
          "CPUPerc": "0.38%",
          "Container": "erp-pilot-d4a5334b-0314-4be1-9c2f-7181da06cc20-1-keycloak",
          "ID": "b23d26cecd56",
          "MemPerc": "2.71%",
          "MemUsage": "487.6MiB / 17.56GiB",
          "Name": "erp-pilot-d4a5334b-0314-4be1-9c2f-7181da06cc20-1-keycloak",
          "NetIO": "21.5kB / 2.05MB",
          "PIDs": "44",
          "worker": "worker-1"
        },
        {
          "BlockIO": "651kB / 66.7MB",
          "CPUPerc": "28.80%",
          "Container": "erp-pilot-d4a5334b-0314-4be1-9c2f-7181da06cc20-1-tests",
          "ID": "012a4034ba65",
          "MemPerc": "4.69%",
          "MemUsage": "843.9MiB / 17.56GiB",
          "Name": "erp-pilot-d4a5334b-0314-4be1-9c2f-7181da06cc20-1-tests",
          "NetIO": "5.44MB / 193kB",
          "PIDs": "149",
          "worker": "worker-1"
        },
        {
          "BlockIO": "0B / 418kB",
          "CPUPerc": "135.36%",
          "Container": "erp-pilot-d4a5334b-0314-4be1-9c2f-7181da06cc20-1-backend",
          "ID": "6b506ca80510",
          "MemPerc": "5.30%",
          "MemUsage": "953.3MiB / 17.56GiB",
          "Name": "erp-pilot-d4a5334b-0314-4be1-9c2f-7181da06cc20-1-backend",
          "NetIO": "5.44MB / 193kB",
          "PIDs": "65",
          "worker": "worker-1"
        },
        {
          "BlockIO": "0B / 8.19kB",
          "CPUPerc": "0.00%",
          "Container": "erp-pilot-d4a5334b-0314-4be1-9c2f-7181da06cc20-1-frontend",
          "ID": "1fc6c5e0a602",
          "MemPerc": "0.07%",
          "MemUsage": "13.07MiB / 17.56GiB",
          "Name": "erp-pilot-d4a5334b-0314-4be1-9c2f-7181da06cc20-1-frontend",
          "NetIO": "5.44MB / 192kB",
          "PIDs": "17",
          "worker": "worker-1"
        }
      ]
    },
    {
      "at": "2026-12-16T07:32:12.356865+00:00",
      "availableBytes": 14182608896,
      "usedSwapBytes": 0,
      "containers": []
    },
    {
      "at": "2026-12-16T07:32:16.544167+00:00",
      "availableBytes": 14186815488,
      "usedSwapBytes": 0,
      "containers": []
    },
    {
      "at": "2026-12-16T07:32:21.224206+00:00",
      "availableBytes": 13777022976,
      "usedSwapBytes": 0,
      "containers": []
    },
    {
      "at": "2026-12-16T07:32:25.475540+00:00",
      "availableBytes": 13573668864,
      "usedSwapBytes": 0,
      "containers": []
    },
    {
      "at": "2026-12-16T07:32:29.665605+00:00",
      "availableBytes": 13620817920,
      "usedSwapBytes": 0,
      "containers": []
    },
    {
      "at": "2026-12-16T07:32:33.898054+00:00",
      "availableBytes": 13619576832,
      "usedSwapBytes": 0,
      "containers": []
    },
    {
      "at": "2026-12-16T07:32:38.080068+00:00",
      "availableBytes": 13649702912,
      "usedSwapBytes": 0,
      "containers": []
    },
    {
      "at": "2026-12-16T07:32:42.253941+00:00",
      "availableBytes": 13687947264,
      "usedSwapBytes": 0,
      "containers": []
    },
    {
      "at": "2026-12-16T07:32:46.418089+00:00",
      "availableBytes": 13691756544,
      "usedSwapBytes": 0,
      "containers": []
    },
    {
      "at": "2026-12-16T07:32:50.595646+00:00",
      "availableBytes": 13686210560,
      "usedSwapBytes": 0,
      "containers": []
    },
    {
      "at": "2026-12-16T07:32:54.805278+00:00",
      "availableBytes": 13566771200,
      "usedSwapBytes": 0,
      "containers": []
    },
    {
      "at": "2026-12-16T07:32:58.996028+00:00",
      "availableBytes": 13631164416,
      "usedSwapBytes": 0,
      "containers": []
    },
    {
      "at": "2026-12-16T07:33:03.152127+00:00",
      "availableBytes": 13644582912,
      "usedSwapBytes": 0,
      "containers": []
    },
    {
      "at": "2026-12-16T07:33:07.339948+00:00",
      "availableBytes": 13683597312,
      "usedSwapBytes": 0,
      "containers": []
    },
    {
      "at": "2026-12-16T07:33:11.548003+00:00",
      "availableBytes": 13777678336,
      "usedSwapBytes": 0,
      "containers": []
    },
    {
      "at": "2026-12-16T07:33:15.788516+00:00",
      "availableBytes": 13770276864,
      "usedSwapBytes": 0,
      "containers": []
    },
    {
      "at": "2026-12-16T07:33:20.018413+00:00",
      "availableBytes": 13784240128,
      "usedSwapBytes": 0,
      "containers": []
    },
    {
      "at": "2026-12-16T07:33:24.193312+00:00",
      "availableBytes": 13800767488,
      "usedSwapBytes": 0,
      "containers": []
    },
    {
      "at": "2026-12-16T07:33:28.351068+00:00",
      "availableBytes": 13833154560,
      "usedSwapBytes": 0,
      "containers": []
    },
    {
      "at": "2026-12-16T07:33:32.546110+00:00",
      "availableBytes": 13826301952,
      "usedSwapBytes": 0,
      "containers": []
    },
    {
      "at": "2026-12-16T07:33:36.723449+00:00",
      "availableBytes": 13748813824,
      "usedSwapBytes": 0,
      "containers": [
        {
          "BlockIO": "0B / 10.9GB",
          "CPUPerc": "91.96%",
          "Container": "erp-pilot-d4a5334b-0314-4be1-9c2f-7181da06cc20-1-postgres",
          "ID": "c8d5b5e19a96",
          "MemPerc": "13.62%",
          "MemUsage": "2.391GiB / 17.56GiB",
          "Name": "erp-pilot-d4a5334b-0314-4be1-9c2f-7181da06cc20-1-postgres",
          "NetIO": "2.95MB / 38.3MB",
          "PIDs": "9",
          "worker": "worker-1"
        },
        {
          "BlockIO": "0B / 165MB",
          "CPUPerc": "0.37%",
          "Container": "erp-pilot-d4a5334b-0314-4be1-9c2f-7181da06cc20-1-keycloak",
          "ID": "b23d26cecd56",
          "MemPerc": "2.71%",
          "MemUsage": "487MiB / 17.56GiB",
          "Name": "erp-pilot-d4a5334b-0314-4be1-9c2f-7181da06cc20-1-keycloak",
          "NetIO": "21.7kB / 2.05MB",
          "PIDs": "37",
          "worker": "worker-1"
        },
        {
          "BlockIO": "1.25MB / 139MB",
          "CPUPerc": "13.11%",
          "Container": "erp-pilot-d4a5334b-0314-4be1-9c2f-7181da06cc20-1-tests",
          "ID": "012a4034ba65",
          "MemPerc": "6.89%",
          "MemUsage": "1.21GiB / 17.56GiB",
          "Name": "erp-pilot-d4a5334b-0314-4be1-9c2f-7181da06cc20-1-tests",
          "NetIO": "40.4MB / 2.97MB",
          "PIDs": "172",
          "worker": "worker-1"
        },
        {
          "BlockIO": "0B / 22.2MB",
          "CPUPerc": "11.17%",
          "Container": "erp-pilot-d4a5334b-0314-4be1-9c2f-7181da06cc20-1-backend",
          "ID": "6b506ca80510",
          "MemPerc": "5.37%",
          "MemUsage": "965.2MiB / 17.56GiB",
          "Name": "erp-pilot-d4a5334b-0314-4be1-9c2f-7181da06cc20-1-backend",
          "NetIO": "40.4MB / 2.97MB",
          "PIDs": "62",
          "worker": "worker-1"
        },
        {
          "BlockIO": "0B / 8.19kB",
          "CPUPerc": "0.00%",
          "Container": "erp-pilot-d4a5334b-0314-4be1-9c2f-7181da06cc20-1-frontend",
          "ID": "1fc6c5e0a602",
          "MemPerc": "0.07%",
          "MemUsage": "13.36MiB / 17.56GiB",
          "Name": "erp-pilot-d4a5334b-0314-4be1-9c2f-7181da06cc20-1-frontend",
          "NetIO": "40MB / 2.93MB",
          "PIDs": "17",
          "worker": "worker-1"
        }
      ]
    },
    {
      "at": "2026-12-16T07:33:43.047584+00:00",
      "availableBytes": 13741342720,
      "usedSwapBytes": 0,
      "containers": []
    },
    {
      "at": "2026-12-16T07:33:47.221877+00:00",
      "availableBytes": 13413392384,
      "usedSwapBytes": 0,
      "containers": []
    },
    {
      "at": "2026-12-16T07:33:51.389798+00:00",
      "availableBytes": 13403598848,
      "usedSwapBytes": 0,
      "containers": []
    },
    {
      "at": "2026-12-16T07:33:55.549992+00:00",
      "availableBytes": 13670617088,
      "usedSwapBytes": 0,
      "containers": []
    },
    {
      "at": "2026-12-16T07:33:59.793945+00:00",
      "availableBytes": 13709684736,
      "usedSwapBytes": 0,
      "containers": []
    },
    {
      "at": "2026-12-16T07:34:04.003180+00:00",
      "availableBytes": 13616017408,
      "usedSwapBytes": 0,
      "containers": []
    },
    {
      "at": "2026-12-16T07:34:08.240868+00:00",
      "availableBytes": 15039778816,
      "usedSwapBytes": 0,
      "containers": []
    },
    {
      "at": "2026-12-16T07:34:12.476782+00:00",
      "availableBytes": 15011938304,
      "usedSwapBytes": 0,
      "containers": []
    },
    {
      "at": "2026-12-16T07:34:16.740913+00:00",
      "availableBytes": 14792478720,
      "usedSwapBytes": 0,
      "containers": []
    },
    {
      "at": "2026-12-16T07:34:20.968523+00:00",
      "availableBytes": 14859726848,
      "usedSwapBytes": 0,
      "containers": []
    },
    {
      "at": "2026-12-16T07:34:25.145711+00:00",
      "availableBytes": 14840213504,
      "usedSwapBytes": 0,
      "containers": []
    },
    {
      "at": "2026-12-16T07:34:29.327197+00:00",
      "availableBytes": 14836563968,
      "usedSwapBytes": 0,
      "containers": []
    },
    {
      "at": "2026-12-16T07:34:33.536463+00:00",
      "availableBytes": 14812020736,
      "usedSwapBytes": 0,
      "containers": []
    },
    {
      "at": "2026-12-16T07:34:37.735153+00:00",
      "availableBytes": 14660317184,
      "usedSwapBytes": 0,
      "containers": []
    },
    {
      "at": "2026-12-16T07:34:42.134128+00:00",
      "availableBytes": 15041806336,
      "usedSwapBytes": 0,
      "containers": []
    },
    {
      "at": "2026-12-16T07:34:46.502094+00:00",
      "availableBytes": 15029067776,
      "usedSwapBytes": 0,
      "containers": []
    },
    {
      "at": "2026-12-16T07:34:50.968540+00:00",
      "availableBytes": 15035723776,
      "usedSwapBytes": 0,
      "containers": []
    },
    {
      "at": "2026-12-16T07:34:55.273985+00:00",
      "availableBytes": 14879047680,
      "usedSwapBytes": 0,
      "containers": []
    },
    {
      "at": "2026-12-16T07:34:59.472313+00:00",
      "availableBytes": 14617595904,
      "usedSwapBytes": 0,
      "containers": []
    },
    {
      "at": "2026-12-16T07:35:03.679848+00:00",
      "availableBytes": 14402486272,
      "usedSwapBytes": 0,
      "containers": []
    },
    {
      "at": "2026-12-16T07:35:07.835214+00:00",
      "availableBytes": 14356164608,
      "usedSwapBytes": 0,
      "containers": [
        {
          "BlockIO": "0B / 10.9GB",
          "CPUPerc": "0.02%",
          "Container": "erp-pilot-d4a5334b-0314-4be1-9c2f-7181da06cc20-1-postgres",
          "ID": "c8d5b5e19a96",
          "MemPerc": "13.61%",
          "MemUsage": "2.39GiB / 17.56GiB",
          "Name": "erp-pilot-d4a5334b-0314-4be1-9c2f-7181da06cc20-1-postgres",
          "NetIO": "3.72MB / 54.8MB",
          "PIDs": "8",
          "worker": "worker-1"
        },
        {
          "BlockIO": "0B / 165MB",
          "CPUPerc": "0.39%",
          "Container": "erp-pilot-d4a5334b-0314-4be1-9c2f-7181da06cc20-1-keycloak",
          "ID": "b23d26cecd56",
          "MemPerc": "2.71%",
          "MemUsage": "487.4MiB / 17.56GiB",
          "Name": "erp-pilot-d4a5334b-0314-4be1-9c2f-7181da06cc20-1-keycloak",
          "NetIO": "21.7kB / 2.05MB",
          "PIDs": "39",
          "worker": "worker-1"
        },
        {
          "BlockIO": "23MB / 149MB",
          "CPUPerc": "13.36%",
          "Container": "erp-pilot-d4a5334b-0314-4be1-9c2f-7181da06cc20-1-tests",
          "ID": "012a4034ba65",
          "MemPerc": "3.67%",
          "MemUsage": "659.8MiB / 17.56GiB",
          "Name": "erp-pilot-d4a5334b-0314-4be1-9c2f-7181da06cc20-1-tests",
          "NetIO": "56.9MB / 3.74MB",
          "PIDs": "91",
          "worker": "worker-1"
        },
        {
          "BlockIO": "0B / 33.2MB",
          "CPUPerc": "0.22%",
          "Container": "erp-pilot-d4a5334b-0314-4be1-9c2f-7181da06cc20-1-backend",
          "ID": "6b506ca80510",
          "MemPerc": "5.37%",
          "MemUsage": "965.3MiB / 17.56GiB",
          "Name": "erp-pilot-d4a5334b-0314-4be1-9c2f-7181da06cc20-1-backend",
          "NetIO": "56.9MB / 3.74MB",
          "PIDs": "59",
          "worker": "worker-1"
        },
        {
          "BlockIO": "0B / 8.19kB",
          "CPUPerc": "0.00%",
          "Container": "erp-pilot-d4a5334b-0314-4be1-9c2f-7181da06cc20-1-frontend",
          "ID": "1fc6c5e0a602",
          "MemPerc": "0.07%",
          "MemUsage": "13.36MiB / 17.56GiB",
          "Name": "erp-pilot-d4a5334b-0314-4be1-9c2f-7181da06cc20-1-frontend",
          "NetIO": "56.9MB / 3.74MB",
          "PIDs": "17",
          "worker": "worker-1"
        }
      ]
    },
    {
      "at": "2026-12-16T07:35:14.203633+00:00",
      "availableBytes": 14306906112,
      "usedSwapBytes": 0,
      "containers": []
    },
    {
      "at": "2026-12-16T07:35:18.366559+00:00",
      "availableBytes": 14239981568,
      "usedSwapBytes": 0,
      "containers": []
    },
    {
      "at": "2026-12-16T07:35:22.539548+00:00",
      "availableBytes": 14260432896,
      "usedSwapBytes": 0,
      "containers": []
    },
    {
      "at": "2026-12-16T07:35:26.698815+00:00",
      "availableBytes": 14382989312,
      "usedSwapBytes": 0,
      "containers": []
    },
    {
      "at": "2026-12-16T07:35:30.858418+00:00",
      "availableBytes": 14379651072,
      "usedSwapBytes": 0,
      "containers": []
    },
    {
      "at": "2026-12-16T07:35:34.993068+00:00",
      "availableBytes": 14376804352,
      "usedSwapBytes": 0,
      "containers": []
    },
    {
      "at": "2026-12-16T07:35:39.164678+00:00",
      "availableBytes": 14370045952,
      "usedSwapBytes": 0,
      "containers": []
    },
    {
      "at": "2026-12-16T07:35:43.401061+00:00",
      "availableBytes": 14301409280,
      "usedSwapBytes": 0,
      "containers": []
    },
    {
      "at": "2026-12-16T07:35:47.667325+00:00",
      "availableBytes": 14220820480,
      "usedSwapBytes": 0,
      "containers": []
    },
    {
      "at": "2026-12-16T07:35:51.872455+00:00",
      "availableBytes": 14198865920,
      "usedSwapBytes": 0,
      "containers": []
    },
    {
      "at": "2026-12-16T07:35:56.027642+00:00",
      "availableBytes": 14871085056,
      "usedSwapBytes": 0,
      "containers": []
    }
  ],
  "error": null,
  "exitCode": 0,
  "completed": 4,
  "passed": 4,
  "failed": 0,
  "skipped": 0,
  "total": 4
}
```
