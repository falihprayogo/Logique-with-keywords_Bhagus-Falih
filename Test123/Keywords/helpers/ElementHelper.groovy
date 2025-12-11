package helpers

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
import com.kms.katalon.core.testobject.ConditionType

import internal.GlobalVariable

public class ElementHelper {

	// ========================= XPATH =========================
	TestObject byXpath(String name, String xpath){
		TestObject to = new TestObject(name)
		to.addProperty("xpath", ConditionType.EQUALS, xpath)
		return to
	}

	// Contain XPath (partial match)
	TestObject byXpathContains(String name, String xpathContains){
		TestObject to = new TestObject(name)
		to.addProperty("xpath", ConditionType.CONTAINS, xpathContains)
		return to
	}

	// ========================= TEXT =========================
	TestObject byText(String text){
		TestObject to = new TestObject(text)
		to.addProperty("xpath", ConditionType.EQUALS, "//*[contains(text(),'" + text + "')]")
		return to
	}

	// ========================= CSS SELECTOR =========================
	TestObject byCss(String name, String css){
		TestObject to = new TestObject(name)
		to.addProperty("css", ConditionType.EQUALS, css)
		return to
	}

	// ========================= ID =========================
	TestObject byId(String name, String id){
		TestObject to = new TestObject(name)
		to.addProperty("id", ConditionType.EQUALS, id)
		return to
	}

	// ========================= NAME =========================
	TestObject byName(String name, String value){
		TestObject to = new TestObject(name)
		to.addProperty("name", ConditionType.EQUALS, value)
		return to
	}

	// ========================= PLACEHOLDER =========================
	TestObject byPlaceholder(String name, String placeholder){
		TestObject to = new TestObject(name)
		to.addProperty("xpath", ConditionType.EQUALS, "//input[contains(@placeholder,'" + placeholder + "')]")
		return to
	}

	// ========================= ARIA LABEL =========================
	TestObject byAriaLabel(String name, String label){
		TestObject to = new TestObject(name)
		to.addProperty("xpath", ConditionType.EQUALS, "//*[@aria-label='" + label + "']")
		return to
	}

	// ========================= DYNAMIC XPATH WITH REPLACE =========================
	TestObject byDynamicXpath(String name, String xpathTemplate, String replaceValue){
		String finalXpath = xpathTemplate.replace("{value}", replaceValue)
		TestObject to = new TestObject(name)
		to.addProperty("xpath", ConditionType.EQUALS, finalXpath)
		return to
	}
	
	// ================= DATE PICKER HELPER =================
	String convertMonth(String month){
		switch(month){
			case "1": return "Jan"
			case "2": return "Feb"
			case "3": return "Mar"
			case "4": return "Apr"
			case "5": return "May"
			case "6": return "Jun"
			case "7": return "Jul"
			case "8": return "Aug"
			case "9": return "Sep"
			case "10": return "Oct"
			case "11": return "Nov"
			case "12": return "Dec"
		}
	}
}

