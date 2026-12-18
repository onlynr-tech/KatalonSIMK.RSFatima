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

WebUI.maximizeWindow()

WebUI.navigateToUrl('https://simk-rsfatima.web.id')

WebUI.setText(findTestObject('01_Login/Rekam_Baru/input_Username_login'), '01149')

WebUI.setEncryptedText(findTestObject('01_Login/Rekam_Baru/input_Password_password'), 'l1j0uRz8Wyg=')

WebUI.delay(3)

WebUI.click(findTestObject('01_Login/Rekam_Baru/button_Masuk'))

WebUI.delay(3)

WebUI.click(findTestObject('08_Notifikasi_dan_Audit_Trail/Notifikasi/a_7'))

WebUI.delay(2)

WebUI.click(findTestObject('08_Notifikasi_dan_Audit_Trail/Notifikasi/a_Semua Notifikasi'))

WebUI.scrollToElement(findTestObject('08_Notifikasi_dan_Audit_Trail/Notifikasi/div_Peringatan Kontrak 3 Bulan_MarthenLangun'), 
    2)

WebUI.verifyTextPresent('Marthen Langun', false)

WebUI.delay(3)

WebUI.click(findTestObject('08_Notifikasi_dan_Audit_Trail/Notifikasi/button_Keluar Sistem'))

WebUI.delay(3)

WebUI.setText(findTestObject('01_Login/Rekam_Baru/input_Username_login'), '00002')

WebUI.setEncryptedText(findTestObject('01_Login/Rekam_Baru/input_Password_password'), 'KHpwYanhsTo=')

WebUI.delay(3)

WebUI.click(findTestObject('01_Login/Rekam_Baru/button_Masuk'))

WebUI.delay(3)

WebUI.click(findTestObject('08_Notifikasi_dan_Audit_Trail/Notifikasi/a_7'))

WebUI.delay(5)

WebUI.closeBrowser()

