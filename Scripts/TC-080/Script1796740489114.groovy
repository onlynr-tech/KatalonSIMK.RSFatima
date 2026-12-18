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

// 1. Login sebagai HRD (01149) untuk cek status akun Sherly, Amk di Master Data Pegawai
WebUI.setText(findTestObject('01_Login/input_Username_login'), '01149')

WebUI.setEncryptedText(findTestObject('01_Login/input_Password_password'), 'l1j0uRz8Wyg=')

WebUI.click(findTestObject('01_Login/button_Masuk'))

WebUI.delay(3)

WebUI.click(findTestObject('05_Dashboard_HRD/a_Master Data Pegawai'))

WebUI.delay(2)

WebUI.setText(findTestObject('07_Manajemen_Data_Pegawai/input_Ketik nama, NIP, atau jabatan'), 'Sherly')

WebUI.delay(2)

WebUI.click(findTestObject('07_Manajemen_Data_Pegawai/a_Lihat Detail'))

WebUI.delay(2)

WebUI.scrollToElement(findTestObject('07_Manajemen_Data_Pegawai/div_Akun Akses Sistem'), 3)

WebUI.verifyTextPresent('Pegawai Tetap', false)

WebUI.delay(2)

WebUI.verifyTextPresent('Aktif', false)

WebUI.delay(2)

WebUI.click(findTestObject('07_Manajemen_Data_Pegawai/button_Keluar Sistem'))

WebUI.delay(2)

// 2. Uji login langsung menggunakan akun Pegawai Tetap (00905 - Sherly, Amk)
WebUI.setText(findTestObject('01_Login/input_Username_login'), '00905')

WebUI.setText(findTestObject('01_Login/input_Password_password'), '00905')

WebUI.click(findTestObject('01_Login/button_Masuk'))

WebUI.delay(3)

WebUI.verifyTextPresent('Sherly', false)

WebUI.delay(3)

WebUI.closeBrowser()

