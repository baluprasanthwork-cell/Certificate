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

WebUI.callTestCase(findTestCase('Orange application/Performance-Employee tracker'), [:], FailureHandling.STOP_ON_FAILURE)

WebUI.click(findTestObject('Object Repository/Orange website/Dashboard/Page_OrangeHRM/a_Performance_oxd-main-menu-item'))

WebUI.verifyElementText(findTestObject('Object Repository/Orange website/Dashboard/Page_OrangeHRM/p_Upgrade_oxd-text oxd-text--p orangehrm-at_6c7e40'), 
    'Punched Out')

WebUI.verifyElementText(findTestObject('Object Repository/Orange website/Dashboard/Page_OrangeHRM/p_Today_oxd-text oxd-text--p'), 
    'Employees on Leave Today')

WebUI.verifyElementText(findTestObject('Object Repository/Orange website/Dashboard/Page_OrangeHRM/p_Unassigned_oxd-text oxd-text--p'), 
    'Employee Distribution by Location')

WebUI.verifyElementText(findTestObject('Object Repository/Orange website/Dashboard/Page_OrangeHRM/p_Today_oxd-text oxd-text--p_1'), 
    'Employee Distribution by Sub Unit')

