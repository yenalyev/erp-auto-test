```xml
<?xml version="1.0" encoding="UTF-8"?>
<testng-results ignored="0" total="1" passed="0" failed="1" skipped="0">
  <reporter-output>
  </reporter-output>
  <suite started-at="2026-12-15T14:20:46 EET" name="Surefire suite" finished-at="2026-12-15T14:21:16 EET" duration-ms="30671">
    <groups>
    </groups>
    <test started-at="2026-12-15T14:20:46 EET" name="Surefire test" finished-at="2026-12-15T14:21:16 EET" duration-ms="30671">
      <class name="com.erp.tests.ui.DefectAttachmentsUiTest">
        <test-method is-config="true" signature="globalSetup()[pri:0, instance:com.erp.tests.ui.DefectAttachmentsUiTest@67064bdc]" started-at="2026-12-15T14:20:39 EET" name="globalSetup" finished-at="2026-12-15T14:20:46 EET" duration-ms="7206" status="PASS">
          <reporter-output>
          </reporter-output>
        </test-method> <!-- globalSetup -->
        <test-method is-config="true" signature="baseTestClassSetup()[pri:0, instance:com.erp.tests.ui.DefectAttachmentsUiTest@67064bdc]" started-at="2026-12-15T14:20:46 EET" name="baseTestClassSetup" finished-at="2026-12-15T14:20:46 EET" duration-ms="46" status="PASS">
          <reporter-output>
          </reporter-output>
        </test-method> <!-- baseTestClassSetup -->
        <test-method is-config="true" signature="prepareAttachments()[pri:0, instance:com.erp.tests.ui.DefectAttachmentsUiTest@67064bdc]" started-at="2026-12-15T14:20:46 EET" name="prepareAttachments" finished-at="2026-12-15T14:21:02 EET" duration-ms="16142" status="PASS">
          <reporter-output>
          </reporter-output>
        </test-method> <!-- prepareAttachments -->
        <test-method is-config="true" signature="testSetup()[pri:0, instance:com.erp.tests.ui.DefectAttachmentsUiTest@67064bdc]" started-at="2026-12-15T14:21:02 EET" name="testSetup" finished-at="2026-12-15T14:21:02 EET" duration-ms="89" status="PASS">
          <reporter-output>
          </reporter-output>
        </test-method> <!-- testSetup -->
        <test-method is-config="true" signature="prepareSession()[pri:0, instance:com.erp.tests.ui.DefectAttachmentsUiTest@67064bdc]" started-at="2026-12-15T14:21:02 EET" name="prepareSession" finished-at="2026-12-15T14:21:02 EET" duration-ms="19" status="PASS">
          <reporter-output>
          </reporter-output>
        </test-method> <!-- prepareSession -->
        <test-method signature="overflowIsRedAndBlocksSaveUntilRemoved()[pri:0, instance:com.erp.tests.ui.DefectAttachmentsUiTest@67064bdc]" started-at="2026-12-15T14:21:02 EET" name="overflowIsRedAndBlocksSaveUntilRemoved" finished-at="2026-12-15T14:21:07 EET" duration-ms="4919" status="FAIL">
          <exception class="org.assertj.core.error.AssertJMultipleFailuresError">
            <message>
              <![CDATA[
Multiple Failures (1 failure)
-- failure 1 --
Expecting actual:
  "Цукерочка
Toggle Sidebar
DEV
Робочий простір
def-att-a1b4bdb0-loc_1797337255008_T3
Виробництво
Проєктне виробництво
Видати/Отримати
Логістика
Мої заявки на транспорт
Заявки на транспорт
Відстеження ресурсів
Замовлення
Залишки
Майно
Персонал
Інвентаризація
Брак
Списання
Історія операцій
Мої посилки
Посилки до отримання
Виробничі плани
Експорт даних
Аналітика
Планування
Облік МО
Арсенал
Документарний облік
Словники
Техкарти
Локації/Організми
Ресурси
Словники Файти
3148
Доступ
def-att-a1b4bdb0-loc_1797337255008_T3
Max dfdsfdsfs
Редагування запису браку
РЕСУРС
ТИП БРАКУ
Склад
Виробництво
Переміщення
Переміщення з підрозділів
Склад
ДАТА БРАКУ
КІЛЬКІСТЬ

Залишок на складі: 99 шт

ОПИС
Документи
within.pdf
overflow.pdf
Додати файли
або перетягніть
Разом: 51 МБ з 50 МБ
Перевищено загальний розмір на 1 МБ.
Скасувати
Зберегти зміни"
to contain:
  ["Перевищено загальний розмір на 1 МБ. Приберіть частину файлів.",
    "Загальний розмір файлів більший за 50 МБ"]
but could not find:
  ["Перевищено загальний розмір на 1 МБ. Приберіть частину файлів.",
    "Загальний розмір файлів більший за 50 МБ"]
 
at DefectAttachmentsUiTest.overflowIsRedAndBlocksSaveUntilRemoved(DefectAttachmentsUiTest.java:100)]]>
            </message>
            <full-stacktrace>
              <![CDATA[org.assertj.core.error.AssertJMultipleFailuresError: 
Multiple Failures (1 failure)
-- failure 1 --
Expecting actual:
  "Цукерочка
Toggle Sidebar
DEV
Робочий простір
def-att-a1b4bdb0-loc_1797337255008_T3
Виробництво
Проєктне виробництво
Видати/Отримати
Логістика
Мої заявки на транспорт
Заявки на транспорт
Відстеження ресурсів
Замовлення
Залишки
Майно
Персонал
Інвентаризація
Брак
Списання
Історія операцій
Мої посилки
Посилки до отримання
Виробничі плани
Експорт даних
Аналітика
Планування
Облік МО
Арсенал
Документарний облік
Словники
Техкарти
Локації/Організми
Ресурси
Словники Файти
3148
Доступ
def-att-a1b4bdb0-loc_1797337255008_T3
Max dfdsfdsfs
Редагування запису браку
РЕСУРС
ТИП БРАКУ
Склад
Виробництво
Переміщення
Переміщення з підрозділів
Склад
ДАТА БРАКУ
КІЛЬКІСТЬ

Залишок на складі: 99 шт

ОПИС
Документи
within.pdf
overflow.pdf
Додати файли
або перетягніть
Разом: 51 МБ з 50 МБ
Перевищено загальний розмір на 1 МБ.
Скасувати
Зберегти зміни"
to contain:
  ["Перевищено загальний розмір на 1 МБ. Приберіть частину файлів.",
    "Загальний розмір файлів більший за 50 МБ"]
but could not find:
  ["Перевищено загальний розмір на 1 МБ. Приберіть частину файлів.",
    "Загальний розмір файлів більший за 50 МБ"]
 
at DefectAttachmentsUiTest.overflowIsRedAndBlocksSaveUntilRemoved(DefectAttachmentsUiTest.java:100)
at com.erp.tests.ui.DefectAttachmentsUiTest.overflowIsRedAndBlocksSaveUntilRemoved(DefectAttachmentsUiTest.java:109)
at java.base/jdk.internal.reflect.DirectMethodHandleAccessor.invoke(DirectMethodHandleAccessor.java:104)
at java.base/java.lang.reflect.Method.invoke(Method.java:565)
at org.testng.internal.invokers.MethodInvocationHelper.invokeMethod(MethodInvocationHelper.java:141)
at org.testng.internal.invokers.TestInvoker.invokeMethod(TestInvoker.java:686)
at org.testng.internal.invokers.TestInvoker.invokeTestMethod(TestInvoker.java:230)
at org.testng.internal.invokers.MethodRunner.runInSequence(MethodRunner.java:63)
at org.testng.internal.invokers.TestInvoker$MethodInvocationAgent.invoke(TestInvoker.java:992)
at org.testng.internal.invokers.TestInvoker.invokeTestMethods(TestInvoker.java:203)
at org.testng.internal.invokers.TestMethodWorker.invokeTestMethods(TestMethodWorker.java:154)
at org.testng.internal.invokers.TestMethodWorker.run(TestMethodWorker.java:134)
at java.base/java.util.ArrayList.forEach(ArrayList.java:1604)
at org.testng.TestRunner.privateRun(TestRunner.java:739)
at org.testng.TestRunner.run(TestRunner.java:614)
at org.testng.SuiteRunner.runTest(SuiteRunner.java:421)
at org.testng.SuiteRunner.runSequentially(SuiteRunner.java:413)
at org.testng.SuiteRunner.privateRun(SuiteRunner.java:373)
at org.testng.SuiteRunner.run(SuiteRunner.java:312)
at org.testng.SuiteRunnerWorker.runSuite(SuiteRunnerWorker.java:52)
at org.testng.SuiteRunnerWorker.run(SuiteRunnerWorker.java:95)
at org.testng.TestNG.runSuitesSequentially(TestNG.java:1274)
at org.testng.TestNG.runSuitesLocally(TestNG.java:1208)
at org.testng.TestNG.runSuites(TestNG.java:1112)
at org.testng.TestNG.run(TestNG.java:1079)
at org.apache.maven.surefire.testng.TestNGExecutor.run(TestNGExecutor.java:155)
at org.apache.maven.surefire.testng.TestNGDirectoryTestSuite.executeSingleClass(TestNGDirectoryTestSuite.java:102)
at org.apache.maven.surefire.testng.TestNGDirectoryTestSuite.execute(TestNGDirectoryTestSuite.java:91)
at org.apache.maven.surefire.testng.TestNGProvider.invoke(TestNGProvider.java:137)
at org.apache.maven.surefire.booter.ForkedBooter.runSuitesInProcess(ForkedBooter.java:385)
at org.apache.maven.surefire.booter.ForkedBooter.execute(ForkedBooter.java:162)
at org.apache.maven.surefire.booter.ForkedBooter.run(ForkedBooter.java:507)
at org.apache.maven.surefire.booter.ForkedBooter.main(ForkedBooter.java:495)
]]>
            </full-stacktrace>
          </exception> <!-- org.assertj.core.error.AssertJMultipleFailuresError -->
          <reporter-output>
          </reporter-output>
        </test-method> <!-- overflowIsRedAndBlocksSaveUntilRemoved -->
        <test-method is-config="true" signature="uiTestTeardown()[pri:0, instance:com.erp.tests.ui.DefectAttachmentsUiTest@67064bdc]" started-at="2026-12-15T14:21:07 EET" name="uiTestTeardown" finished-at="2026-12-15T14:21:07 EET" duration-ms="6" status="PASS">
          <reporter-output>
          </reporter-output>
        </test-method> <!-- uiTestTeardown -->
        <test-method is-config="true" signature="testTeardown()[pri:0, instance:com.erp.tests.ui.DefectAttachmentsUiTest@67064bdc]" started-at="2026-12-15T14:21:07 EET" name="testTeardown" finished-at="2026-12-15T14:21:07 EET" duration-ms="2" status="PASS">
          <reporter-output>
          </reporter-output>
        </test-method> <!-- testTeardown -->
        <test-method is-config="true" signature="cleanupAttachments()[pri:0, instance:com.erp.tests.ui.DefectAttachmentsUiTest@67064bdc]" started-at="2026-12-15T14:21:07 EET" name="cleanupAttachments" finished-at="2026-12-15T14:21:16 EET" duration-ms="9122" status="PASS">
          <reporter-output>
          </reporter-output>
        </test-method> <!-- cleanupAttachments -->
        <test-method is-config="true" signature="classTeardown()[pri:0, instance:com.erp.tests.ui.DefectAttachmentsUiTest@67064bdc]" started-at="2026-12-15T14:21:16 EET" name="classTeardown" finished-at="2026-12-15T14:21:16 EET" duration-ms="4" status="PASS">
          <reporter-output>
          </reporter-output>
        </test-method> <!-- classTeardown -->
        <test-method is-config="true" signature="globalTeardown()[pri:0, instance:com.erp.tests.ui.DefectAttachmentsUiTest@67064bdc]" started-at="2026-12-15T14:21:16 EET" name="globalTeardown" finished-at="2026-12-15T14:21:17 EET" duration-ms="130" status="PASS">
          <reporter-output>
          </reporter-output>
        </test-method> <!-- globalTeardown -->
      </class> <!-- com.erp.tests.ui.DefectAttachmentsUiTest -->
    </test> <!-- Surefire test -->
  </suite> <!-- Surefire suite -->
</testng-results>

```
