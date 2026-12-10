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

WebUI.openBrowser(null)

WebUI.navigateToUrl('https://simk-rsfatima.web.id')

WebUI.setText(findTestObject('Page_SIM Kepegawaian - SIMK RS Fatima Parepare/input_Masukkan Username Anda'), '00862')

WebUI.setEncryptedText(findTestObject('Page_SIM Kepegawaian - SIMK RS Fatima Parepare/input_Masukkan Password Anda'), 'K+qfZudbNuU=')

WebUI.click(findTestObject('Page_SIM Kepegawaian - SIMK RS Fatima Parepare/button_Masuk'))

WebUI.click(findTestObject('Page_Dashboard Pegawai - SIMK RS Fatima/a_Perizinan Cuti'))

WebUI.click(findTestObject('Page_Perizinan Cuti - SIMK RS Fatima/span_Ajukan Cuti Baru'))

WebUI.setText(findTestObject('Page_Ajukan Cuti Baru - SIMK RS Fatima/input_dd_mm_yy'), '17/01/26')

WebUI.setText(findTestObject('Page_Ajukan Cuti Baru - SIMK RS Fatima/input_dd_mm_yy_1'), '30/01/26')

WebUI.selectOptionByValue(findTestObject('Page_Ajukan Cuti Baru - SIMK RS Fatima/select_Jenis _ Kategori Cuti _'), '1', 
    false)

WebUI.setText(findTestObject('Page_Ajukan Cuti Baru - SIMK RS Fatima/textarea_Tuliskan keterangan detail mengenai per'), 
    'keperluan pribadi')

WebUI.click(findTestObject('Page_Ajukan Cuti Baru - SIMK RS Fatima/span_Lanjutkan Pengajuan'))

WebUI.delay(3)

WebUI.closeBrowser()

