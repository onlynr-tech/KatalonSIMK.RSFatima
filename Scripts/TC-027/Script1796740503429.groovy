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

WebUI.setText(findTestObject('01_Login/Rekam_Baru/input_Masukkan Username Anda'), '00735')

WebUI.setEncryptedText(findTestObject('01_Login/Rekam_Baru/input_Masukkan Password Anda'), '/bmGRXnOmDU=')

WebUI.delay(2)

WebUI.click(findTestObject('01_Login/Rekam_Baru/button_Masuk_2'))

WebUI.delay(2)

WebUI.click(findTestObject('02_Dashboard_Pegawai/Rekam_Baru/a_Pelatihan'))

WebUI.delay(2)

WebUI.click(findTestObject('03_Pelatihan/Form_Catat_Pelatihan/span_Catat Pelatihan Baru'))

WebUI.click(findTestObject('09_Komponen_Umum/label_Catat Mandiri _ Ketik Bebas'))

WebUI.delay(2)

WebUI.setText(findTestObject('09_Komponen_Umum/input_Contoh_ Workshop Penanganan Kasus Kegawatd'), 'Pelatihan uji jam Teks')

WebUI.delay(2)

WebUI.setText(findTestObject('03_Pelatihan/Form_Catat_Pelatihan/input_Jumlah Jam Pelatihan (Jam Pelajaran) _'), 'ABC')

WebUI.delay(2)

WebUI.setText(findTestObject('09_Komponen_Umum/input_Tanggal Mulai Pelaksanaan _'), '11-11-2026')

WebUI.delay(2)

WebUI.setText(findTestObject('03_Pelatihan/Form_Catat_Pelatihan/input__tanggal_selesai'), '11-11-2026')

WebUI.delay(3)

WebUI.setText(findTestObject('09_Komponen_Umum/input_Contoh_ Kemenkes RI _ IDI _ PPNI _ Diklat'), 'Komite mutu RS fatima')

WebUI.delay(2)

WebUI.click(findTestObject('03_Pelatihan/Form_Catat_Pelatihan/span_Simpan Riwayat Pelatihan'))

WebUI.delay(2)

WebUI.click(findTestObject('01_Login/Rekam_Baru/button_Keluar Sistem'))

WebUI.setText(findTestObject('01_Login/input_Username_login'), '01149')

WebUI.setEncryptedText(findTestObject('01_Login/input_Password_password'), 'l1j0uRz8Wyg=')

WebUI.delay(2)

WebUI.click(findTestObject('01_Login/button_Masuk'))

WebUI.delay(2)

WebUI.click(findTestObject('05_Dashboard_HRD/Menu_dan_Kartu/a_Monitoring Pelatihan'))

WebUI.delay(2)

WebUI.setText(findTestObject('03_Pelatihan/Monitoring_Pelatihan_HRD/input_Cari Pegawai_search'), 'Sabarina')

WebUI.delay(2)

WebUI.click(findTestObject('03_Pelatihan/Monitoring_Pelatihan_HRD/Rincian_Pegawai/a_RincianSabarina'))

WebUI.delay(2)

/** End intention */
WebUI.closeBrowser()

