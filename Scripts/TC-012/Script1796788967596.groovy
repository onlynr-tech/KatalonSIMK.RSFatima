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
import com.kms.katalon.core.testobject.ConditionType as ConditionType
import com.kms.katalon.core.webservice.keyword.WSBuiltInKeywords as WS
import com.kms.katalon.core.webui.keyword.WebUiBuiltInKeywords as WebUI
import com.kms.katalon.core.windows.keyword.WindowsBuiltinKeywords as Windows
import internal.GlobalVariable as GlobalVariable
import org.openqa.selenium.Keys as Keys

WebUI.openBrowser('')

WebUI.maximizeWindow()

WebUI.navigateToUrl('https://simk-rsfatima.web.id')

WebUI.setText(findTestObject('01_Login/Rekam_Baru/input_Username_login'), '01149')

WebUI.setEncryptedText(findTestObject('01_Login/Rekam_Baru/input_Password_password'), 'l1j0uRz8Wyg=')

WebUI.click(findTestObject('01_Login/Rekam_Baru/button_Masuk'))

WebUI.waitForElementClickable(findTestObject('05_Dashboard_HRD/Menu_dan_Kartu/a_Master Data Pegawai'), 15)

WebUI.click(findTestObject('05_Dashboard_HRD/Menu_dan_Kartu/a_Master Data Pegawai'))

WebUI.waitForElementVisible(findTestObject('DATA PEGAWAI/Page_Manajemen Data Pegawai - SIMK RS Fatima/input_Tambah Pegawai_pegawaiSearch'), 
    15)

WebUI.setText(findTestObject('DATA PEGAWAI/Page_Manajemen Data Pegawai - SIMK RS Fatima/input_Tambah Pegawai_pegawaiSearch'), 
    'Sabarina, S.Kep, Ns')

WebUI.delay(2)

WebUI.waitForElementClickable(findTestObject('DATA PEGAWAI/Page_Manajemen Data Pegawai - SIMK RS Fatima/svg_Aktif_w-4 h-4'), 
    10)

WebUI.click(findTestObject('DATA PEGAWAI/Page_Manajemen Data Pegawai - SIMK RS Fatima/svg_Aktif_w-4 h-4'))

WebUI.waitForElementClickable(findTestObject('DATA PEGAWAI/Page_SIMK RS Fatima Parepare/button_Ubah Peran'), 10)

WebUI.click(findTestObject('DATA PEGAWAI/Page_SIMK RS Fatima Parepare/button_Ubah Peran'))

TestObject kasub = new TestObject('kasub')

kasub.addProperty('xpath', ConditionType.EQUALS, '//div[@id=\'modal-ubah-role\']//label[contains(normalize-space(.),\'Kasub\')]')

WebUI.waitForElementVisible(kasub, 10)

WebUI.executeJavaScript('\n    var radio = document.querySelector("#modal-ubah-role input[type=\'radio\']");\n    radio.value = \'SuperAdmin\';\n    radio.checked = true;\n    radio.dispatchEvent(new Event(\'change\', { bubbles: true }));\n', 
    null)

WebUI.click(findTestObject('07_Manajemen_Data_Pegawai/button_Simpan Peran Akses'))

WebUI.delay(2)

WebUI.verifyTextPresent('Peran yang dipilih tidak terdaftar dalam sistem.', false)

WebUI.closeBrowser()

