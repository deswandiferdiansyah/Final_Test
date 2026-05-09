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

import com.kms.katalon.core.testobject.ConditionType
import com.kms.katalon.core.testobject.TestObject
import com.kms.katalon.core.webui.keyword.WebUiBuiltInKeywords as WebUI

import internal.GlobalVariable

// TEST OBJECT
TestObject btnAppointment = new TestObject('btnAppointment')
	.addProperty('xpath', ConditionType.EQUALS, '//*[@id="btn-make-appointment"]')

TestObject txtUsername = new TestObject('txtUsername')
	.addProperty('xpath', ConditionType.EQUALS, '//*[@id="txt-username"]')

TestObject txtPassword = new TestObject('txtPassword')
	.addProperty('xpath', ConditionType.EQUALS, '//*[@id="txt-password"]')

TestObject btnLogin = new TestObject('btnLogin')
	.addProperty('xpath', ConditionType.EQUALS, '//*[@id="btn-login"]')

// LOGIN
WebUI.waitForElementClickable(btnAppointment, 10)
WebUI.click(btnAppointment)

WebUI.waitForElementVisible(txtUsername, 10)
WebUI.setText(txtUsername, GlobalVariable.username)

WebUI.waitForElementVisible(txtPassword, 10)
WebUI.setText(txtPassword, GlobalVariable.password)

WebUI.click(btnLogin)

WebUI.takeScreenshot()
WebUI.comment('Login Success')