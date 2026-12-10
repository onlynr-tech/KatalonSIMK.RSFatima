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

WebUI.setText(findTestObject('Page_SIM Kepegawaian - SIMK RS Fatima Parepare/input_Masukkan Username Anda'), '00638')

WebUI.setEncryptedText(findTestObject('Page_SIM Kepegawaian - SIMK RS Fatima Parepare/input_Masukkan Password Anda'), 'I2lh9EwUXQc=')

WebUI.click(findTestObject('Page_SIM Kepegawaian - SIMK RS Fatima Parepare/button_Masuk'))

WebUI.click(findTestObject('Page_Dashboard Pegawai - SIMK RS Fatima/a_Perizinan Cuti'))

WebUI.click(findTestObject('Page_Perizinan Cuti - SIMK RS Fatima/span_Ajukan Cuti Baru'))

WebUI.selectOptionByValue(findTestObject('Page_Ajukan Cuti Baru - SIMK RS Fatima/select_Jenis _ Kategori Cuti _'), '7', 
    false)

WebUI.setText(findTestObject('Page_Ajukan Cuti Baru - SIMK RS Fatima/input_dd_mm_yy'), '18/01/27')

WebUI.setText(findTestObject('Page_Ajukan Cuti Baru - SIMK RS Fatima/input_dd_mm_yy_1'), '20/01/27')

WebUI.selectOptionByValue(findTestObject('Page_Ajukan Cuti Baru - SIMK RS Fatima/select_Kategori Alasan Cuti _'), 'Kondisi darurat atau Kebutuhan mendesak', 
    false)

WebUI.setText(findTestObject('Page_Ajukan Cuti Baru - SIMK RS Fatima/textarea_Tuliskan keterangan detail mengenai per'), 
    'SAKIT')

WebUI.setText(findTestObject('Page_Ajukan Cuti Baru - SIMK RS Fatima/input_Unggah Berkas (Format_ PDF, JPG, JPEG, PNG'), 
    'C:\\Users\\ASUS\\OneDrive\\Documents\\SEMESTER 5\\PSI\\FATIMA\\Test_Case_BULOG_Format_Gambar.xlsx')

WebUI.click(findTestObject('Page_SIMK RS Fatima Parepare/Page_Ajukan Cuti Baru - SIMK RS Fatima/button_Mengerti'))

WebUI.click(findTestObject('Page_Detail Cuti - SIMK RS Fatima/span_Keluar Sistem'))

WebUI.setText(findTestObject('Page_SIM Kepegawaian - SIMK RS Fatima Parepare/input_Masukkan Username Anda'), '00756')

WebUI.setEncryptedText(findTestObject('Page_SIM Kepegawaian - SIMK RS Fatima Parepare/input_Masukkan Password Anda'), 'MjIEL5kLcK4=')

WebUI.click(findTestObject('Page_SIM Kepegawaian - SIMK RS Fatima Parepare/button_Masuk'))

WebUI.click(findTestObject('Page_Dashboard Kasub - SIMK RS Fatima/span_Persetujuan Cuti'))

WebUI.delay(5)

WebUI.closeBrowser()

