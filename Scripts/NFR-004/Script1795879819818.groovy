import static com.kms.katalon.core.checkpoint.CheckpointFactory.findCheckpoint
import static com.kms.katalon.core.testcase.TestCaseFactory.findTestCase
import static com.kms.katalon.core.testdata.TestDataFactory.findTestData
import static com.kms.katalon.core.testobject.ObjectRepository.findTestObject
import static com.kms.katalon.core.testobject.ObjectRepository.findWindowsObject
import com.kms.katalon.core.checkpoint.Checkpoint as Checkpoint
import com.kms.katalon.core.cucumber.keyword.CucumberBuiltinKeywords as CucumberKW
import com.kms.katalon.core.llm.keyword.LlmKeywords as LLM
import com.kms.katalon.core.mobile.keyword.MobileBuiltInKeywords as Mobile
import com.kms.katalon.core.model.FailureHandling as FailureHandling
import com.kms.katalon.core.testcase.TestCase as TestCase
import com.kms.katalon.core.testdata.TestData as TestData
import com.kms.katalon.core.testng.keyword.TestNGBuiltinKeywords as TestNGKW
import com.kms.katalon.core.testobject.TestObject as TestObject
import com.kms.katalon.core.webservice.keyword.WSBuiltInKeywords as WS
import com.kms.katalon.core.webui.keyword.WebUiBuiltInKeywords as WebUI
import com.kms.katalon.core.windows.keyword.WindowsBuiltinKeywords as Windows
import internal.GlobalVariable as GlobalVariable
import org.openqa.selenium.Keys as Keys

WebUI.openBrowser('')

WebUI.navigateToUrl('https://simk-rsfatima.web.id')

WebUI.setText(findTestObject('Page_SIM Kepegawaian/input_Username_login'), '00735')

WebUI.setEncryptedText(findTestObject('Page_SIM Kepegawaian/input_Password_password'), '/bmGRXnOmDU=')

WebUI.click(findTestObject('Page_SIM Kepegawaian/button_Masuk'))

WebUI.delay(2)

WebUI.navigateToUrl(' https://simk-rsfatima.web.id/hrd/pegawai')

WebUI.delay(3)

WebUI.click(findTestObject('Page_SIMK RS Fatima Parepare/a_Kembali ke Dashboard Pegawai'))

WebUI.delay(2)

WebUI.click(findTestObject('Page_Dashboard Pegawai/button_Keluar Sistem'))

WebUI.delay(2)

WebUI.setText(findTestObject('Page_SIM Kepegawaian/input_Username_login'), '01149')

WebUI.setEncryptedText(findTestObject('Page_SIM Kepegawaian/input_Password_password'), 'l1j0uRz8Wyg=')

WebUI.click(findTestObject('Page_SIM Kepegawaian/button_Masuk'))

WebUI.delay(3)

WebUI.click(findTestObject('Page_Dashboard HRD/a_Audit Trail'))

WebUI.delay(2)

WebUI.verifyTextPresent('LOGIN_SUCCESS', false)

WebUI.verifyTextPresent('LOGOUT', false, FailureHandling.STOP_ON_FAILURE)

WebUI.verifyTextPresent('ACCESS_DENIED_403', false, FailureHandling.STOP_ON_FAILURE)

WebUI.takeScreenshot()

WebUI.delay(5)

WebUI.closeBrowser()

