# Cleanup verification

Initial DNS attempt has no successfully created fixture IDs; arrange/cleanup could not authenticate. All subsequent cleanup hooks passed, tracked manifests report errors=0. Irreversible transfer history is explicitly retained, not physically deleted.

```json
[
  {
    "label": "independent-r1",
    "totals": {
      "ignored": "0",
      "total": "24",
      "passed": "0",
      "failed": "0",
      "skipped": "24"
    },
    "configurationFailureCount": 48,
    "cleanup": [
      {
        "name": "cleanup",
        "status": "FAIL",
        "message": "Service request cleanup failed"
      },
      {
        "name": "cleanup",
        "status": "FAIL",
        "message": "Service request cleanup failed"
      },
      {
        "name": "cleanup",
        "status": "FAIL",
        "message": "Service request cleanup failed"
      },
      {
        "name": "cleanup",
        "status": "FAIL",
        "message": "Service request cleanup failed"
      },
      {
        "name": "cleanup",
        "status": "FAIL",
        "message": "Service request cleanup failed"
      },
      {
        "name": "cleanup",
        "status": "FAIL",
        "message": "Service request cleanup failed"
      },
      {
        "name": "cleanup",
        "status": "FAIL",
        "message": "Service request cleanup failed"
      },
      {
        "name": "cleanup",
        "status": "FAIL",
        "message": "Service request cleanup failed"
      },
      {
        "name": "cleanup",
        "status": "FAIL",
        "message": "Service request cleanup failed"
      },
      {
        "name": "cleanup",
        "status": "FAIL",
        "message": "Service request cleanup failed"
      },
      {
        "name": "cleanup",
        "status": "FAIL",
        "message": "Service request cleanup failed"
      },
      {
        "name": "cleanup",
        "status": "FAIL",
        "message": "Service request cleanup failed"
      },
      {
        "name": "cleanup",
        "status": "FAIL",
        "message": "Service request cleanup failed"
      },
      {
        "name": "cleanup",
        "status": "FAIL",
        "message": "Service request cleanup failed"
      },
      {
        "name": "cleanup",
        "status": "FAIL",
        "message": "Service request cleanup failed"
      },
      {
        "name": "cleanup",
        "status": "FAIL",
        "message": "Service request cleanup failed"
      },
      {
        "name": "cleanup",
        "status": "FAIL",
        "message": "Service request cleanup failed"
      },
      {
        "name": "cleanup",
        "status": "FAIL",
        "message": "Service request cleanup failed"
      },
      {
        "name": "globalTeardown",
        "status": "PASS",
        "message": ""
      },
      {
        "name": "cleanup",
        "status": "FAIL",
        "message": "Service request cleanup failed"
      },
      {
        "name": "cleanup",
        "status": "FAIL",
        "message": "Service request cleanup failed"
      },
      {
        "name": "cleanup",
        "status": "FAIL",
        "message": "Service request cleanup failed"
      },
      {
        "name": "cleanup",
        "status": "FAIL",
        "message": "Service request cleanup failed"
      },
      {
        "name": "cleanup",
        "status": "FAIL",
        "message": "Service request cleanup failed"
      },
      {
        "name": "cleanup",
        "status": "FAIL",
        "message": "Service request cleanup failed"
      }
    ],
    "attachments": [
      {
        "name": "Service request cleanup",
        "content": "requests=[], services=[], errors=1"
      },
      {
        "name": "Equipment quantity cleanup",
        "content": "marker=eqqty-270b406d, locations=[], deleted equipment=[], retained retired history=[], errors=1"
      },
      {
        "name": "Service request cleanup",
        "content": "requests=[], services=[], errors=1"
      },
      {
        "name": "Equipment quantity cleanup",
        "content": "marker=eqqty-ec597ea5, locations=[], deleted equipment=[], retained retired history=[], errors=1"
      },
      {
        "name": "Service request cleanup",
        "content": "requests=[], services=[], errors=1"
      },
      {
        "name": "Equipment quantity cleanup",
        "content": "marker=eqqty-4939cf89, locations=[], deleted equipment=[], retained retired history=[], errors=1"
      },
      {
        "name": "Service request cleanup",
        "content": "requests=[], services=[], errors=1"
      },
      {
        "name": "Equipment quantity cleanup",
        "content": "marker=eqqty-93678323, locations=[], deleted equipment=[], retained retired history=[], errors=1"
      },
      {
        "name": "Service request cleanup",
        "content": "requests=[], services=[], errors=1"
      },
      {
        "name": "Equipment quantity cleanup",
        "content": "marker=eqqty-11f31dd1, locations=[], deleted equipment=[], retained retired history=[], errors=1"
      },
      {
        "name": "Service request cleanup",
        "content": "requests=[], services=[], errors=1"
      },
      {
        "name": "Equipment quantity cleanup",
        "content": "marker=eqqty-bb298d73, locations=[], deleted equipment=[], retained retired history=[], errors=1"
      },
      {
        "name": "Service request cleanup",
        "content": "requests=[], services=[], errors=1"
      },
      {
        "name": "Equipment quantity cleanup",
        "content": "marker=eqqty-b185bb1f, locations=[], deleted equipment=[], retained retired history=[], errors=1"
      },
      {
        "name": "Service request cleanup",
        "content": "requests=[], services=[], errors=1"
      },
      {
        "name": "Equipment quantity cleanup",
        "content": "marker=eqqty-21614aeb, locations=[], deleted equipment=[], retained retired history=[], errors=1"
      },
      {
        "name": "Service request cleanup",
        "content": "requests=[], services=[], errors=1"
      },
      {
        "name": "Equipment quantity cleanup",
        "content": "marker=eqqty-29140608, locations=[], deleted equipment=[], retained retired history=[], errors=1"
      },
      {
        "name": "Service request cleanup",
        "content": "requests=[], services=[], errors=1"
      },
      {
        "name": "Equipment quantity cleanup",
        "content": "marker=eqqty-c60051b8, locations=[], deleted equipment=[], retained retired history=[], errors=1"
      },
      {
        "name": "Service request cleanup",
        "content": "requests=[], services=[], errors=1"
      },
      {
        "name": "Equipment quantity cleanup",
        "content": "marker=eqqty-9a2f2d99, locations=[], deleted equipment=[], retained retired history=[], errors=1"
      },
      {
        "name": "Service request cleanup",
        "content": "requests=[], services=[], errors=1"
      },
      {
        "name": "Equipment quantity cleanup",
        "content": "marker=eqqty-61e3f640, locations=[], deleted equipment=[], retained retired history=[], errors=1"
      },
      {
        "name": "Service request cleanup",
        "content": "requests=[], services=[], errors=1"
      },
      {
        "name": "Equipment quantity cleanup",
        "content": "marker=eqqty-f4b49b4f, locations=[], deleted equipment=[], retained retired history=[], errors=1"
      },
      {
        "name": "Service request cleanup",
        "content": "requests=[], services=[], errors=1"
      },
      {
        "name": "Equipment quantity cleanup",
        "content": "marker=eqqty-fd7ab3b6, locations=[], deleted equipment=[], retained retired history=[], errors=1"
      },
      {
        "name": "Service request cleanup",
        "content": "requests=[], services=[], errors=1"
      },
      {
        "name": "Equipment quantity cleanup",
        "content": "marker=eqqty-cfb9b0cc, locations=[], deleted equipment=[], retained retired history=[], errors=1"
      },
      {
        "name": "Service request cleanup",
        "content": "requests=[], services=[], errors=1"
      },
      {
        "name": "Equipment quantity cleanup",
        "content": "marker=eqqty-12e1ac3c, locations=[], deleted equipment=[], retained retired history=[], errors=1"
      },
      {
        "name": "Service request cleanup",
        "content": "requests=[], services=[], errors=1"
      },
      {
        "name": "Equipment quantity cleanup",
        "content": "marker=eqqty-9dacfa79, locations=[], deleted equipment=[], retained retired history=[], errors=1"
      },
      {
        "name": "Service request cleanup",
        "content": "requests=[], services=[], errors=1"
      },
      {
        "name": "Equipment quantity cleanup",
        "content": "marker=eqqty-cb85a6b8, locations=[], deleted equipment=[], retained retired history=[], errors=1"
      },
      {
        "name": "Service request cleanup",
        "content": "requests=[], services=[], errors=1"
      },
      {
        "name": "Equipment quantity cleanup",
        "content": "marker=eqqty-93847212, locations=[], deleted equipment=[], retained retired history=[], errors=1"
      },
      {
        "name": "Service request cleanup",
        "content": "requests=[], services=[], errors=1"
      },
      {
        "name": "Equipment quantity cleanup",
        "content": "marker=eqqty-c8e97646, locations=[], deleted equipment=[], retained retired history=[], errors=1"
      },
      {
        "name": "Service request cleanup",
        "content": "requests=[], services=[], errors=1"
      },
      {
        "name": "Equipment quantity cleanup",
        "content": "marker=eqqty-600dfaeb, locations=[], deleted equipment=[], retained retired history=[], errors=1"
      },
      {
        "name": "Service request cleanup",
        "content": "requests=[], services=[], errors=1"
      },
      {
        "name": "Equipment quantity cleanup",
        "content": "marker=eqqty-53155546, locations=[], deleted equipment=[], retained retired history=[], errors=1"
      },
      {
        "name": "Service request cleanup",
        "content": "requests=[], services=[], errors=1"
      },
      {
        "name": "Equipment quantity cleanup",
        "content": "marker=eqqty-f45c49a3, locations=[], deleted equipment=[], retained retired history=[], errors=1"
      },
      {
        "name": "Service request cleanup",
        "content": "requests=[], services=[], errors=1"
      },
      {
        "name": "Equipment quantity cleanup",
        "content": "marker=eqqty-0dc12bcf, locations=[], deleted equipment=[], retained retired history=[], errors=1"
      }
    ]
  },
  {
    "label": "independent-r2",
    "totals": {
      "ignored": "0",
      "total": "24",
      "passed": "19",
      "failed": "5",
      "skipped": "0"
    },
    "configurationFailureCount": 0,
    "cleanup": [
      {
        "name": "cleanup",
        "status": "PASS",
        "message": ""
      },
      {
        "name": "cleanup",
        "status": "PASS",
        "message": ""
      },
      {
        "name": "cleanup",
        "status": "PASS",
        "message": ""
      },
      {
        "name": "cleanup",
        "status": "PASS",
        "message": ""
      },
      {
        "name": "cleanup",
        "status": "PASS",
        "message": ""
      },
      {
        "name": "cleanup",
        "status": "PASS",
        "message": ""
      },
      {
        "name": "cleanup",
        "status": "PASS",
        "message": ""
      },
      {
        "name": "cleanup",
        "status": "PASS",
        "message": ""
      },
      {
        "name": "cleanup",
        "status": "PASS",
        "message": ""
      },
      {
        "name": "cleanup",
        "status": "PASS",
        "message": ""
      },
      {
        "name": "cleanup",
        "status": "PASS",
        "message": ""
      },
      {
        "name": "cleanup",
        "status": "PASS",
        "message": ""
      },
      {
        "name": "cleanup",
        "status": "PASS",
        "message": ""
      },
      {
        "name": "cleanup",
        "status": "PASS",
        "message": ""
      },
      {
        "name": "cleanup",
        "status": "PASS",
        "message": ""
      },
      {
        "name": "cleanup",
        "status": "PASS",
        "message": ""
      },
      {
        "name": "cleanup",
        "status": "PASS",
        "message": ""
      },
      {
        "name": "cleanup",
        "status": "PASS",
        "message": ""
      },
      {
        "name": "globalTeardown",
        "status": "PASS",
        "message": ""
      },
      {
        "name": "cleanup",
        "status": "PASS",
        "message": ""
      },
      {
        "name": "cleanup",
        "status": "PASS",
        "message": ""
      },
      {
        "name": "cleanup",
        "status": "PASS",
        "message": ""
      },
      {
        "name": "cleanup",
        "status": "PASS",
        "message": ""
      },
      {
        "name": "cleanup",
        "status": "PASS",
        "message": ""
      },
      {
        "name": "cleanup",
        "status": "PASS",
        "message": ""
      }
    ],
    "attachments": [
      {
        "name": "Service request cleanup",
        "content": "requests=[95], services=[19499, 19500], errors=0"
      },
      {
        "name": "Equipment quantity cleanup",
        "content": "marker=eqqty-6057754b, locations=[19495, 19496, 19497, 19498], deleted equipment=[4450, 4449, 4448], retained retired history=[], errors=0"
      },
      {
        "name": "Service request cleanup",
        "content": "requests=[], services=[19541, 19542], errors=0"
      },
      {
        "name": "Equipment quantity cleanup",
        "content": "marker=eqqty-93c93105, locations=[19537, 19538, 19539, 19540], deleted equipment=[4467, 4466], retained retired history=[], errors=0"
      },
      {
        "name": "Service request cleanup",
        "content": "requests=[83], services=[19457, 19458], errors=0"
      },
      {
        "name": "Equipment quantity cleanup",
        "content": "marker=eqqty-b5759d07, locations=[19453, 19454, 19455, 19456], deleted equipment=[4429], retained retired history=[], errors=0"
      },
      {
        "name": "Service request cleanup",
        "content": "requests=[80, 81, 82], services=[19451, 19452], errors=0"
      },
      {
        "name": "Equipment quantity cleanup",
        "content": "marker=eqqty-8f039639, locations=[19447, 19448, 19449, 19450], deleted equipment=[4427, 4428], retained retired history=[], errors=0"
      },
      {
        "name": "Service request cleanup",
        "content": "requests=[122], services=[19805, 19806], errors=0"
      },
      {
        "name": "Equipment quantity cleanup",
        "content": "marker=eqqty-183ff832, locations=[19801, 19802, 19803, 19804], deleted equipment=[4551, 4552], retained retired history=[], errors=0"
      },
      {
        "name": "Service request cleanup",
        "content": "requests=[], services=[19716, 19717], errors=0"
      },
      {
        "name": "Equipment quantity cleanup",
        "content": "marker=eqqty-c79fea7e, locations=[19709, 19710, 19713, 19715], deleted equipment=[4529, 4527, 4528], retained retired history=[], errors=0"
      },
      {
        "name": "Service request cleanup",
        "content": "requests=[], services=[19571, 19572], errors=0"
      },
      {
        "name": "Equipment quantity cleanup",
        "content": "marker=eqqty-e28db2ea, locations=[19567, 19568, 19569, 19570], deleted equipment=[4476, 4477], retained retired history=[], errors=0"
      },
      {
        "name": "Service request cleanup",
        "content": "requests=[77, 78, 79], services=[19439, 19440], errors=0"
      },
      {
        "name": "Equipment quantity cleanup",
        "content": "marker=eqqty-bab1ca45, locations=[19435, 19436, 19437, 19438], deleted equipment=[4421, 4422, 4423], retained retired history=[], errors=0"
      },
      {
        "name": "Service request cleanup",
        "content": "requests=[], services=[19511, 19512], errors=0"
      },
      {
        "name": "Equipment quantity cleanup",
        "content": "marker=eqqty-f6aa85ce, locations=[19507, 19508, 19509, 19510], deleted equipment=[4455, 4456], retained retired history=[], errors=0"
      },
      {
        "name": "Service request cleanup",
        "content": "requests=[], services=[19827, 19828], errors=0"
      },
      {
        "name": "Equipment quantity cleanup",
        "content": "marker=eqqty-798d25f6, locations=[19819, 19821, 19822, 19824], deleted equipment=[4558, 4556, 4557], retained retired history=[], errors=0"
      },
      {
        "name": "Service request cleanup",
        "content": "requests=[], services=[19445, 19446], errors=0"
      },
      {
        "name": "Equipment quantity cleanup",
        "content": "marker=eqqty-35b1d9aa, locations=[19441, 19442, 19443, 19444], deleted equipment=[4425, 4424, 4426], retained retired history=[], errors=0"
      },
      {
        "name": "Service request cleanup",
        "content": "requests=[119], services=[19679, 19680], errors=0"
      },
      {
        "name": "Equipment quantity cleanup",
        "content": "marker=eqqty-cd851b09, locations=[19675, 19676, 19677, 19678], deleted equipment=[4511, 4512], retained retired history=[], errors=0"
      },
      {
        "name": "Service request cleanup",
        "content": "requests=[], services=[19607, 19608], errors=0"
      },
      {
        "name": "Equipment quantity cleanup",
        "content": "marker=eqqty-ee1808e5, locations=[19603, 19604, 19605, 19606], deleted equipment=[4483, 4484], retained retired history=[], errors=0"
      },
      {
        "name": "Service request cleanup",
        "content": "requests=[], services=[19751, 19752], errors=0"
      },
      {
        "name": "Equipment quantity cleanup",
        "content": "marker=eqqty-211c7abf, locations=[19747, 19748, 19749, 19750], deleted equipment=[4536, 4534, 4535], retained retired history=[], errors=0"
      },
      {
        "name": "Service request cleanup",
        "content": "requests=[], services=[19691, 19692], errors=0"
      },
      {
        "name": "Equipment quantity cleanup",
        "content": "marker=eqqty-ff036a3c, locations=[19687, 19688, 19689, 19690], deleted equipment=[4520], retained retired history=[4519], errors=0"
      },
      {
        "name": "Service request cleanup",
        "content": "requests=[86, 87], services=[19475, 19476], errors=0"
      },
      {
        "name": "Equipment quantity cleanup",
        "content": "marker=eqqty-cd74c6dd, locations=[19471, 19472, 19473, 19474], deleted equipment=[4437, 4438], retained retired history=[], errors=0"
      },
      {
        "name": "Service request cleanup",
        "content": "requests=[], services=[19559, 19560], errors=0"
      },
      {
        "name": "Equipment quantity cleanup",
        "content": "marker=eqqty-81ce39cf, locations=[19555, 19556, 19557, 19558], deleted equipment=[4470, 4472, 4471], retained retired history=[], errors=0"
      },
      {
        "name": "Service request cleanup",
        "content": "requests=[91, 90], services=[19491, 19493], errors=0"
      },
      {
        "name": "Equipment quantity cleanup",
        "content": "marker=eqqty-5b404232, locations=[19483, 19484, 19486, 19488], deleted equipment=[4441, 4442, 4446], retained retired history=[], errors=0"
      },
      {
        "name": "Service request cleanup",
        "content": "requests=[], services=[19625, 19626], errors=0"
      },
      {
        "name": "Equipment quantity cleanup",
        "content": "marker=eqqty-f300c1b2, locations=[19619, 19620, 19621, 19623], deleted equipment=[4487, 4488], retained retired history=[], errors=0"
      },
      {
        "name": "Service request cleanup",
        "content": "requests=[120, 121], services=[19763, 19764], errors=0"
      },
      {
        "name": "Equipment quantity cleanup",
        "content": "marker=eqqty-4bebd79a, locations=[19759, 19760, 19761, 19762], deleted equipment=[4545, 4546], retained retired history=[], errors=0"
      },
      {
        "name": "Service request cleanup",
        "content": "requests=[111], services=[19650, 19651], errors=0"
      },
      {
        "name": "Equipment quantity cleanup",
        "content": "marker=eqqty-f8b6e1ec, locations=[19645, 19646, 19647, 19648], deleted equipment=[4498, 4499], retained retired history=[], errors=0"
      },
      {
        "name": "Service request cleanup",
        "content": "requests=[84, 85], services=[19469, 19470], errors=0"
      },
      {
        "name": "Equipment quantity cleanup",
        "content": "marker=eqqty-7c4c7e94, locations=[19463, 19464, 19465, 19467], deleted equipment=[4430, 4431], retained retired history=[], errors=0"
      },
      {
        "name": "Service request cleanup",
        "content": "requests=[107], services=[19583, 19584], errors=0"
      },
      {
        "name": "Equipment quantity cleanup",
        "content": "marker=eqqty-7a5f8758, locations=[19579, 19580, 19581, 19582], deleted equipment=[4480], retained retired history=[], errors=0"
      },
      {
        "name": "Service request cleanup",
        "content": "requests=[], services=[19733, 19734], errors=0"
      },
      {
        "name": "Equipment quantity cleanup",
        "content": "marker=eqqty-f2827fe3, locations=[19729, 19730, 19731, 19732], deleted equipment=[4531, 4532], retained retired history=[], errors=0"
      }
    ]
  },
  {
    "label": "contract-r1",
    "totals": {
      "ignored": "0",
      "total": "13",
      "passed": "12",
      "failed": "1",
      "skipped": "0"
    },
    "configurationFailureCount": 0,
    "cleanup": [
      {
        "name": "cleanup",
        "status": "PASS",
        "message": ""
      },
      {
        "name": "cleanup",
        "status": "PASS",
        "message": ""
      },
      {
        "name": "cleanup",
        "status": "PASS",
        "message": ""
      },
      {
        "name": "globalTeardown",
        "status": "PASS",
        "message": ""
      },
      {
        "name": "cleanup",
        "status": "PASS",
        "message": ""
      },
      {
        "name": "cleanup",
        "status": "PASS",
        "message": ""
      },
      {
        "name": "cleanup",
        "status": "PASS",
        "message": ""
      },
      {
        "name": "cleanup",
        "status": "PASS",
        "message": ""
      },
      {
        "name": "cleanup",
        "status": "PASS",
        "message": ""
      },
      {
        "name": "cleanup",
        "status": "PASS",
        "message": ""
      },
      {
        "name": "cleanup",
        "status": "PASS",
        "message": ""
      },
      {
        "name": "cleanup",
        "status": "PASS",
        "message": ""
      },
      {
        "name": "cleanup",
        "status": "PASS",
        "message": ""
      },
      {
        "name": "cleanup",
        "status": "PASS",
        "message": ""
      }
    ],
    "attachments": [
      {
        "name": "Service request cleanup",
        "content": "requests=[108, 109], services=[19601, 19602], errors=0"
      },
      {
        "name": "Equipment quantity cleanup",
        "content": "marker=eqqty-d79e0359, locations=[19597, 19598, 19599, 19600], deleted equipment=[4482], retained retired history=[], errors=0"
      },
      {
        "name": "Service request cleanup",
        "content": "requests=[102, 103], services=[19553, 19554], errors=0"
      },
      {
        "name": "Equipment quantity cleanup",
        "content": "marker=eqqty-fafbf814, locations=[19549, 19550, 19551, 19552], deleted equipment=[4468, 4469], retained retired history=[], errors=0"
      },
      {
        "name": "Service request cleanup",
        "content": "requests=[100, 99, 98], services=[19518, 19519], errors=0"
      },
      {
        "name": "Equipment quantity cleanup",
        "content": "marker=eqqty-d38e7739, locations=[19514, 19515, 19516, 19517], deleted equipment=[4457, 4458, 4459, 4460], retained retired history=[], errors=0"
      },
      {
        "name": "Service request cleanup",
        "content": "requests=[110], services=[19613, 19614], errors=0"
      },
      {
        "name": "Equipment quantity cleanup",
        "content": "marker=eqqty-b35a985a, locations=[19609, 19610, 19611, 19612], deleted equipment=[4485, 4486], retained retired history=[], errors=0"
      },
      {
        "name": "Service request cleanup",
        "content": "requests=[101], services=[19535, 19536], errors=0"
      },
      {
        "name": "Equipment quantity cleanup",
        "content": "marker=eqqty-ea27f8d7, locations=[19531, 19532, 19533, 19534], deleted equipment=[4462, 4464], retained retired history=[], errors=0"
      },
      {
        "name": "Service request cleanup",
        "content": "requests=[104, 105], services=[19565, 19566], errors=0"
      },
      {
        "name": "Equipment quantity cleanup",
        "content": "marker=eqqty-0b2bf31b, locations=[19561, 19562, 19563, 19564], deleted equipment=[4475, 4474, 4473], retained retired history=[], errors=0"
      },
      {
        "name": "Service category cleanup",
        "content": "service=19505, own categories deleted=1, readback empty=true"
      },
      {
        "name": "Service request cleanup",
        "content": "requests=[97], services=[19505, 19506], errors=0"
      },
      {
        "name": "Equipment quantity cleanup",
        "content": "marker=eqqty-a20a22b2, locations=[19501, 19502, 19503, 19504], deleted equipment=[4454, 4451, 4452], retained retired history=[], errors=0"
      },
      {
        "name": "Service request cleanup",
        "content": "requests=[88, 89], services=[19481, 19482], errors=0"
      },
      {
        "name": "Equipment quantity cleanup",
        "content": "marker=eqqty-49e694e6, locations=[19477, 19478, 19479, 19480], deleted equipment=[4439, 4440], retained retired history=[], errors=0"
      },
      {
        "name": "Service request cleanup",
        "content": "requests=[106], services=[19589, 19590], errors=0"
      },
      {
        "name": "Equipment quantity cleanup",
        "content": "marker=eqqty-83e2db62, locations=[19585, 19586, 19587, 19588], deleted equipment=[4478], retained retired history=[], errors=0"
      },
      {
        "name": "Service request cleanup",
        "content": "requests=[], services=[19466, 19468], errors=0"
      },
      {
        "name": "Equipment quantity cleanup",
        "content": "marker=eqqty-bda529f0, locations=[19459, 19460, 19461, 19462], deleted equipment=[4436, 4435, 4434, 4433, 4432], retained retired history=[], errors=0"
      },
      {
        "name": "Service request cleanup",
        "content": "requests=[112, 113, 114, 115, 116, 117, 118], services=[19669, 19671], errors=0"
      },
      {
        "name": "Equipment quantity cleanup",
        "content": "marker=eqqty-cb3d614a, locations=[19663, 19664, 19665, 19666], deleted equipment=[4502, 4503, 4504, 4505, 4506, 4507, 4508], retained retired history=[], errors=0"
      },
      {
        "name": "Service category cleanup",
        "content": "service=19631, own categories deleted=1, readback empty=true"
      },
      {
        "name": "Service request cleanup",
        "content": "requests=[], services=[19631, 19632], errors=0"
      },
      {
        "name": "Equipment quantity cleanup",
        "content": "marker=eqqty-a303ed92, locations=[19627, 19628, 19629, 19630], deleted equipment=[4489, 4491], retained retired history=[], errors=0"
      },
      {
        "name": "Service request cleanup",
        "content": "requests=[92, 93, 94], services=[19492, 19494], errors=0"
      },
      {
        "name": "Equipment quantity cleanup",
        "content": "marker=eqqty-276a6e70, locations=[19485, 19487, 19489, 19490], deleted equipment=[4443, 4444, 4445, 4447], retained retired history=[], errors=0"
      }
    ]
  },
  {
    "label": "rbac-ui-r1",
    "totals": {
      "ignored": "0",
      "total": "3",
      "passed": "2",
      "failed": "1",
      "skipped": "0"
    },
    "configurationFailureCount": 0,
    "cleanup": [
      {
        "name": "cleanup",
        "status": "PASS",
        "message": ""
      },
      {
        "name": "cleanup",
        "status": "PASS",
        "message": ""
      },
      {
        "name": "globalTeardown",
        "status": "PASS",
        "message": ""
      },
      {
        "name": "cleanup",
        "status": "PASS",
        "message": ""
      }
    ],
    "attachments": [
      {
        "name": "Service category cleanup",
        "content": "service=19703, own categories deleted=1, readback empty=true"
      },
      {
        "name": "Service request cleanup",
        "content": "requests=[], services=[19703, 19704], errors=0"
      },
      {
        "name": "Equipment quantity cleanup",
        "content": "marker=eqqty-8965b1ef, locations=[19699, 19700, 19701, 19702], deleted equipment=[4524, 4526], retained retired history=[], errors=0"
      },
      {
        "name": "Service request cleanup",
        "content": "requests=[], services=[19622, 19624], errors=0"
      },
      {
        "name": "Equipment quantity cleanup",
        "content": "marker=eqqty-ef190c74, locations=[19615, 19616, 19617, 19618], deleted equipment=[4496, 4495, 4497], retained retired history=[], errors=0"
      },
      {
        "name": "Service request cleanup",
        "content": "requests=[], services=[19655, 19656], errors=0"
      },
      {
        "name": "Equipment quantity cleanup",
        "content": "marker=eqqty-b0bf4bf8, locations=[19649, 19652, 19653, 19654], deleted equipment=[4521, 4518, 4515, 4514, 4513], retained retired history=[], errors=0"
      }
    ]
  },
  {
    "label": "notification-r1",
    "totals": {
      "ignored": "0",
      "total": "4",
      "passed": "2",
      "failed": "2",
      "skipped": "0"
    },
    "configurationFailureCount": 0,
    "cleanup": [
      {
        "name": "cleanup",
        "status": "PASS",
        "message": ""
      },
      {
        "name": "cleanup",
        "status": "PASS",
        "message": ""
      },
      {
        "name": "cleanup",
        "status": "PASS",
        "message": ""
      },
      {
        "name": "cleanup",
        "status": "PASS",
        "message": ""
      },
      {
        "name": "globalTeardown",
        "status": "PASS",
        "message": ""
      }
    ],
    "attachments": [
      {
        "name": "Service request cleanup",
        "content": "requests=[123, 124, 125], services=[19817, 19818], errors=0"
      },
      {
        "name": "Equipment quantity cleanup",
        "content": "marker=eqqty-bda54195, locations=[19812, 19814, 19815, 19816], deleted equipment=[4567, 4568, 4569], retained retired history=[], errors=0"
      },
      {
        "name": "Service request cleanup",
        "content": "requests=[130, 131], services=[19929, 19930], errors=0"
      },
      {
        "name": "Equipment quantity cleanup",
        "content": "marker=eqqty-07d27021, locations=[19920, 19922, 19924, 19926], deleted equipment=[4601, 4602], retained retired history=[], errors=0"
      },
      {
        "name": "Service request cleanup",
        "content": "requests=[], services=[19949, 19950], errors=0"
      },
      {
        "name": "Equipment quantity cleanup",
        "content": "marker=eqqty-1972fdb3, locations=[19945, 19946, 19947, 19948], deleted equipment=[4617, 4618], retained retired history=[], errors=0"
      },
      {
        "name": "Service request cleanup",
        "content": "requests=[126], services=[19878, 19879], errors=0"
      },
      {
        "name": "Equipment quantity cleanup",
        "content": "marker=eqqty-99a3683e, locations=[19873, 19875, 19876, 19877], deleted equipment=[4588], retained retired history=[], errors=0"
      }
    ]
  },
  {
    "label": "scope-r1",
    "totals": {
      "ignored": "0",
      "total": "2",
      "passed": "2",
      "failed": "0",
      "skipped": "0"
    },
    "configurationFailureCount": 0,
    "cleanup": [
      {
        "name": "cleanup",
        "status": "PASS",
        "message": ""
      },
      {
        "name": "globalTeardown",
        "status": "PASS",
        "message": ""
      },
      {
        "name": "cleanup",
        "status": "PASS",
        "message": ""
      }
    ],
    "attachments": [
      {
        "name": "Service request cleanup",
        "content": "requests=[129, 132], services=[19935, 19936], errors=0"
      },
      {
        "name": "Equipment quantity cleanup",
        "content": "marker=eqqty-c5113bc8, locations=[19931, 19932, 19933, 19934], deleted equipment=[4600, 4599, 4598], retained retired history=[], errors=0"
      },
      {
        "name": "Service request cleanup",
        "content": "requests=[127, 128], services=[19913, 19914], errors=0"
      },
      {
        "name": "Equipment quantity cleanup",
        "content": "marker=eqqty-32558cdc, locations=[19902, 19906, 19909, 19912], deleted equipment=[4594, 4595], retained retired history=[], errors=0"
      }
    ]
  },
  {
    "label": "bell-r1",
    "totals": {
      "ignored": "0",
      "total": "1",
      "passed": "0",
      "failed": "1",
      "skipped": "0"
    },
    "configurationFailureCount": 0,
    "cleanup": [
      {
        "name": "cleanup",
        "status": "PASS",
        "message": ""
      },
      {
        "name": "globalTeardown",
        "status": "PASS",
        "message": ""
      }
    ],
    "attachments": [
      {
        "name": "Service request cleanup",
        "content": "requests=[133, 134], services=[19979, 19980], errors=0"
      },
      {
        "name": "Equipment quantity cleanup",
        "content": "marker=eqqty-8cd6b116, locations=[19975, 19976, 19977, 19978], deleted equipment=[4626, 4627], retained retired history=[], errors=0"
      }
    ]
  },
  {
    "label": "adjacent-r1",
    "totals": {
      "ignored": "0",
      "total": "9",
      "passed": "8",
      "failed": "1",
      "skipped": "0"
    },
    "configurationFailureCount": 0,
    "cleanup": [
      {
        "name": "cleanup",
        "status": "PASS",
        "message": ""
      },
      {
        "name": "cleanup",
        "status": "PASS",
        "message": ""
      },
      {
        "name": "cleanup",
        "status": "PASS",
        "message": ""
      },
      {
        "name": "cleanup",
        "status": "PASS",
        "message": ""
      },
      {
        "name": "globalTeardown",
        "status": "PASS",
        "message": ""
      },
      {
        "name": "cleanup",
        "status": "PASS",
        "message": ""
      },
      {
        "name": "cleanup",
        "status": "PASS",
        "message": ""
      },
      {
        "name": "cleanup",
        "status": "PASS",
        "message": ""
      },
      {
        "name": "cleanup",
        "status": "PASS",
        "message": ""
      },
      {
        "name": "cleanup",
        "status": "PASS",
        "message": ""
      }
    ],
    "attachments": [
      {
        "name": "Equipment quantity cleanup",
        "content": "marker=eqqty-523eb3d9, locations=[19915, 19916, 19917, 19918], deleted equipment=[4596, 4597], retained retired history=[], errors=0"
      },
      {
        "name": "Equipment quantity cleanup",
        "content": "marker=eqqty-3820518e, locations=[19937, 19938, 19939, 19940], deleted equipment=[4603, 4604], retained retired history=[], errors=0"
      },
      {
        "name": "Equipment quantity cleanup",
        "content": "marker=eqqty-c020f0ab, locations=[19907, 19908, 19910, 19911], deleted equipment=[4591, 4592, 4593], retained retired history=[], errors=0"
      },
      {
        "name": "Equipment quantity cleanup",
        "content": "marker=eqqty-02cc5c66, locations=[19874, 19880, 19881, 19882], deleted equipment=[4578, 4577, 4575, 4576, 4579], retained retired history=[], errors=0"
      },
      {
        "name": "Equipment quantity cleanup",
        "content": "marker=eqqty-271dab7b, locations=[19971, 19972, 19973, 19974], deleted equipment=[4624, 4625], retained retired history=[], errors=0"
      },
      {
        "name": "Equipment quantity cleanup",
        "content": "marker=eqqty-c5967e09, locations=[19941, 19942, 19943, 19944], deleted equipment=[4615, 4614, 4613, 4612, 4611, 4610, 4609, 4608, 4607, 4605, 4606], retained retired history=[], errors=0"
      },
      {
        "name": "Equipment quantity cleanup",
        "content": "marker=eqqty-b8f2ef57, locations=[19967, 19968, 19969, 19970], deleted equipment=[4623], retained retired history=[], errors=0"
      },
      {
        "name": "Equipment quantity cleanup",
        "content": "marker=eqqty-dfabc93c, locations=[19895, 19896, 19897, 19898], deleted equipment=[4584, 4585, 4586, 4587], retained retired history=[], errors=0"
      },
      {
        "name": "Equipment quantity cleanup",
        "content": "marker=eqqty-1ff89a0b, locations=[19957, 19958, 19959, 19960], deleted equipment=[4622, 4621, 4619, 4620], retained retired history=[], errors=0"
      }
    ]
  },
  {
    "label": "adjacent-r2",
    "totals": {
      "ignored": "0",
      "total": "1",
      "passed": "1",
      "failed": "0",
      "skipped": "0"
    },
    "configurationFailureCount": 0,
    "cleanup": [
      {
        "name": "cleanup",
        "status": "PASS",
        "message": ""
      },
      {
        "name": "globalTeardown",
        "status": "PASS",
        "message": ""
      }
    ],
    "attachments": [
      {
        "name": "Equipment quantity cleanup",
        "content": "marker=eqqty-a2822a7b, locations=[19981, 19982, 19983, 19984], deleted equipment=[4631, 4630, 4628, 4629], retained retired history=[], errors=0"
      }
    ]
  }
]
```
