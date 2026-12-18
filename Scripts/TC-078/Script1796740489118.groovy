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

WebUI.maximizeWindow()

WebUI.navigateToUrl('https://simk-rsfatima.web.id')

WebUI.setText(findTestObject('01_Login/Rekam_Baru/input_Masukkan Username Anda'), '00005')

WebUI.setEncryptedText(findTestObject('01_Login/Rekam_Baru/input_Masukkan Password Anda'), 'A2r7hvYg7dQ=')

WebUI.delay(2)

WebUI.click(findTestObject('01_Login/Rekam_Baru/button_Masuk_2'))

WebUI.delay(2)

WebUI.setText(findTestObject('01_Login/Rekam_Baru/input_Masukkan Username Anda'), '01149')

WebUI.setEncryptedText(findTestObject('01_Login/Rekam_Baru/input_Masukkan Password Anda'), 'l1j0uRz8Wyg=')

WebUI.delay(2)

WebUI.click(findTestObject('01_Login/Rekam_Baru/button_Masuk_2'))

WebUI.delay(2)

WebUI.click(findTestObject('05_Dashboard_HRD/Menu_dan_Kartu/a_Monitoring Kontrak                       _5a750f'))

WebUI.delay(2)

WebUI.setText(findTestObject('05_Dashboard_HRD/Monitoring_Kontrak/New Kontrak/input_Cari Kontrak  Pegawai_search'), 'Selpi Tabita')

WebUI.delay(2)

WebUI.click(findTestObject('07_Manajemen_Data_Pegawai/a_Lihat Detail'))

WebUI.delay(2)

WebUI.click(findTestObject('05_Dashboard_HRD/Monitoring_Kontrak/New Kontrak/a_Ubah Kontrak'))

WebUI.delay(2)

WebUI.click(findTestObject('05_Dashboard_HRD/Monitoring_Kontrak/New Kontrak/label_Rumah Sakit Fatima                   _8721e5'))

WebUI.delay(2)

WebUI.setText(findTestObject('05_Dashboard_HRD/Monitoring_Kontrak/New Kontrak/input__nomor_kontrak'), '0275/PKWT/RSF/2026')

WebUI.delay(2)

WebUI.selectOptionByLabel(findTestObject('05_Dashboard_HRD/Monitoring_Kontrak/New Kontrak/select_Aktif                        Selesai_eb3655'), 
    'Aktif', false)

WebUI.delay(2)

WebUI.setText(findTestObject('05_Dashboard_HRD/Monitoring_Kontrak/New Kontrak/input__tanggal_mulai'), '07/12/2026')

WebUI.delay(2)

WebUI.setText(findTestObject('05_Dashboard_HRD/Monitoring_Kontrak/New Kontrak/input__tanggal_berakhir'), '28/12/2027')

WebUI.delay(2)

WebUI.click(findTestObject('09_Komponen_Umum/button_Simpan Perubahan'))

WebUI.delay(2)

WebUI.click(findTestObject('05_Dashboard_HRD/a_Master Data Pegawai'))

WebUI.delay(3)

WebUI.setText(findTestObject('05_Dashboard_HRD/input_Tambah Pegawai_pegawaiSearch'), 'Salpi Tabita')

WebUI.click(findTestObject('07_Manajemen_Data_Pegawai/a_Lihat Detail'))

WebUI.delay(2)

WebUI.scrollToElement(findTestObject('07_Manajemen_Data_Pegawai/div_Akun Akses Sistem'), 3)

WebUI.delay(3)

WebUI.click(findTestObject('07_Manajemen_Data_Pegawai/button_Aktifkan Kembali Akun'))

WebUI.delay(2)

WebUI.click(findTestObject('07_Manajemen_Data_Pegawai/button_Keluar Sistem'))

WebUI.delay(2)

WebUI.setText(findTestObject('01_Login/Rekam_Baru/input_Masukkan Username Anda'), '00005')

WebUI.delay(2)

WebUI.setEncryptedText(findTestObject('01_Login/Rekam_Baru/input_Masukkan Password Anda'), 'A2r7hvYg7dQ=')

WebUI.delay(2)

WebUI.click(findTestObject('01_Login/Rekam_Baru/button_Masuk_2'))

WebUI.delay(4)

WebUI.closeBrowser()

