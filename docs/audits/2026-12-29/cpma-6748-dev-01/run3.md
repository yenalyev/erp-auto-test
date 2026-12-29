# Докази run3

## respectsLocationPermissions · passed

- Equipment PUT · 3764 eqqty-c6d762bc-Philips HTTP 403
- Equipment PUT · 3763 eqqty-c6d762bc-Маяк HTTP 200
- Equipment GET · 3763 eqqty-c6d762bc-МАЯК → eqqty-c6d762bc-Маяк

## preservesSpellingAndModel · passed

- Model GET · 1093 eqqty-153cdfed-DELTA × 1
- Equipment PUT · 3760 eqqty-153cdfed-Delta HTTP 200
- Equipment GET · 3760 eqqty-153cdfed-DELTA → eqqty-153cdfed-Delta
- Model GET · 1093 eqqty-153cdfed-Delta × 1
- Equipment GET · 3760 eqqty-153cdfed-DELTA → eqqty-153cdfed-dELTa
- Model GET · 1093 eqqty-153cdfed-dELTa × 2

## reloadShowsEnteredNames · passed

Перед збереженням [Delta](delta.png) та [Philips](philips.png). [Список після перезавантаження](reload.png). GET одиниць 3765 і 3766 підтвердив нові назви. Контроль 3767 незмінний.

## concurrentEditsPreserveOneSpelling · passed

- Concurrent PUT intervals (ns) · [Attempt[suffix=Philips, start=1506255531492400, end=1506255907524100, status=200], Attempt[suffix=Philips, start=1506255531472600, end=1506255923354800, status=200]]
- Concurrent PUT intervals (ns) · [Attempt[suffix=pHILIPS, start=1506257728263900, end=1506258074549200, status=200], Attempt[suffix=philips, start=1506257728176200, end=1506258103362900, status=200]]
- Model GET · 1091 eqqty-40616298-PHILIPS × 1
- Equipment GET · 3758 eqqty-40616298-PHILIPS → eqqty-40616298-Philips
- Model GET · 1091 eqqty-40616298-Philips × 1
- Equipment GET · 3758 eqqty-40616298-Philips → eqqty-40616298-philips
- Model GET · 1091 eqqty-40616298-philips × 1

## Очищення

- Equipment quantity cleanup · marker=eqqty-153cdfed, locations=[4120, 4121, 4122, 4123], deleted equipment=[3762, 3761, 3760], retained retired history=[], errors=0
- Equipment quantity cleanup · marker=eqqty-c6d762bc, locations=[4124, 4125, 4126, 4127], deleted equipment=[3763, 3764], retained retired history=[], errors=0
- Equipment quantity cleanup · marker=eqqty-ad7e437e, locations=[4128, 4129, 4130, 4131], deleted equipment=[3767, 3766, 3765], retained retired history=[], errors=0
- Equipment quantity cleanup · marker=eqqty-40616298, locations=[4116, 4117, 4118, 4119], deleted equipment=[3759, 3758], retained retired history=[], errors=0
