package pages

import static com.kms.katalon.core.checkpoint.CheckpointFactory.findCheckpoint
import static com.kms.katalon.core.testcase.TestCaseFactory.findTestCase
import static com.kms.katalon.core.testdata.TestDataFactory.findTestData
import static com.kms.katalon.core.testobject.ObjectRepository.findTestObject
import static com.kms.katalon.core.testobject.ObjectRepository.findWindowsObject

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
import helpers.ElementHelper as Element
import auth.AuthOpenUrl as Auth

public class LoginPage {
	
		Auth auth = new Auth()
		Element element = new Element()
	
		TestObject inputEmail      = element.byXpath("inputEmail", "//input[@placeholder='Email']")
		TestObject inputPassword   = element.byXpath("inputPassword", "//input[@placeholder='Password']")
		TestObject iframeCaptcha   = element.byXpath("iframeCaptcha", "//iframe[contains(@src,'recaptcha')]")
		TestObject checkBox        = element.byXpath("checkBox", "//input[@id='remember_me']")
		TestObject btnMasuk		   = element.byXpath("btnLogin", "//button[normalize-space()='Masuk']")
	
		TestObject dashboardHeader = element.byText("Profil Saya")
	
		def open(){
	
			auth.openLoginPage()
			WebUI.waitForPageLoad(10)
			WebUI.click(checkBox)
	
			// CAPTCHA Handling
			if (WebUI.verifyElementPresent(iframeCaptcha, 3, FailureHandling.OPTIONAL)) {
	
				WebUI.comment("CAPTCHA terdeteksi! Menunggu input manual...")
	
				WebUI.executeJavaScript(
					"alert('CAPTCHA terdeteksi! Silakan isi CAPTCHA lalu klik OK.');",
					null
				)
	
				// Tunggu 1 detik untuk memastikan alert muncul
				WebUI.delay(5)
	
				// Jangan error kalau alert belum muncul
				WebUI.acceptAlert(FailureHandling.OPTIONAL)
	
				// Beri waktu isi CAPTCHA manual
				WebUI.delay(10)
			}
		}
	}

