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

// 1. Login HRD (memicu web catch-up hook di Dashboard)
WebUI.setText(findTestObject('Page_SIM Kepegawaian/input_Username_login'), '01149')

WebUI.setEncryptedText(findTestObject('Page_SIM Kepegawaian/input_Password_password'), 'l1j0uRz8Wyg=')

WebUI.click(findTestObject('Page_SIM Kepegawaian/button_Masuk'))

WebUI.delay(3)

// 2. Buka Notifikasi & cek kemunculan Marthen Langun
WebUI.click(findTestObject('Page_Dashboard Kasub/a_1'))

WebUI.delay(2)

WebUI.scrollToElement(findTestObject('Page_Dashboard HRD/div_Peringatan Kontrak 3 Bulan'), 3)

WebUI.verifyTextPresent('Marthen Langun', false)

WebUI.takeScreenshot()

WebUI.delay(2)

// 3. Buka Monitoring Kontrak
WebUI.click(findTestObject('Page_Dashboard HRD/a_Monitoring Kontrak                       _5a750f'))

WebUI.delay(2)

WebUI.click(findTestObject('Page_SIMK RS Fatima Parepare/Page_SIMK RS Fatima Parepare/a_Peringatan ( 3 Bulan)'))

WebUI.scrollToElement(findTestObject('Page_SIMK RS Fatima Parepare/div_Nomor Kontrak'), 3)

WebUI.delay(2)

// 4. Kembali ke Notifikasi & pastikan tidak duplikat (cek lewat screenshot/tampilan)
WebUI.click(findTestObject('Page_Dashboard Kasub/a_1'))

WebUI.delay(2)

WebUI.scrollToElement(findTestObject('Page_Dashboard HRD/div_Peringatan Kontrak 3 Bulan'), 3)

WebUI.verifyTextPresent('Marthen Langun', false)

WebUI.delay(3)

WebUI.takeScreenshot()

WebUI.closeBrowser()

