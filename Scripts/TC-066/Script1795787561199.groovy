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

WebUI.click(findTestObject('05_Dashboard_HRD/Menu_dan_Kartu/a_Laporan'))

WebUI.setText(findTestObject('05_Dashboard_HRD/Monitoring_Kontrak_dan_Laporan/input_Tanggal Awal Periode_kontrak_mulai'), 
    '01/01/2026')

WebUI.delay(1)

WebUI.setText(findTestObject('05_Dashboard_HRD/Monitoring_Kontrak_dan_Laporan/input_Tanggal Akhir Periode_kontrak_selesai'), 
    '31/12/2026')

WebUI.delay(2)

WebUI.click(findTestObject('05_Dashboard_HRD/Monitoring_Kontrak_dan_Laporan/button_Unduh Rekap Kontrak (.xlsx)'))

WebUI.delay(4)

WebUI.selectOptionByLabel(findTestObject('05_Dashboard_HRD/Monitoring_Kontrak_dan_Laporan/select_Tahun 2026 (Target 20 Jam  Thn)'), 
    'Tahun 2026 (Target: 20 Jam / Thn)', false)

WebUI.delay(2)

WebUI.click(findTestObject('05_Dashboard_HRD/Menu_dan_Kartu/button_Unduh Rekap Pelatihan (.pdf)'))

WebUI.delay(4)

WebUI.setText(findTestObject('05_Dashboard_HRD/Monitoring_Kontrak_dan_Laporan/input_Tanggal Awal Periode_cuti_mulai'), '01/11/2026', 
    FailureHandling.STOP_ON_FAILURE)

WebUI.delay(1)

WebUI.setText(findTestObject('05_Dashboard_HRD/Monitoring_Kontrak_dan_Laporan/input_Tanggal Akhir Periode_cuti_selesai'), 
    '31/01/2027')

WebUI.delay(2)

WebUI.click(findTestObject('05_Dashboard_HRD/Monitoring_Kontrak_dan_Laporan/button_Unduh Rekap Cuti (.pdf)'))

WebUI.delay(6)

WebUI.closeBrowser()

