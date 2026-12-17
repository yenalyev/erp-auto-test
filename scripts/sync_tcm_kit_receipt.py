"""Maintain agreed kit receipt requirements and cases on the explicit TCM endpoints."""
import argparse,json,re,socket,functools
from pathlib import Path
import sync_tcm_product_weight as transport
import sync_tcm_relocation_batch_accounting as core
ROOT=Path(__file__).resolve().parents[1]
AUDIT=ROOT/'docs/audits/2026-12-15/kit-receipt-redesign'
FEATURE='REQ-EQU-KIT-RECEIPT'
SPECS=[
 ('API-001','AC-02','Отримання двох незалежних комплектів і закріплення складових','receivesIndependentKitsAndAssignsEveryPart','Звичайна одиниця як контроль; шаблон з антеною та 2 кабелями; два різні блоки, ручний/авто номер, assignee й опис.','GET обох kit та кожної складової: власний номер, kitId, location, assignee, опис; контрольна одиниця незмінна.'),
 ('API-002','AC-05','Оновлення шаблону впливає лише на майбутні отримання','updatesTemplateOnlyForFutureReceipts','Отримати v1; два однаково змінені блоки UPDATE; повторити отримання за v2.','Нові отримання v2; склад і версія старого kit незмінні.'),
 ('API-003','AC-06','Різний склад і зміна лише назв не оновлюють шаблон','differingBlocksAndRenamedModelsKeepTemplate','Різні блоки KEEP; потім зміна тільки моделі.','Збережений шаблон незмінний.'),
 ('API-004','AC-07','Новий шаблон та редагування й архівація без отримання','createsNewTemplateAndEditsArchivesWithoutReceipt','NEW при зміні складу; змінити назву нового шаблону; архівувати.','Старий шаблон незмінний; новий з правильною назвою; після GET ARCHIVED.'),
 ('API-005','AC-08','Дублі серійних та інвентарних номерів відхиляються атомарно','rejectsDuplicateNumbersAtomically','Дубль serial у кількості 2; повтор manual inventory у двох блоках; зайнятий inventory.','400/409; registry та контрольний kit незмінні.'),
 ('API-006','AC-08','Повтор серійного номера між комплектами дозволений','serialsCanRepeatAcrossKitsAndTemplateNamesAreValidated','Два kit з однаковим serial у межах одного отримання.','Обидва kit збережені; кожен актив перечитаний із власним inventory та kitId.'),
 ('API-009','AC-08','Нормалізація назв, обов’язкові складові та ролі','namesAreNormalizedAndTemplatesRequirePartsAndRoles','Дубль назви шаблону регістр/пробіли; порожній склад/роль; ordinary з назвою template; template/kit з назвою ordinary.','Невалідні шаблони й отримання відхилені атомарно; registry та шаблон незмінні.'),
 ('API-007','AC-02','Права обмежені створеною локацією','locationOwnerCannotReceiveIntoOtherLocation','ADMIN arrange, створити owner на recipient; receive у чужу location.','403/404; власний registry порожній; контроль незмінний.'),
 ('API-008','AC-08','Конкурентні авто та ручні номери зберігають унікальність','concurrentAutoAndManualNumbersPreserveUniqueness','Два прогріті клієнти, barrier, сумісні авто номери, потім той самий manual номер.','HTTP overlap > 0; 2 сумісні успіхи; 1 конфліктний успіх і 400/409; кожний результат GET; без дублів.'),
 ('UI-001','AC-06','Блоки, видалення й повернення складової та зміна назви','togglesFormAndKeepsBlocksIndependent','Увімкнути комплект, шаблон, два блоки; видалити/повернути антену у першому; змінити лише модель.','Назва kit заблокована; 1 за замовчуванням; блоки незалежні; для різного складу немає choice; лише модель не дає deviation.'),
 ('UI-002','AC-04','Зберегти як шаблон увімкнено за замовчуванням','plainKitDefaultsToSavingTemplate','Комплект → Без шаблону.','Видима й увімкнена опція Зберегти як шаблон. Подальше отримання й поява шаблону потребують окремої перевірки після доступності опції.'),
 ('UI-003','AC-03','Реальне UI отримання двох комплектів','receivesTwoKitsThroughUiAndReadsEveryUnit','Обрати шаблон; два kit; різні kit serial; зберегти реальним UI submit.','201; два kit та 6 окремих активів, кожен перечитаний із kitId та inventory.'),
 ('UI-004','AC-07','Створити, відредагувати та архівувати шаблон через UI','createsEditsAndArchivesTemplateWithoutReceiving','Новий шаблон; назва, роль, модель, категорія; save; edit; archive.','Шаблон доступний без отримання; нова назва видима; архівний зникає.'),
 ('UI-005','AC-08','Повтор номера блокує submit, однаковий склад дає choice','rejectsRepeatedManualInventoryAndShowsTemplateChoiceForUniformChanges','Два kit з однаковим manual номером; однаково прибрати складову.','Помилка дубля, submit disabled; choice видимий; KEEP за замовчуванням.'),
 ('UI-006','AC-08','Область перевірки серійного дубля та comma chips','serialDuplicateScopeIsOneNomenclatureOfOneKit','Два серійні через кому в кількості 2; дубль у межах одного kit; видалити дубль; той самий serial в іншому kit.','Лічильники 2/2 й 1/2; дубль всередині kit блокує; пропущений serial і повтор у різних kit дозволяють save.'),
 ('UI-007','AC-01','Звичайне майно отримується при вимкненому перемикачі','ordinaryEquipmentStillReceivesWithKitSwitchOff','Форма ordinary з вимкненим Це комплект: назва, категорія, джерело; UI submit.','201; одна окрема одиниця з inventory та правильною локацією після GET; kits порожні.'),
]
def configure():
 core.FEATURE_ID=FEATURE;core.FEATURE_PARENT_ID=None
 core.FEATURE_TITLE='Отримання комплектів обладнання з шаблонами (Редизайн)'
 core.FEATURE_DESCRIPTION='Погоджений опис користувача 2026-12-15; 9 AC. API/UI та конкурентна унікальність номерів.'
 core.FEATURE_MODULE='EQU';core.FEATURE_PRIORITY='HIGH';core.DOCUMENTATION_PATH=ROOT/'docs/REQ-EQU-KIT-RECEIPT.md'
 source=core.DOCUMENTATION_PATH.read_text(encoding='utf-8').split('КРИТЕРІЇ ПРИЙМАННЯ',1)[1]
 core.ACCEPTANCE_CRITERIA=[(f'AC-{int(n):02}',text.strip()) for n,text in re.findall(r'(?m)^(\d+)\. (.+)$',source)]
 core.CASES=[]
 for suffix,ac,title,method,action,expected in SPECS:
  ui=suffix.startswith('UI');test='TC-KIT-RCV-'+suffix
  path=('src/test/java/com/erp/tests/ui/KitReceiptUiTest.java' if ui else 'src/test/java/com/erp/tests/functional/equipment/KitReceiptApiTest.java')
  core.CASES.append(dict(testId=test,featureId=FEATURE,acKey=ac,title=title,description=path+'#'+method,
   expectedResult=expected,preconditions='ERP dev; ADMIN; створені parent/recipient/control/service та isolated catalog; scoped owner створюється окремо.',
   testData='Унікальний IP marker; category/template/kit/parts створюються тестом. Cleanup: ungroup, retire, delete власні receipt, archive templates/models/locations; повторні GET.',
   priority='HIGH',severity='MAJOR',status='ACTIVE',testType='UI' if ui else 'FUNCTIONAL',tags='kit,receipt,redesign,automated,dev',
   apiAutomationIds=[] if ui else [test],uiAutomationIds=[test] if ui else [],steps=[dict(stepOrder=1,actionText=action,expectedText=expected)]))
def sync(env):
 configure();c=transport.client(env)
 existing=c.get_optional('/api/ai/projects/1/features/'+FEATURE)
 if existing and existing.get('documentation')==core.DOCUMENTATION_PATH.read_text(encoding='utf-8') and {a['acId']:a['text'] for a in existing['acceptanceCriteria']}==dict(core.ACCEPTANCE_CRITERIA):
  result=dict(created=[],updated=[],unchanged=[])
  acs={a['acId']:a['id'] for a in existing['acceptanceCriteria']}
  for expected in core.CASES:
   path='/api/ai/projects/1/test-cases/'+expected['testId'];actual=c.get_optional(path)
   fields=['title','description','expectedResult','preconditions','testData','apiAutomationIds','uiAutomationIds','steps']
   if actual and all(actual.get(k)==expected[k] for k in fields):result['unchanged'].append(expected['testId']);continue
   payload=dict(expected,acceptanceCriterionId=acs[expected['acKey']])
   c.request('PUT' if actual else 'POST',path if actual else '/api/ai/projects/1/test-cases',payload)
   result['updated' if actual else 'created'].append(expected['testId'])
 else:result=core.sync(c)
 feature=c.request('GET','/api/ai/projects/1/features/'+FEATURE)
 assert feature['documentation']==core.DOCUMENTATION_PATH.read_text(encoding='utf-8')
 assert {a['acId']:a['text'] for a in feature['acceptanceCriteria']}==dict(core.ACCEPTANCE_CRITERIA)
 cases=[c.request('GET','/api/ai/projects/1/test-cases/'+s['testId']) for s in core.CASES]
 for expected,actual in zip(core.CASES,cases):
  for key in ['title','description','expectedResult','apiAutomationIds','uiAutomationIds']:assert expected[key]==actual[key],(actual['testId'],key)
 AUDIT.mkdir(parents=True,exist_ok=True)
 (AUDIT/f'tcm-{env}-records.json').write_text(json.dumps(dict(endpoint=c.base_url,report=result,feature=feature,cases=cases,readbackVerified=True),ensure_ascii=False,indent=2),encoding='utf-8')
 print(json.dumps(dict(environment=env,featureId=feature['id'],cases=len(cases),readbackVerified=True)))
if __name__=='__main__':
 # Windows mDNS for tcm.local can take 13s per lookup. Cache within this short-lived
 # sync process; keep the original endpoint/Host and all readback checks unchanged.
 socket.getaddrinfo=functools.lru_cache(maxsize=16)(socket.getaddrinfo)
 p=argparse.ArgumentParser();p.add_argument('environment',choices=['production','stage']);p.add_argument('--results',type=Path);a=p.parse_args()
 if a.results:transport.AUDIT=AUDIT;transport.import_results(a.environment,a.results,FEATURE)
 else:sync(a.environment)
