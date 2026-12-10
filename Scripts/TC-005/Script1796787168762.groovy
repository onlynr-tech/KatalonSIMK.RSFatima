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

WebUI.navigateToUrl('http://simk-rsfatima.web.id')

WebUI.setText(findTestObject('LOGIN/Page_SIM Kepegawaian - SIMK RS Fatima Parepare/input_Username_login'), '01149')

WebUI.setEncryptedText(findTestObject('LOGIN/Page_SIM Kepegawaian - SIMK RS Fatima Parepare/input_Password_password'), 'l1j0uRz8Wyg=')

WebUI.click(findTestObject('LOGIN/Page_SIM Kepegawaian - SIMK RS Fatima Parepare/button_Masuk'))

WebUI.delay(3)

WebUI.click(findTestObject('HAK AKSES/Page_Dashboard HRD - SIMK RS Fatima/a_Master Data Pegawai'))

WebUI.delay(3)

WebUI.click(findTestObject('HAK AKSES/Page_Dashboard HRD - SIMK RS Fatima/a_Monitoring Kontrak                       _c6a24d'))

WebUI.delay(3)

WebUI.click(findTestObject('HAK AKSES/Page_Dashboard HRD - SIMK RS Fatima/a_Monitoring Pelatihan'))

WebUI.delay(3)

WebUI.click(findTestObject('HAK AKSES/Page_Persetujuan Cuti - SIMK RS Fatima/a_Persetujuan Cuti                                                                                                            3'))

WebUI.delay(3)

WebUI.click(findTestObject('HAK AKSES/Page_Dashboard HRD - SIMK RS Fatima/a_Konfigurasi Perizinan'))

WebUI.delay(3)

WebUI.click(findTestObject('HAK AKSES/Page_Dashboard HRD - SIMK RS Fatima/a_Laporan'))

WebUI.delay(3)

WebUI.closeBrowser()

