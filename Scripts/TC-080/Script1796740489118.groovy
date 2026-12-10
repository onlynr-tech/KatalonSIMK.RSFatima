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

WebUI.setText(findTestObject('Page_SIM Kepegawaian - SIMK RS Fatima Parepare/input_Masukkan Username Anda'), '00005')

WebUI.setEncryptedText(findTestObject('Page_SIM Kepegawaian - SIMK RS Fatima Parepare/input_Masukkan Password Anda'), 'A2r7hvYg7dQ=')

WebUI.click(findTestObject('Page_SIM Kepegawaian - SIMK RS Fatima Parepare/button_Masuk'))

WebUI.delay(6)

WebUI.setText(findTestObject('Page_SIM Kepegawaian - SIMK RS Fatima Parepare/input_Masukkan Username Anda'), '01149')

WebUI.setEncryptedText(findTestObject('Page_SIM Kepegawaian - SIMK RS Fatima Parepare/input_Masukkan Password Anda'), 'l1j0uRz8Wyg=')

WebUI.click(findTestObject('Page_SIM Kepegawaian - SIMK RS Fatima Parepare/button_Masuk'))

WebUI.setText(findTestObject('Page_Dashboard HRD - SIMK RS Fatima/input_Pencarian cepat'), 'selpi tabita')

WebUI.click(findTestObject('Page_Dashboard HRD - SIMK RS Fatima/span_Cari'))

WebUI.setText(findTestObject('Page_SIMK RS Fatima Parepare/input_Tanggal Berakhir Masa Kontrak _'), '10/12/2027')

WebUI.click(findTestObject('Page_SIMK RS Fatima Parepare/button_Simpan Perubahan'))

WebUI.setText(findTestObject('Page_SIMK RS Fatima Parepare/input_Nomor HP _ WhatsApp Aktif _'), '0898768899')

WebUI.click(findTestObject('Page_SIMK RS Fatima Parepare/button_Simpan Perubahan'))

WebUI.click(findTestObject('Page_SIMK RS Fatima Parepare/span_Aktifkan Kembali Akun'))

WebUI.click(findTestObject('Page_SIMK RS Fatima Parepare/a_Kembali'))

WebUI.click(findTestObject('Page_Manajemen Data Pegawai - SIMK RS Fatima/button_Keluar Sistem'))

WebUI.setText(findTestObject('Page_SIM Kepegawaian - SIMK RS Fatima Parepare/input_Masukkan Username Anda'), '00005')

WebUI.setEncryptedText(findTestObject('Page_SIM Kepegawaian - SIMK RS Fatima Parepare/input_Masukkan Password Anda'), 'A2r7hvYg7dQ=')

WebUI.click(findTestObject('Page_SIM Kepegawaian - SIMK RS Fatima Parepare/button_Masuk'))

WebUI.closeBrowser()

