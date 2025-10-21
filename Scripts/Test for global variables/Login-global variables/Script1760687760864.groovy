import static com.kms.katalon.core.checkpoint.CheckpointFactory.findCheckpoint
import static com.kms.katalon.core.testcase.TestCaseFactory.findTestCase
import static com.kms.katalon.core.testdata.TestDataFactory.findTestData
import static com.kms.katalon.core.testobject.ObjectRepository.findTestObject
import static com.kms.katalon.core.testobject.ObjectRepository.findWindowsObject
import com.kms.katalon.core.checkpoint.Checkpoint as Checkpoint
import com.kms.katalon.core.cucumber.keyword.CucumberBuiltinKeywords as CucumberKW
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

WebUI.navigateToUrl(GlobalVariable.URL)

WebUI.setText(findTestObject('Object Repository/Global variable test/Page_Swag Labs/input_Swag Labs_user-name'), GlobalVariable.USERNAME)

WebUI.setEncryptedText(findTestObject('Object Repository/Global variable test/Page_Swag Labs/input_Swag Labs_password'), 
    GlobalVariable.PASSWORD)

WebUI.click(findTestObject('Object Repository/Global variable test/Page_Swag Labs/input_Swag Labs_login-button'))

WebUI.maximizeWindow()

WebUI.click(findTestObject('Object Repository/Global variable test/Page_Swag Labs/button_About_react-burger-menu-btn'))

WebUI.click(findTestObject('Object Repository/Global variable test/Page_Swag Labs/a_Open Menu_about_sidebar_link'))

WebUI.verifyElementText(findTestObject('Object Repository/Global variable test/Page_Sauce Labs Cross Browser Testing, Sele_e8ee84/p__MuiTypography-root MuiTypography-body2 c_9ae63d'), 
    'Real talk: How agentic AI is changing software testing today')

WebUI.back()

WebUI.click(findTestObject('Object Repository/Global variable test/Page_Swag Labs/button_About_react-burger-menu-btn'))

WebUI.click(findTestObject('Object Repository/Global variable test/Page_Swag Labs/a_Open Menu_inventory_sidebar_link'))

WebUI.click(findTestObject('Object Repository/Global variable test/Page_Swag Labs/a_About_logout_sidebar_link'))

WebUI.closeBrowser()

