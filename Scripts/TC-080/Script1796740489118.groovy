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

WebUI.setText(findTestObject('01_Login/Rekam_Baru/input_Masukkan Username Anda'), '00005')

WebUI.setEncryptedText(findTestObject('01_Login/Rekam_Baru/input_Masukkan Password Anda'), 'A2r7hvYg7dQ=')

WebUI.click(findTestObject('01_Login/Rekam_Baru/button_Masuk_2'))

WebUI.delay(6)

WebUI.setText(findTestObject('01_Login/Rekam_Baru/input_Masukkan Username Anda'), '01149')

WebUI.setEncryptedText(findTestObject('01_Login/Rekam_Baru/input_Masukkan Password Anda'), 'l1j0uRz8Wyg=')

WebUI.click(findTestObject('01_Login/Rekam_Baru/button_Masuk_2'))

WebUI.setText(findTestObject('05_Dashboard_HRD/Sidebar_dan_Pencarian/input_Pencarian cepat'), 'selpi tabita')

WebUI.click(findTestObject('05_Dashboard_HRD/Sidebar_dan_Pencarian/span_Cari'))

WebUI.setText(findTestObject('05_Dashboard_HRD/Monitoring_Kontrak_dan_Laporan/input_Tanggal Berakhir Masa Kontrak _'), '10/12/2027')

WebUI.click(findTestObject('09_Komponen_Umum/button_Simpan Perubahan'))

WebUI.setText(findTestObject('09_Komponen_Umum/input_Nomor HP _ WhatsApp Aktif _'), '0898768899')

WebUI.click(findTestObject('09_Komponen_Umum/button_Simpan Perubahan'))

WebUI.click(findTestObject('07_Manajemen_Data_Pegawai/span_Aktifkan Kembali Akun'))

WebUI.click(findTestObject('09_Komponen_Umum/a_Kembali'))

WebUI.click(findTestObject('07_Manajemen_Data_Pegawai/button_Keluar Sistem'))

WebUI.setText(findTestObject('01_Login/Rekam_Baru/input_Masukkan Username Anda'), '00005')

WebUI.setEncryptedText(findTestObject('01_Login/Rekam_Baru/input_Masukkan Password Anda'), 'A2r7hvYg7dQ=')

WebUI.click(findTestObject('01_Login/Rekam_Baru/button_Masuk_2'))

WebUI.closeBrowser()

