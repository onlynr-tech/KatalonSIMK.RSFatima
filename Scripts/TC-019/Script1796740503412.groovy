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

WebUI.setText(findTestObject('Page_SIM Kepegawaian - SIMK RS Fatima Parepare/input_Masukkan Username Anda'), '00735')

WebUI.setEncryptedText(findTestObject('Page_SIM Kepegawaian - SIMK RS Fatima Parepare/input_Masukkan Password Anda'), '/bmGRXnOmDU=')

WebUI.click(findTestObject('Page_SIM Kepegawaian - SIMK RS Fatima Parepare/button_Masuk'))

WebUI.delay(3)

WebUI.click(findTestObject('Page_Dashboard Pegawai - SIMK RS Fatima/a_Pelatihan'))

WebUI.delay(2)

WebUI.click(findTestObject('Page_SIMK RS Fatima Parepare/span_Catat Pelatihan Baru'))

WebUI.click(findTestObject('Page_SIMK RS Fatima Parepare/label_Catat Mandiri _ Ketik Bebas'))

WebUI.setText(findTestObject('Page_SIMK RS Fatima Parepare/input_Contoh_ Workshop Penanganan Kasus Kegawatd'), 'Pelatihan keselamatan pasien')

WebUI.delay(3)

WebUI.setText(findTestObject('Page_SIMK RS Fatima Parepare/input_Tanggal Mulai Pelaksanaan _'), '10-02-2026')

WebUI.setText(findTestObject('Page_SIMK RS Fatima Parepare/input_Jumlah Jam Pelatihan (Jam Pelajaran) _'), '8')

WebUI.setText(findTestObject('Page_SIMK RS Fatima Parepare/input_Tanggal Selesai Pelaksanaan _'), '15-03-2026')

WebUI.setText(findTestObject('Page_SIMK RS Fatima Parepare/input_Contoh_ Kemenkes RI _ IDI _ PPNI _ Diklat'), 'Komite mutu RS fatima')

WebUI.click(findTestObject('Page_SIMK RS Fatima Parepare/span_Simpan Riwayat Pelatihan'))

WebUI.click(findTestObject('Page_SIMK RS Fatima Parepare/span_Catat Pelatihan Baru'))

WebUI.click(findTestObject('Page_SIMK RS Fatima Parepare/input_sumber_mandiri'))

WebUI.setText(findTestObject('Page_SIMK RS Fatima Parepare/input_Contoh_ Workshop Penanganan Kasus Kegawatd'), 'Pelatihan PPI')

WebUI.setText(findTestObject('Page_SIMK RS Fatima Parepare/input_Jumlah Jam Pelatihan (Jam Pelajaran) _'), '6')

WebUI.setText(findTestObject('Page_SIMK RS Fatima Parepare/input_Tanggal Mulai Pelaksanaan _'), '15/06/2026')

WebUI.setText(findTestObject('Page_SIMK RS Fatima Parepare/input_Contoh_ Kemenkes RI _ IDI _ PPNI _ Diklat'), 'Komite mutu RS fatima')

WebUI.delay(3)

WebUI.click(findTestObject('Page_SIMK RS Fatima Parepare/span_Simpan Riwayat Pelatihan'))

WebUI.closeBrowser()

WebUI.delay(5)

