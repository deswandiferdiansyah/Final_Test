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
TestObject selectFacility = new TestObject('selectFacility')
	.addProperty('xpath', ConditionType.EQUALS, '//*[@id="combo_facility"]')

TestObject chkHospitalReadmission = new TestObject('chkHospitalReadmission')
	.addProperty('xpath', ConditionType.EQUALS, '//*[@id="chk_hospotal_readmission"]')

TestObject radioMedicaid = new TestObject('radioMedicaid')
	.addProperty('xpath', ConditionType.EQUALS, '//*[@id="radio_program_medicaid"]')

TestObject txtVisitDate = new TestObject('txtVisitDate')
	.addProperty('xpath', ConditionType.EQUALS, '//*[@id="txt_visit_date"]')

TestObject txtComment = new TestObject('txtComment')
	.addProperty('xpath', ConditionType.EQUALS, '//*[@id="txt_comment"]')

TestObject btnBookAppointment = new TestObject('btnBookAppointment')
	.addProperty('xpath', ConditionType.EQUALS, '//*[@id="btn-book-appointment"]')

// APPOINTMENT
WebUI.selectOptionByLabel(
	selectFacility,
	'Hongkong CURA Healthcare Center',
	false
)

WebUI.click(chkHospitalReadmission)

WebUI.click(radioMedicaid)

WebUI.setText(txtVisitDate, GlobalVariable.visitDate)

WebUI.setText(txtComment, GlobalVariable.comment)

WebUI.click(btnBookAppointment)

WebUI.takeScreenshot()

WebUI.comment('Appointment Created')