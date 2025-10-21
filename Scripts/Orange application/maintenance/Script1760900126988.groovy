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

WebUI.callTestCase(findTestCase('Orange application/Directory'), [:], FailureHandling.STOP_ON_FAILURE)

WebUI.click(findTestObject('Object Repository/Orange website/maintenance/Page_OrangeHRM/a_Directory_oxd-main-menu-item'))

WebUI.verifyElementText(findTestObject('Object Repository/Orange website/maintenance/Page_OrangeHRM/toast-message_Administrator Access_oxd-text_574000'), 
    'You have requested to access a critical Administrator function in OrangeHRM and are required to validate your credentials below')

WebUI.verifyElementText(findTestObject('Object Repository/Orange website/maintenance/Page_OrangeHRM/button_Password_oxd-button oxd-button--larg_f7a4b2'), 
    'Cancel')

WebUI.click(findTestObject('Object Repository/Orange website/maintenance/Page_OrangeHRM/button_Password_oxd-button oxd-button--larg_f7a4b2'))

