package basedObject

import static com.kms.katalon.core.checkpoint.CheckpointFactory.findCheckpoint
import static com.kms.katalon.core.testcase.TestCaseFactory.findTestCase
import static com.kms.katalon.core.testdata.TestDataFactory.findTestData
import static com.kms.katalon.core.testobject.ObjectRepository.findTestObject
import static com.kms.katalon.core.testobject.ObjectRepository.findWindowsObject

import java.awt.dnd.DragGestureEvent

import org.apache.ivy.core.module.descriptor.ExtendsDescriptor
import org.testng.reporters.EmailableReporter

import com.kms.katalon.core.annotation.Keyword
import com.kms.katalon.core.checkpoint.Checkpoint
import com.kms.katalon.core.cucumber.keyword.CucumberBuiltinKeywords as CucumberKW
import com.kms.katalon.core.mobile.keyword.MobileBuiltInKeywords as Mobile
import com.kms.katalon.core.model.FailureHandling
import com.kms.katalon.core.testcase.TestCase
import com.kms.katalon.core.testdata.TestData
import com.kms.katalon.core.testobject.TestObject
import com.kms.katalon.core.webservice.keyword.WSBuiltInKeywords as WS
import com.kms.katalon.core.webui.keyword.WebUiBuiltInKeywords as WebUI
import com.kms.katalon.core.windows.keyword.WindowsBuiltinKeywords as Windows
import internal.GlobalVariable
import basedObject.basePageObject



public class loginPage extends basePageObject {

	TestObject inpEmail = createTestObjectByXpath ("inpEmail", "//input[@name='email']")
	TestObject inpPassword = createTestObjectByXpath ("inpPassword", "//input[@name='password']")
	TestObject checkBox = createTestObjectByXpath ("checkBox", "//input[@id='remember_me']")
	TestObject btnLogin = createTestObjectByXpath ("btnLogin", "//button[normalize-space()='Masuk']")



	def login (String Email, String Password ) {
		WebUI.click(inpEmail)
		WebUI.setText(inpEmail, Email)
		WebUI.click(inpPassword)
		WebUI.setText(inpPassword, Password)
		WebUI.click(checkBox)
		WebUI.click(btnLogin)
	}
}
