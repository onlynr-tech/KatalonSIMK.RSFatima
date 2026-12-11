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

WebUI.setText(findTestObject('01_Login/Rekam_Baru/input_Masukkan Username Anda'), '00911')

WebUI.setEncryptedText(findTestObject('01_Login/Rekam_Baru/input_Masukkan Password Anda'), 'p5aa0xNoNLk=')

WebUI.delay(2)

WebUI.click(findTestObject('01_Login/Rekam_Baru/button_Masuk_2'))

WebUI.delay(2)

WebUI.click(findTestObject('02_Dashboard_Pegawai/Rekam_Baru/a_Perizinan Cuti'))

WebUI.delay(2)

WebUI.click(findTestObject('04_Cuti_dan_Persetujuan/Daftar_dan_Detail_Cuti/Rekam_Baru/span_Ajukan Cuti Baru'))

WebUI.delay(2)

WebUI.selectOptionByLabel(findTestObject('04_Cuti_dan_Persetujuan/Pengajuan_Cuti/Rekam_Baru/select_Jenis _ Kategori Cuti _'), 
    'Cuti Alasan Penting', false)

WebUI.delay(2)

WebUI.setText(findTestObject('04_Cuti_dan_Persetujuan/Pengajuan_Cuti/input__tanggal_mulai_display'), '14/01/27')

WebUI.delay(2)

WebUI.setText(findTestObject('04_Cuti_dan_Persetujuan/Pengajuan_Cuti/input__tanggal_selesai_display'), '21/01/27')

WebUI.delay(2)

WebUI.selectOptionByLabel(findTestObject('04_Cuti_dan_Persetujuan/Pengajuan_Cuti/Rekam_Baru/select_Kategori Alasan Cuti _'), 
    'Kondisi Darurat / Mendesak (Wajib Bukti)', false)

WebUI.delay(2)

WebUI.setText(findTestObject('04_Cuti_dan_Persetujuan/Pengajuan_Cuti/Rekam_Baru/textarea_Tuliskan keterangan detail mengenai per'), 
    'URUSAN PENTING')

WebUI.delay(2)

WebUI.click(findTestObject('04_Cuti_dan_Persetujuan/Pengajuan_Cuti/Rekam_Baru/label_Surat Pernyataan Sementara'))

WebUI.delay(2)

WebUI.click(findTestObject('04_Cuti_dan_Persetujuan/Pengajuan_Cuti/Rekam_Baru/span_Lanjutkan Pengajuan'))

WebUI.delay(2)

WebUI.click(findTestObject('04_Cuti_dan_Persetujuan/Pengajuan_Cuti/Rekam_Baru/span_Gunakan Tanda Tangan Tersimpan'))

WebUI.delay(2)

WebUI.click(findTestObject('04_Cuti_dan_Persetujuan/Pengajuan_Cuti/Rekam_Baru/span_Kirim Pengajuan'))

WebUI.delay(2)

WebUI.click(findTestObject('04_Cuti_dan_Persetujuan/Pengajuan_Cuti/button_Ya, Lanjutkan'))

WebUI.delay(2)

WebUI.click(findTestObject('04_Cuti_dan_Persetujuan/Pengajuan_Cuti/Rekam_Baru/button_Keluar Sistem'))

WebUI.delay(2)

WebUI.setText(findTestObject('01_Login/Rekam_Baru/input_Masukkan Username Anda'), '00756')

WebUI.setText(findTestObject('01_Login/Rekam_Baru/input_Masukkan Password Anda'), '00756')

WebUI.delay(2)

WebUI.click(findTestObject('01_Login/Rekam_Baru/button_Masuk_2'))

WebUI.delay(2)

WebUI.click(findTestObject('06_Dashboard_Kasub_Kabag/Kasub_Rekam_Baru/span_Perizinan Cuti'))

WebUI.delay(2)

WebUI.click(findTestObject('04_Cuti_dan_Persetujuan/Daftar_dan_Detail_Cuti/Rekam_Baru/a_Persetujuan Cuti'))

WebUI.delay(2)

WebUI.click(findTestObject('04_Cuti_dan_Persetujuan/Persetujuan_dan_Peninjauan/a_TinjauWandaErna'))

WebUI.delay(2)

WebUI.verifyTextPresent('Belum Terverifikasi', false)

WebUI.delay(2)

WebUI.closeBrowser()

