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

WebUI.setText(findTestObject('Page_SIM Kepegawaian/input_Username_login'), '00648')

WebUI.setEncryptedText(findTestObject('Page_SIM Kepegawaian/input_Password_password'), 'HEMFPTdMY1o=')

WebUI.click(findTestObject('Page_SIM Kepegawaian/button_Masuk'))

WebUI.delay(3)

WebUI.click(findTestObject('Page_Dashboard Kabag/a_Konfigurasi Perizinan'))

WebUI.delay(2)

WebUI.scrollToElement(findTestObject('Page_Konfigurasi Penilaian Kelayakan Cuti/div_Tingkat Kepentingan Aspek Penilaian    _a90c95'), 
    0)

WebUI.delay(2)

WebUI.setText(findTestObject('Page_Konfigurasi Penilaian Kelayakan Cuti/input_Benefit_skala_1'), '6')

WebUI.setText(findTestObject('Page_Konfigurasi Penilaian Kelayakan Cuti/input_Benefit_skala_2'), '7')

WebUI.setText(findTestObject('Page_Konfigurasi Penilaian Kelayakan Cuti/input_Cost_skala_3'), '3')

WebUI.setText(findTestObject('Page_SIMK RS Fatima Parepare/Page_Konfigurasi Penilaian Kelayakan Cuti - SIMK RS Fatima/input_Benefit_skala_4'), 
    '6')

WebUI.setText(findTestObject('Page_Konfigurasi Penilaian Kelayakan Cuti/input_Cost_skala_5'), '4')

WebUI.setText(findTestObject('Page_SIMK RS Fatima Parepare/Page_Konfigurasi Penilaian Kelayakan Cuti - SIMK RS Fatima/input_Benefit_skala_6'), 
    '7')

WebUI.click(findTestObject('Page_Konfigurasi Penilaian Kelayakan Cuti/button_Simpan Perubahan Parameter'))

WebUI.delay(2)

WebUI.click(findTestObject('Page_SIMK RS Fatima Parepare/Page_Konfigurasi Penilaian Kelayakan Cuti - SIMK RS Fatima/button_Mengerti'))

WebUI.refresh()

WebUI.setText(findTestObject('Page_Konfigurasi Penilaian Kelayakan Cuti/input__batas_layak'), '0,50')

WebUI.setText(findTestObject('Page_Konfigurasi Penilaian Kelayakan Cuti/input__batas_dipertimbangkan'), '0,60')

WebUI.scrollToElement(findTestObject('Page_Konfigurasi Penilaian Kelayakan Cuti/div_Tingkat Kepentingan Aspek Penilaian    _a90c95'), 
    0)

WebUI.click(findTestObject('Page_Konfigurasi Penilaian Kelayakan Cuti/button_Simpan Perubahan Parameter'))

WebUI.delay(4)

WebUI.closeBrowser()

