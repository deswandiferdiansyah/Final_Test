import static com.kms.katalon.core.testobject.ObjectRepository.findTestObject

import com.kms.katalon.core.model.FailureHandling
import com.kms.katalon.core.testobject.ConditionType
import com.kms.katalon.core.testobject.TestObject
import com.kms.katalon.core.webui.keyword.WebUiBuiltInKeywords as WebUI

import internal.GlobalVariable

// =========================
// OPEN BROWSER
// =========================

WebUI.openBrowser('')
WebUI.maximizeWindow()
WebUI.navigateToUrl(GlobalVariable.baseURL)

// =========================
// TEST OBJECT
// =========================

TestObject btnAppointment = new TestObject('btnAppointment')
	.addProperty('xpath', ConditionType.EQUALS, '//*[@id="btn-make-appointment"]')

TestObject txtUsername = new TestObject('txtUsername')
	.addProperty('xpath', ConditionType.EQUALS, '//*[@id="txt-username"]')

TestObject txtPassword = new TestObject('txtPassword')
	.addProperty('xpath', ConditionType.EQUALS, '//*[@id="txt-password"]')

TestObject btnLogin = new TestObject('btnLogin')
	.addProperty('xpath', ConditionType.EQUALS, '//*[@id="btn-login"]')

// =========================
// LOGIN
// =========================

WebUI.waitForElementClickable(btnAppointment, 10)
WebUI.click(btnAppointment)

WebUI.waitForElementVisible(txtUsername, 10)
WebUI.comment('Input Username')
WebUI.setText(txtUsername, GlobalVariable.username)

WebUI.waitForElementVisible(txtPassword, 10)
WebUI.comment('Input Password')
WebUI.setText(txtPassword, GlobalVariable.password )

WebUI.comment('Click Login')
WebUI.click(btnLogin)

WebUI.takeScreenshot()

// =========================
// APPOINTMENT
// =========================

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

// Select Facility
WebUI.selectOptionByLabel(
	selectFacility,
	'Hongkong CURA Healthcare Center',
	false
)

// Checkbox
WebUI.click(chkHospitalReadmission)

// Radio Button
WebUI.click(radioMedicaid)

// Input Visit Date
WebUI.setText(txtVisitDate, GlobalVariable.visitDate)

// Comment
WebUI.setText(txtComment, GlobalVariable.comment)

// Book Appointment
WebUI.click(btnBookAppointment)

WebUI.takeScreenshot()

// =========================
// VERIFICATION
// =========================

TestObject txtAppointmentConfirmation = new TestObject('txtAppointmentConfirmation')
	.addProperty('xpath', ConditionType.EQUALS, '//*[@id="summary"]/div/div/div[1]/h2')

WebUI.verifyElementText(
	txtAppointmentConfirmation,
	'Appointment Confirmation'
)

WebUI.takeScreenshot()

// =========================
// LOGOUT
// =========================

TestObject menuToggle = new TestObject('menuToggle')
	.addProperty('xpath', ConditionType.EQUALS, '//*[@id="menu-toggle"]')

TestObject btnLogout = new TestObject('btnLogout')
	.addProperty('xpath', ConditionType.EQUALS, '//*[@id="sidebar-wrapper"]/ul/li[5]/a')

WebUI.click(menuToggle)
WebUI.click(btnLogout)
WebUI.takeScreenshot()

// =========================
// CLOSE BROWSER
// =========================

WebUI.closeBrowser()
WebUI.comment('TEST COMPLETED')