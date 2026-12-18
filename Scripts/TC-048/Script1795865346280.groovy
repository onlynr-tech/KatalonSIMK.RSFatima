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

WebUI.setText(findTestObject('01_Login/input_Username_login'), '01149')

WebUI.setEncryptedText(findTestObject('01_Login/input_Password_password'), 'l1j0uRz8Wyg=')

WebUI.click(findTestObject('01_Login/button_Masuk'))

WebUI.delay(3)

WebUI.click(findTestObject('06_Dashboard_Kasub_Kabag/Kasub/a_1'))

WebUI.delay(2)

WebUI.click(findTestObject('05_Dashboard_HRD/Menu_dan_Kartu/a_Monitoring  Kirim Ulang WA               _be5c98'))

WebUI.scrollToElement(findTestObject('08_Notifikasi_dan_Audit_Trail/Notifikasi/button_Kirim Ulang WA_Sherly'), 3)

WebUI.delay(2)

WebUI.click(findTestObject('05_Dashboard_HRD/a_Master Data Pegawai'))

WebUI.delay(3)

WebUI.setText(findTestObject('07_Manajemen_Data_Pegawai/input_Ketik nama, NIP, atau jabatan'), 'Sherly')

WebUI.delay(3)

WebUI.click(findTestObject('07_Manajemen_Data_Pegawai/a_Lihat Detail'))

WebUI.delay(2)

WebUI.click(findTestObject('07_Manajemen_Data_Pegawai/a_Ubah Pegawai'))

WebUI.delay(2)

WebUI.scrollToElement(findTestObject('07_Manajemen_Data_Pegawai/div_Nomor HP  WhatsApp Aktif'), 0)

WebUI.delay(2)

WebUI.setText(findTestObject('07_Manajemen_Data_Pegawai/input__no_hp'), '085954773849')

WebUI.delay(3)

WebUI.click(findTestObject('09_Komponen_Umum/button_Simpan Perubahan'))

WebUI.delay(3)

WebUI.click(findTestObject('06_Dashboard_Kasub_Kabag/Kasub/a_1'))

WebUI.delay(2)

WebUI.click(findTestObject('05_Dashboard_HRD/Menu_dan_Kartu/a_Monitoring  Kirim Ulang WA               _be5c98'))

WebUI.scrollToElement(findTestObject('08_Notifikasi_dan_Audit_Trail/Notifikasi/button_Kirim Ulang WA_Sherly'), 3)

WebUI.delay(2)

WebUI.click(findTestObject('08_Notifikasi_dan_Audit_Trail/Notifikasi/button_Kirim Ulang WA_Sherly'))

WebUI.delay(4)

WebUI.verifyTextPresent('Notifikasi WhatsApp berhasil dikirim ulang ke penerima.', false)

WebUI.takeScreenshot()

WebUI.click(findTestObject('05_Dashboard_HRD/Menu_dan_Kartu/a_Audit Trail'))

WebUI.delay(2)

WebUI.verifyTextPresent('WHATSAPP_NOTIFICATION_RESENT', false)

WebUI.delay(4)

WebUI.closeBrowser()

