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
import auth.RegisterKeywords as Register

Register register = new Register()

register.open()

register.isiDataPribadi(
	"Fakhri",
	"Fadhlillah",
	"Bandung",
	"06/01/2000",
	"3201123456789000"
)
register.clickSU() //berlaku seumur hidup
register.uploadKtp("C:/Users/Fakhri Aria F/OneDrive/Pictures/gambar-rom-adalah.jpg")

register.pilihNationality("WNI")

register.pilihProvinsi("Jawa Barat")
register.pilihKota("Kota Bandung")

register.pilihPekerjaan("PNS")
register.pilihNPWP("Ada NPWP", "123456789012345")

register.pilihJenisKendaraan("Mobil")
register.pilihKendaraanDicari("Kendaraan Penumpang")
register.pilihTujuanPembelian("Pribadi")

String email = "fakhri+" + System.currentTimeMillis() + "@gmail.com"
register.isiAkun(email, "Password123!", "Password123!")

register.submit()
