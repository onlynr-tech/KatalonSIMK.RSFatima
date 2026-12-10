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

WebUI.setText(findTestObject('Page_SIM Kepegawaian - SIMK RS Fatima Parepare/input_Masukkan Username Anda'), '00625')

WebUI.delay(5)

WebUI.setEncryptedText(findTestObject('Page_SIM Kepegawaian - SIMK RS Fatima Parepare/input_Masukkan Password Anda'), 'baBHPiQZG/Q=')

WebUI.click(findTestObject('Page_SIM Kepegawaian - SIMK RS Fatima Parepare/button_Masuk'))

WebUI.click(findTestObject('Page_Dashboard Pegawai - SIMK RS Fatima/a_Perizinan Cuti'))

WebUI.click(findTestObject('Page_Perizinan Cuti - SIMK RS Fatima/span_Ajukan Cuti Baru'))

WebUI.selectOptionByValue(findTestObject('Page_Ajukan Cuti Baru - SIMK RS Fatima/select_Jenis _ Kategori Cuti _'), '1', 
    false)

WebUI.setText(findTestObject('Page_Ajukan Cuti Baru/input__tanggal_mulai_display'), '11-01-27')

WebUI.setText(findTestObject('Page_Ajukan Cuti Baru/input__tanggal_selesai_display'), '20-01-27')

WebUI.selectOptionByLabel(findTestObject('Page_Perizinan Cuti - SIMK RS Fatima/select_-- Pilih Kategori Alasan Cuti --    _b6acd4'), 
    'Keperluan Pribadi Terencana', false)

WebUI.setText(findTestObject('Page_Ajukan Cuti Baru - SIMK RS Fatima/textarea_Tuliskan keterangan detail mengenai per'), 
    'keperluan pribadi terencana')

WebUI.delay(5)

WebUI.click(findTestObject('Page_Ajukan Cuti Baru - SIMK RS Fatima/button_btnLanjutkanPengajuan'))

WebUI.click(findTestObject('Page_Ajukan Cuti Baru - SIMK RS Fatima/span_Gunakan Tanda Tangan Tersimpan'))

WebUI.click(findTestObject('Page_Ajukan Cuti Baru - SIMK RS Fatima/span_Kirim Pengajuan'))

WebUI.click(findTestObject('Page_Ajukan Cuti Baru - SIMK RS Fatima/button_btnYaLanjutkan'))

WebUI.acceptAlert()

WebUI.closeBrowser()

