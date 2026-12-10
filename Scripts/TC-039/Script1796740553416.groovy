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

WebUI.setText(findTestObject('Page_SIM Kepegawaian - SIMK RS Fatima Parepare/input_Masukkan Username Anda'), '00911')

WebUI.setEncryptedText(findTestObject('Page_SIM Kepegawaian - SIMK RS Fatima Parepare/input_Masukkan Password Anda'), 'p5aa0xNoNLk=')

WebUI.click(findTestObject('Page_SIM Kepegawaian - SIMK RS Fatima Parepare/button_Masuk'))

WebUI.click(findTestObject('Page_Dashboard Pegawai - SIMK RS Fatima/a_Perizinan Cuti'))

WebUI.click(findTestObject('Page_Perizinan Cuti - SIMK RS Fatima/span_Ajukan Cuti Baru'))

WebUI.selectOptionByValue(findTestObject('Page_Ajukan Cuti Baru - SIMK RS Fatima/select_Jenis _ Kategori Cuti _'), '7', 
    false)

WebUI.setText(findTestObject('Page_Ajukan Cuti Baru - SIMK RS Fatima/input_dd_mm_yy'), '14/01/27')

WebUI.setText(findTestObject('Page_Ajukan Cuti Baru - SIMK RS Fatima/input_dd_mm_yy_1'), '28/01/27')

WebUI.selectOptionByValue(findTestObject('Page_Ajukan Cuti Baru - SIMK RS Fatima/select_Kategori Alasan Cuti _'), 'Kondisi darurat atau Kebutuhan mendesak', 
    false)

WebUI.setText(findTestObject('Page_Ajukan Cuti Baru - SIMK RS Fatima/textarea_Tuliskan keterangan detail mengenai per'), 
    'URUSAN PENTING')

WebUI.click(findTestObject('Page_Ajukan Cuti Baru - SIMK RS Fatima/label_Surat Pernyataan Sementara'))

WebUI.setText(findTestObject('Page_Ajukan Cuti Baru - SIMK RS Fatima/input_Unggah Berkas (Format_ PDF, JPG, JPEG, PNG'), 
    'surat keterangan dokter.pdf')

WebUI.click(findTestObject('Page_Ajukan Cuti Baru - SIMK RS Fatima/span_Lanjutkan Pengajuan'))

WebUI.click(findTestObject('Page_Ajukan Cuti Baru - SIMK RS Fatima/span_Gunakan Tanda Tangan Tersimpan'))

WebUI.click(findTestObject('Page_Ajukan Cuti Baru - SIMK RS Fatima/span_Kirim Pengajuan'))

WebUI.click(findTestObject('Page_Ajukan Cuti Baru - SIMK RS Fatima/button_btnYaLanjutkan'))

WebUI.click(findTestObject('Page_Ajukan Cuti Baru - SIMK RS Fatima/button_Keluar Sistem'))

WebUI.setText(findTestObject('Page_SIM Kepegawaian - SIMK RS Fatima Parepare/input_Masukkan Username Anda'), '200104252023011011')

WebUI.setText(findTestObject('Page_SIM Kepegawaian - SIMK RS Fatima Parepare/input_Masukkan Password Anda'), '200104252023011011')

WebUI.click(findTestObject('Page_SIM Kepegawaian - SIMK RS Fatima Parepare/button_Masuk'))

WebUI.click(findTestObject('Page_Dashboard Kasub - SIMK RS Fatima/span_Perizinan Cuti'))

WebUI.click(findTestObject('Page_Perizinan Cuti - SIMK RS Fatima/a_Persetujuan Cuti'))

WebUI.closeBrowser()

