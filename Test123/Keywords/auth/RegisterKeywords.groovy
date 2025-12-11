package auth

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
import org.openqa.selenium.Keys

import internal.GlobalVariable
import pages.RegisterPage
import auth.AuthOpenUrl as Auth

public class RegisterKeywords extends helpers.ElementHelper {

	Auth auth = new Auth()
	RegisterPage page = new RegisterPage()

	// OPEN PAGE
	def open(){
		auth.openRegisterPage()
		WebUI.waitForPageLoad(10)
	}

	// ===================== DATA PRIBADI =====================
	def isiDataPribadi(String nama, String namaBlkng, String tempat, String tglLahir, String ktp) {
		WebUI.setText(page.inputNama, nama)
		WebUI.setText(page.inputNamaBlkng, namaBlkng)
		WebUI.setText(page.inputTempatLahir, tempat)
		pilihTanggalLahir(tglLahir)
		WebUI.setText(page.inputNoKtp, ktp)
	}

//	def isiTanggalLahir(String tanggal){
//		WebUI.click(page.inputTanggal)
//		WebUI.setText(page.inputTanggal, tanggal)
//		WebUI.sendKeys(page.inputTanggal, Keys.chord(Keys.ENTER))
//	}
	
	
	
	def pilihTanggalLahir(String tanggal) {
		String[] t = tanggal.split("/")  // dd/MM/yyyy
		String day = t[0]
		String monthNum = t[1]
		String year = t[2]
	
		// Convert month (01 → Jan)
		String month = convertMonth(monthNum)
	
		WebUI.click(page.inputTanggal)
		WebUI.delay(1)
	
		WebUI.click(page.dpYear)
		WebUI.click(page.dpSelectYear(year))
	
		WebUI.click(page.dpMonth)
		WebUI.click(page.dpSelectMonth(month))
	
		WebUI.click(page.dpSelectDay(day))
	}
	
	

	def uploadKtp(String filePath){
		WebUI.uploadFile(page.inputUploadKtp, filePath)
	}
	
	def pilihNationality(String label) {
		WebUI.click(page.nationality(label))
	}

	def clickSU(){
		WebUI.click(page.checkBoxSU)
	}
	
	// ===================== ALAMAT =====================
	def pilihProvinsi(String provinsi){
		WebUI.click(page.plhProvinsi)
		WebUI.setText(page.plhProvinsi, provinsi)
		WebUI.click(page.provinsiItem(provinsi))
	}

	def pilihKota(String kota){
		WebUI.click(page.plhKota)
		WebUI.setText(page.plhKota, kota)
		WebUI.click(page.kotaItem(kota))
	}

	// ===================== PEKERJAAN =====================
	def pilihPekerjaan(String pekerjaan){
		WebUI.click(page.plhPekerjaan)
		WebUI.setText(page.plhPekerjaan, pekerjaan)
		WebUI.click(page.pekerjaanItem(pekerjaan))
	}

	// ===================== NPWP =====================
	def pilihNPWP(String jenis, String nomor = ""){
		WebUI.click(page.plhNpwp(jenis))

		if(jenis == "Tidak Ada"){
			WebUI.verifyElementHasAttribute(page.inputNomorNPWP, "disabled", 5)
		} else {
			WebUI.verifyElementNotHasAttribute(page.inputNomorNPWP, "disabled", 5)
			if(nomor != "") WebUI.setText(page.inputNomorNPWP, nomor)
		}
	}

	// ===================== KENDARAAN =====================
	def pilihJenisKendaraan(String jenis){
		WebUI.click(page.jenisKndr)
		WebUI.setText(page.jenisKndr, jenis)
		WebUI.click(page.itemJenisKendaraan(jenis))
	}

	def pilihKendaraanDicari(String jenis){
		WebUI.click(page.plhKndrDicari)
		WebUI.setText(page.plhKndrDicari, jenis)
		WebUI.click(page.itemKendaraanDicari(jenis))
	}

	def pilihTujuanPembelian(String tujuan){
		WebUI.click(page.plhTjnPembelian)
		WebUI.setText(page.plhTjnPembelian, tujuan)
		WebUI.click(page.itemTjnPembelian(tujuan))
	}

	// ===================== AKUN =====================
	def isiAkun(String email, String pass1, String pass2){
		WebUI.setText(page.inputEmail, email)
		WebUI.setText(page.inputSandi1, pass1)
		WebUI.setText(page.inputSandi2, pass2)
	}

	// ===================== SUBMIT =====================
	def submit(){
		WebUI.click(page.btnDaftar)
	}
}
