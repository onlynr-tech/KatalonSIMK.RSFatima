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

WebUI.setText(findTestObject('Page_SIM Kepegawaian/input_Username_login'), '00905')

WebUI.setEncryptedText(findTestObject('Page_SIM Kepegawaian/input_Password_password'), '+C5EL/yJ/JU=')

WebUI.click(findTestObject('Page_SIM Kepegawaian/button_Masuk'))

WebUI.delay(3)

WebUI.click(findTestObject('Page_Dashboard Kasub/a_1'))

WebUI.delay(3)

boolean ketemu = false

for (int hal = 1; hal <= 10; hal++) {
    if (WebUI.verifyTextPresent('Sabarina', false, FailureHandling.OPTIONAL)) {
        ketemu = true

        break
    }
    
    boolean adaNext = WebUI.verifyElementPresent(findTestObject('Page_Dashboard Kasub/a_Berikutnya_inline-flex items-center justi_1b5a97'), 
        2, FailureHandling.OPTIONAL)

    if (!(adaNext)) {
        break
    }
    
    WebUI.click(findTestObject('Page_Dashboard Kasub/a_Berikutnya_inline-flex items-center justi_1b5a97'))

    WebUI.delay(2)
}

WebUI.verifyEqual(ketemu, true)

WebUI.takeScreenshot()

WebUI.delay(3)

WebUI.closeBrowser()

