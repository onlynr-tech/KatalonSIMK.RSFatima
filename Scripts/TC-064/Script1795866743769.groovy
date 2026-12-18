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

WebUI.setText(findTestObject('01_Login/input_Username_login'), '00735')

WebUI.setEncryptedText(findTestObject('01_Login/input_Password_password'), '/bmGRXnOmDU=')

WebUI.click(findTestObject('01_Login/button_Masuk'))

WebUI.delay(3)

WebUI.click(findTestObject('02_Dashboard_Pegawai/a_Perizinan Cuti                           _0632fe'))

WebUI.delay(3)

WebUI.scrollToElement(findTestObject('04_Cuti_dan_Persetujuan/Daftar_dan_Detail_Cuti/div_Riwayat Permohonan Cuti Anda'), 
    3)

WebUI.delay(2)

WebUI.scrollToElement(findTestObject('04_Cuti_dan_Persetujuan/Persetujuan_dan_Peninjauan/a_Detail_Approved'), 3)

WebUI.click(findTestObject('04_Cuti_dan_Persetujuan/Persetujuan_dan_Peninjauan/a_Detail_Approved'))

WebUI.delay(3)

WebUI.click(findTestObject('04_Cuti_dan_Persetujuan/Daftar_dan_Detail_Cuti/a_Unduh PDF Final'), FailureHandling.STOP_ON_FAILURE)

WebUI.delay(5)

WebUI.closeBrowser()

