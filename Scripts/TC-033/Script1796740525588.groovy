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

WebUI.setText(findTestObject('01_Login/Rekam_Baru/input_Masukkan Username Anda'), '00764')

WebUI.setEncryptedText(findTestObject('01_Login/Rekam_Baru/input_Masukkan Password Anda'), 'ipqRO8lfUtQ=')

WebUI.click(findTestObject('01_Login/button_Masuk'))

WebUI.delay(3)

WebUI.click(findTestObject('02_Dashboard_Pegawai/Rekam_Baru/a_Perizinan Cuti'))

WebUI.delay(2)

WebUI.click(findTestObject('04_Cuti_dan_Persetujuan/Daftar_dan_Detail_Cuti/a_Ajukan Cuti Baru'))

WebUI.selectOptionByLabel(findTestObject('04_Cuti_dan_Persetujuan/Pengajuan_Cuti/select_-- Pilih Kategori Cuti --'), 'Cuti Tahunan', 
    false)

WebUI.delay(2)

WebUI.setText(findTestObject('04_Cuti_dan_Persetujuan/Pengajuan_Cuti/input__tanggal_mulai_display'), '16/12/26')

WebUI.setText(findTestObject('04_Cuti_dan_Persetujuan/Pengajuan_Cuti/input__tanggal_selesai_display'), '27/12/26')

WebUI.delay(2)

WebUI.selectOptionByLabel(findTestObject('04_Cuti_dan_Persetujuan/Pengajuan_Cuti/select_-- Pilih Kategori Alasan Cuti --    _6da494'), 
    'Keperluan Pribadi Terencana', false)

WebUI.delay(2)

WebUI.setText(findTestObject('04_Cuti_dan_Persetujuan/Pengajuan_Cuti/textarea__alasan'), 'Liburan bersama Keluarga')

WebUI.delay(2)

WebUI.click(findTestObject('04_Cuti_dan_Persetujuan/Pengajuan_Cuti/button_Lanjutkan Pengajuan'))

WebUI.delay(2)

WebUI.click(findTestObject('04_Cuti_dan_Persetujuan/Pengajuan_Cuti/button_Gunakan Tanda Tangan Tersimpan'))

WebUI.delay(2)

WebUI.click(findTestObject('04_Cuti_dan_Persetujuan/Pengajuan_Cuti/button_Kirim Pengajuan'))

WebUI.delay(2)

WebUI.click(findTestObject('04_Cuti_dan_Persetujuan/Pengajuan_Cuti/button_Ya, Lanjutkan'))

WebUI.delay(4)

WebUI.closeBrowser()

