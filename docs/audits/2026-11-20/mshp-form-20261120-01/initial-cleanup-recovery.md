# Cleanup початкової спроби

RecoverMshpFormArtifacts завершився exit0. Для трьох точних manifest перевірено GET імена/ID, operations/receives порожні, усі залишки0 перед мутаціями. Нульові рядки прибрані через інвентаризацію з підтвердженим reason=PARTIAL_RECOUNT. Повторні GET підтвердили active=false усіх9 локацій і12 ресурсів. Чужі дані не змінювалися.

```json
{
  "manifests": [
    {
      "marker": "mshp-21f0f73e",
      "locations": [
        {
          "id": 7068,
          "name": "mshp-21f0f73e-external-loc_1795185722214_T1"
        },
        {
          "id": 7066,
          "name": "mshp-21f0f73e-a-loc_1795185717814_T1"
        },
        {
          "id": 7067,
          "name": "mshp-21f0f73e-b-loc_1795185721729_T1"
        }
      ],
      "resources": [
        {
          "id": 6944,
          "name": "mshp-21f0f73e-gloves_1795185723426_T1"
        },
        {
          "id": 6946,
          "name": "mshp-21f0f73e-regular_1795185726549_T1"
        },
        {
          "id": 6945,
          "name": "mshp-21f0f73e-cloth_1795185725080_T1"
        },
        {
          "id": 6947,
          "name": "mshp-21f0f73e-no-stock_1795185727895_T1"
        }
      ]
    },
    {
      "marker": "mshp-4eb45f86",
      "locations": [
        {
          "id": 7071,
          "name": "mshp-4eb45f86-external-loc_1795185757128_T1"
        },
        {
          "id": 7069,
          "name": "mshp-4eb45f86-a-loc_1795185756178_T1"
        },
        {
          "id": 7070,
          "name": "mshp-4eb45f86-b-loc_1795185756722_T1"
        }
      ],
      "resources": [
        {
          "id": 6951,
          "name": "mshp-4eb45f86-no-stock_1795185761973_T1"
        },
        {
          "id": 6948,
          "name": "mshp-4eb45f86-gloves_1795185757635_T1"
        },
        {
          "id": 6950,
          "name": "mshp-4eb45f86-regular_1795185760494_T1"
        },
        {
          "id": 6949,
          "name": "mshp-4eb45f86-cloth_1795185759090_T1"
        }
      ]
    },
    {
      "marker": "mshp-aad94e82",
      "locations": [
        {
          "id": 7074,
          "name": "mshp-aad94e82-external-loc_1795185782356_T1"
        },
        {
          "id": 7072,
          "name": "mshp-aad94e82-a-loc_1795185781467_T1"
        },
        {
          "id": 7073,
          "name": "mshp-aad94e82-b-loc_1795185781906_T1"
        }
      ],
      "resources": [
        {
          "id": 6954,
          "name": "mshp-aad94e82-regular_1795185785424_T1"
        },
        {
          "id": 6952,
          "name": "mshp-aad94e82-gloves_1795185782739_T1"
        },
        {
          "id": 6953,
          "name": "mshp-aad94e82-cloth_1795185784115_T1"
        },
        {
          "id": 6955,
          "name": "mshp-aad94e82-no-stock_1795185786788_T1"
        }
      ]
    }
  ],
  "locations": 9,
  "resources": 12,
  "result": "SUCCESS"
}
```
