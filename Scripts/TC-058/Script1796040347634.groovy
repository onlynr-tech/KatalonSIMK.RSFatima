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

WebUI.setText(findTestObject('01_Login/input_Username_login'), '00882')

WebUI.setEncryptedText(findTestObject('01_Login/input_Password_password'), 'lotLSEXxX3Q=')

WebUI.click(findTestObject('01_Login/button_Masuk'))

WebUI.delay(3)

WebUI.click(findTestObject('06_Dashboard_Kasub_Kabag/Kabag/a_Persetujuan Cuti'))

WebUI.delay(3)

WebUI.scrollToElement(findTestObject('04_Cuti_dan_Persetujuan/Persetujuan_dan_Peninjauan/a_Tinjau_Syamsyam'), 3)

WebUI.click(findTestObject('04_Cuti_dan_Persetujuan/Persetujuan_dan_Peninjauan/a_Tinjau_Syamsyam'))

WebUI.delay(2)

WebUI.click(findTestObject('04_Cuti_dan_Persetujuan/Persetujuan_dan_Peninjauan/button_Setuju'))

WebUI.delay(2)

WebUI.click(findTestObject('04_Cuti_dan_Persetujuan/Persetujuan_dan_Peninjauan/button_Gunakan  Setujui Permohonan'))

WebUI.delay(4)

WebUI.click(findTestObject('02_Dashboard_Pegawai/button_Keluar Sistem'))

WebUI.delay(2)

WebUI.setText(findTestObject('01_Login/input_Username_login'), '00474')

WebUI.setEncryptedText(findTestObject('01_Login/input_Password_password'), 'eCYsmfz0btc=')

WebUI.click(findTestObject('01_Login/button_Masuk'))

WebUI.delay(3)

WebUI.click(findTestObject('06_Dashboard_Kasub_Kabag/Kabag/a_Persetujuan Cuti'))

WebUI.delay(2)

WebUI.scrollToElement(findTestObject('04_Cuti_dan_Persetujuan/Persetujuan_dan_Peninjauan/a_Tinjau_Syamsyam'), 3)

WebUI.click(findTestObject('04_Cuti_dan_Persetujuan/Persetujuan_dan_Peninjauan/a_Tinjau_Syamsyam'))

WebUI.delay(2)

WebUI.scrollToElement(findTestObject('04_Cuti_dan_Persetujuan/Persetujuan_dan_Peninjauan/button_Tolak'), 3)

WebUI.click(findTestObject('04_Cuti_dan_Persetujuan/Persetujuan_dan_Peninjauan/button_Tolak'))

WebUI.delay(2)

WebUI.setText(findTestObject('04_Cuti_dan_Persetujuan/Persetujuan_dan_Peninjauan/textarea__alasan_penolakan'), 'Jadwal operasi padat pada periode tersebut')

WebUI.delay(2)

WebUI.click(findTestObject('04_Cuti_dan_Persetujuan/Persetujuan_dan_Peninjauan/button_Tolak Permohonan Cuti'))

WebUI.delay(4)

WebUI.click(findTestObject('02_Dashboard_Pegawai/button_Keluar Sistem'))

WebUI.delay(3)

WebUI.setText(findTestObject('01_Login/input_Username_login'), '00764')

WebUI.setEncryptedText(findTestObject('01_Login/input_Password_password'), 'ipqRO8lfUtQ=')

WebUI.click(findTestObject('01_Login/button_Masuk'))

WebUI.delay(3)

WebUI.click(findTestObject('02_Dashboard_Pegawai/a_Perizinan Cuti                           _0632fe'))

WebUI.delay(3)

WebUI.scrollToElement(findTestObject('04_Cuti_dan_Persetujuan/Daftar_dan_Detail_Cuti/div_Riwayat Permohonan Cuti Anda'), 
    3)

WebUI.delay(2)

WebUI.verifyTextPresent('Rejected', false)

WebUI.click(findTestObject('02_Dashboard_Pegawai/button_Keluar Sistem'))

WebUI.setText(findTestObject('01_Login/input_Username_login'), '01149')

WebUI.setEncryptedText(findTestObject('01_Login/input_Password_password'), 'l1j0uRz8Wyg=')

WebUI.click(findTestObject('01_Login/button_Masuk'))

WebUI.delay(3)

WebUI.click(findTestObject('06_Dashboard_Kasub_Kabag/Kabag/a_Persetujuan Cuti'))

WebUI.delay(2)

WebUI.verifyTextNotPresent('Syamsyam', false)

WebUI.delay(5)

WebUI.closeBrowser()

