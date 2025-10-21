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

WebUI.callTestCase(findTestCase('Orange application/Time-test case'), [:], FailureHandling.STOP_ON_FAILURE)

WebUI.click(findTestObject('Object Repository/Orange website/Recruitment-page/Page_OrangeHRM/a_Time_oxd-main-menu-item'))

WebUI.navigateToUrl('https://opensource-demo.orangehrmlive.com/web/index.php/recruitment/viewCandidates')

WebUI.verifyElementText(findTestObject('Object Repository/Orange website/Recruitment-page/Page_OrangeHRM/h5_Upgrade_oxd-text oxd-text--h5 oxd-table-_ef04d2'), 
    'Candidates')

WebUI.click(findTestObject('Object Repository/Orange website/Recruitment-page/Page_OrangeHRM/li_Upgrade_oxd-topbar-body-nav-tab'))

WebUI.verifyElementText(findTestObject('Object Repository/Orange website/Recruitment-page/Page_OrangeHRM/h5_Upgrade_oxd-text oxd-text--h5 oxd-table-_ef04d2_1'), 
    'Vacancies')

