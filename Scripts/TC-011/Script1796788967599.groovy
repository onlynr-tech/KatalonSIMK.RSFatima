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

WebUI.setText(findTestObject('LOGIN/Page_SIM Kepegawaian - SIMK RS Fatima Parepare/input_Username_login'), '01149')

WebUI.setEncryptedText(findTestObject('LOGIN/Page_SIM Kepegawaian - SIMK RS Fatima Parepare/input_Password_password'), 'l1j0uRz8Wyg=')

WebUI.click(findTestObject('LOGIN/Page_SIM Kepegawaian - SIMK RS Fatima Parepare/button_Masuk'))

WebUI.click(findTestObject('HAK AKSES/Page_Dashboard HRD - SIMK RS Fatima/a_Master Data Pegawai'))

WebUI.click(findTestObject('DATA PEGAWAI/Page_Manajemen Data Pegawai - SIMK RS Fatima/a_Tambah Pegawai'), FailureHandling.STOP_ON_FAILURE)

WebUI.setText(findTestObject('DATA PEGAWAI/Page_SIMK RS Fatima Parepare/input__nip'), '00735')

WebUI.setText(findTestObject('DATA PEGAWAI/Page_SIMK RS Fatima Parepare/input__nama'), 'Sabarina, S.Kep.Ns')

WebUI.selectOptionByLabel(findTestObject('DATA PEGAWAI/Page_SIMK RS Fatima Parepare/select_-- Pilih Unit Kerja --              _58630b'), 
    'Bangsal Bernadeth (Umum)', false)

WebUI.setText(findTestObject('DATA PEGAWAI/Page_SIMK RS Fatima Parepare/input__jabatan'), 'Perawat Pelaksana')

WebUI.selectOptionByLabel(findTestObject('DATA PEGAWAI/Page_SIMK RS Fatima Parepare/select_Pegawai Kontrak (PKWT)              _159cd6'), 
    'Pegawai Kontrak (PKWT)', false)

WebUI.setText(findTestObject('DATA PEGAWAI/Page_SIMK RS Fatima Parepare/input__tanggal_masuk'), '03-10-2023')

WebUI.setText(findTestObject('DATA PEGAWAI/Page_SIMK RS Fatima Parepare/input__tanggal_berakhir_kontrak'), '02-10-2023')

WebUI.setText(findTestObject('DATA PEGAWAI/Page_SIMK RS Fatima Parepare/input__no_hp'), '085340168432')

WebUI.selectOptionByLabel(findTestObject('DATA PEGAWAI/Page_SIMK RS Fatima Parepare/select_Aktif Bekerja                       _a69635'), 
    'Aktif Bekerja', false)

WebUI.click(findTestObject('DATA PEGAWAI/Page_SIMK RS Fatima Parepare/button_Simpan Data Pegawai'))

WebUI.delay(3)

WebUI.closeBrowser()

