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

WebUI.delay(2)

WebUI.click(findTestObject('01_Login/Rekam_Baru/button_Masuk'))

WebUI.delay(2)

WebUI.click(findTestObject('05_Dashboard_HRD/Menu_dan_Kartu/a_Master Data Pegawai'))

WebUI.delay(2)

WebUI.click(findTestObject('DATA PEGAWAI/Page_Manajemen Data Pegawai - SIMK RS Fatima/a_Tambah Pegawai'), FailureHandling.STOP_ON_FAILURE)

WebUI.delay(2)

WebUI.setText(findTestObject('DATA PEGAWAI/Page_SIMK RS Fatima Parepare/input__nip'), '00735')

WebUI.delay(2)

WebUI.setText(findTestObject('DATA PEGAWAI/Page_SIMK RS Fatima Parepare/input__nama'), 'Sabarina, S.Kep.Ns')

WebUI.delay(2)

WebUI.selectOptionByLabel(findTestObject('DATA PEGAWAI/Page_SIMK RS Fatima Parepare/select_-- Pilih Unit Kerja --              _58630b'), 
    'Bangsal Bernadeth (Umum)', false)

WebUI.delay(2)

WebUI.setText(findTestObject('DATA PEGAWAI/Page_SIMK RS Fatima Parepare/input__jabatan'), 'Perawat Pelaksana')

WebUI.delay(2)

WebUI.selectOptionByLabel(findTestObject('DATA PEGAWAI/Page_SIMK RS Fatima Parepare/select_Pegawai Kontrak (PKWT)              _159cd6'), 
    'Pegawai Kontrak (PKWT)', false)

WebUI.delay(2)

WebUI.setText(findTestObject('DATA PEGAWAI/Page_SIMK RS Fatima Parepare/input__tanggal_masuk'), '03-10-2023')

WebUI.delay(2)

WebUI.setText(findTestObject('DATA PEGAWAI/Page_SIMK RS Fatima Parepare/input__tanggal_berakhir_kontrak'), '02-10-2023')

WebUI.delay(2)

WebUI.setText(findTestObject('DATA PEGAWAI/Page_SIMK RS Fatima Parepare/input__no_hp'), '085340168432')

WebUI.delay(2)

WebUI.selectOptionByLabel(findTestObject('DATA PEGAWAI/Page_SIMK RS Fatima Parepare/select_Aktif Bekerja                       _a69635'), 
    'Aktif Bekerja', false)

WebUI.delay(2)

WebUI.click(findTestObject('DATA PEGAWAI/Page_SIMK RS Fatima Parepare/button_Simpan Data Pegawai'))

WebUI.delay(3)

WebUI.closeBrowser()

