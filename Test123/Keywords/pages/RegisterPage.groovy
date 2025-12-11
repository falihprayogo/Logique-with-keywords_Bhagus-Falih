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

public class RegisterPage {

	Element element = new Element()

	// ===================== INPUT DATA PRIBADI =====================
	TestObject inputNama        = element.byXpath("inputNama", "//input[@placeholder='Nama Depan']")
	TestObject inputNamaBlkng   = element.byXpath("inputNamaBelakang", "//input[@placeholder='Nama Belakang']")
	TestObject inputTempatLahir = element.byXpath("inputTempatLahir", "//input[@placeholder='Tempat Lahir']")

	// DATE PICKER
	TestObject inputTanggal = element.byCss("inputTanggal", "div.dp__main.dp__theme_light input")
	
	// YEAR Overlay
	TestObject dpYear = element.byXpath("dpYear", "//div[@aria-label='Open months overlay']")
	// YEAR item
	TestObject dpSelectYear(String year) {
		return element.byXpath(
			"dpYear_" + year,
			"//div[@class='dp__overlay_cell dp__overlay_cell_pad'][normalize-space()='" + year + "']"
		)
	}
	
	// Month Overlay
	TestObject dpMonth = element.byXpath("dpMonth", "//div[@aria-label='Open months overlay']")
	// MONTH item
	TestObject dpSelectMonth(String month) {
		return element.byXpath(
			"dpMonth_" + month,
			"//div[@class='dp__overlay_cell dp__overlay_cell_pad'][normalize-space()='" + month + "']"
		)
	}
	
	
	// DAY item
	TestObject dpSelectDay(String day) {
		return element.byXpath(
			"dpDay_" + day,
			"//div[contains(@class,'dp__cell_inner') and contains(@class,'dp__pointer') and contains(@class,'dp__date_hover')][normalize-space()='" + Integer.parseInt(day) + "']"
		)
	}

	

	// UPLOAD FILE (HIDDEN)
	TestObject inputUploadKtp = element.byXpath(
		"inputUploadKtp",
		"//input[@type='file' and @name='uploadKtp']"
	)

	TestObject inputNoKtp = element.byXpath("inputNoKtp", "//input[@placeholder='Nomor Telepon']")
	TestObject checkBoxSU = element.byXpath("checkBoxSU", "//input[contains(@type,'checkbox')]")

	// NATIONALITY
	TestObject nationality(String label) {
		return element.byXpath("btnNationality_" + label, "//button[normalize-space()='" + label + "']")
	}

	// ===================== PROVINSI & KOTA =====================
	TestObject plhProvinsi = element.byXpath("plhProvinsi", "//input[contains(@aria-placeholder,'Pilih Provinsi')]")
	TestObject provinsiItem(String nama) {
		return element.byXpath("provinsi_" + nama, "//li[@role='option' and @aria-label='" + nama + "']")
	}

	TestObject plhKota = element.byXpath("plhKota", "//input[@aria-placeholder='Pilih Kota']")
	TestObject kotaItem(String nama) {
		return element.byXpath("kota_" + nama, "//li[@role='option' and @aria-label='" + nama + "']")
	}

	// ===================== ALAMAT =====================
	TestObject alamatDomisili = element.byXpath("alamatDomisili", "//textarea[contains(@placeholder,'Alamat')]")
	TestObject noTlp = element.byXpath("noTlp", "//input[contains(@placeholder,'Nomor Telepon')]")

	// ===================== PEKERJAAN =====================
	TestObject plhPekerjaan = element.byXpath("plhPekerjaan", "//input[@aria-placeholder='Pilih Pekerjaan']")
	TestObject pekerjaanItem(String nama) {
		return element.byXpath("pekerjaan_" + nama, "//li[@role='option' and @aria-label='" + nama + "']")
	}

	TestObject namaPrs   = element.byXpath("namaPrs", "//input[contains(@placeholder,'Nama Perusahaan')]")
	TestObject alamatPrs = element.byXpath("alamatPrs", "//textarea[contains(@placeholder,'Alamat Perusahaan')]")
	TestObject noTlpPrs  = element.byXpath("noTlpPrs", "//input[contains(@placeholder,'Nomor Telepon Perusahaan')]")

	// ===================== NPWP =====================
	TestObject plhNpwp(String label) {
		return element.byXpath("btnNPWP_" + label, "//button[normalize-space()='" + label + "']")
	}
	TestObject inputNomorNPWP = element.byXpath("inputNomorNPWP", "//input[contains(@placeholder,'Nomor NPWP')]")

	// ===================== KENDARAAN =====================
	TestObject jenisKndr = element.byXpath("jenisKndr", "//input[@aria-placeholder='Jenis Kendaraan']")
	TestObject itemJenisKendaraan(String jenis) {
		return element.byXpath("jenisKendaraan_" + jenis, "//li[@role='option' and @aria-label='" + jenis + "']")
	}

	TestObject plhKndrDicari = element.byXpath("plhKndrDicari", "//input[contains(@aria-placeholder,'Kendaraan')]")
	TestObject itemKendaraanDicari(String jenis) {
		return element.byXpath("kendaraanDicari_" + jenis, "//li[@role='option' and @aria-label='" + jenis + "']")
	}

	// ===================== TUJUAN PEMBELIAN =====================
	TestObject plhTjnPembelian = element.byXpath("plhTjnPembelian", "//input[contains(@aria-placeholder,'Tujuan')]")
	TestObject itemTjnPembelian(String tujuan) {
		return element.byXpath("tjnPembelian_" + tujuan, "//li[@role='option' and @aria-label='" + tujuan + "']")
	}

	// ===================== AKUN =====================
	TestObject inputEmail  = element.byXpath("inputEmail", "//input[contains(@placeholder,'Email')]")
	TestObject inputSandi1 = element.byXpath("inputSandi1", "//input[contains(@placeholder,'Masukkan Kata Sandi Baru')]")
	TestObject inputSandi2 = element.byXpath("inputSandi2", "//input[contains(@placeholder,'Masukkan Ulang Kata Sandi Baru')]")

	TestObject btnDaftar = element.byXpath("btnDaftar", "//button[normalize-space()='Selanjutnya']")
	TestObject notifSuccess = element.byText("Registrasi Berhasil")
}
