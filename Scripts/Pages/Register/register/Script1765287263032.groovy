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

WebUI.openBrowser('')

WebUI.navigateToUrl('https://auction.lelangmobilku.co.id/login')

WebUI.click(findTestObject('Object Repository/Page_Register - UC auction/Page_Register - UC auction/a_Daftar Sekarang'))

WebUI.setText(findTestObject('Object Repository/Page_Register - UC auction/Page_Register - UC auction/input_Nama Depan_block w-full focusoutline-_7480dd'), 
    'Falih')

WebUI.setText(findTestObject('Object Repository/Page_Register - UC auction/Page_Register - UC auction/input_Nama Belakang_block w-full focusoutli_dfbb86'), 
    'Bhagus')

WebUI.setText(findTestObject('Object Repository/Page_Register - UC auction/Page_Register - UC auction/input_Tempat Lahir_block w-full focusoutlin_b131b6'), 
    'jakarta')

WebUI.setText(findTestObject('Object Repository/Page_Register - UC auction/Page_Register - UC auction/input_Tanggal Lahir_dp__pointer dp__input_r_a39461'), 
    '')

WebUI.click(findTestObject('Object Repository/Page_Register - UC auction/Page_Register - UC auction/input_Tanggal Lahir_dp__pointer dp__input_r_a39461'))

WebUI.click(findTestObject('Object Repository/Page_Register - UC auction/Page_Register - UC auction/div_4'))

WebUI.click(findTestObject('Object Repository/Page_Register - UC auction/Page_Register - UC auction/span_Select'))

WebUI.setText(findTestObject('Object Repository/Page_Register - UC auction/Page_Register - UC auction/input_Nomor KTP_block w-full focusoutline-n_17b79c'), 
    '32100727272')

WebUI.click(findTestObject('Object Repository/Page_Register - UC auction/Page_Register - UC auction/div_Upload KTPUpload File'))

WebUI.click(findTestObject('Object Repository/Page_Register - UC auction/Page_Register - UC auction/button_Upload File'))

WebUI.click(findTestObject('Object Repository/Page_Register - UC auction/Page_Register - UC auction/input_Masa Berlaku KTP_mr-1.5 cursor-pointe_880a0e'))

WebUI.click(findTestObject('Object Repository/Page_Register - UC auction/Page_Register - UC auction/button_WNI'))

WebUI.click(findTestObject('Object Repository/Page_Register - UC auction/Page_Register - UC auction/input_Provinsi_w-full absolute inset-0 outl_8683b5'))

WebUI.click(findTestObject('Object Repository/Page_Register - UC auction/Page_Register - UC auction/li_DKI Jakarta'))

WebUI.click(findTestObject('Object Repository/Page_Register - UC auction/Page_Register - UC auction/input_Kota_w-full absolute inset-0 outline-_1fc911'))

WebUI.click(findTestObject('Object Repository/Page_Register - UC auction/Page_Register - UC auction/li_Kab. Adm. Kep. Seribu'))

WebUI.setText(findTestObject('Object Repository/Page_Register - UC auction/Page_Register - UC auction/textarea_Alamat Domisili_block w-full focus_86f0f5'), 
    'jalan testing')

WebUI.setText(findTestObject('Object Repository/Page_Register - UC auction/Page_Register - UC auction/input_Nomor Telepon_block w-full focusoutli_536b98'), 
    '0812212121')

WebUI.click(findTestObject('Object Repository/Page_Register - UC auction/Page_Register - UC auction/input_Nomor Telepon_block w-full focusoutli_536b98'))

WebUI.click(findTestObject('Object Repository/Page_Register - UC auction/Page_Register - UC auction/li_PNS'))

WebUI.setText(findTestObject('Object Repository/Page_Register - UC auction/Page_Register - UC auction/input_Nama Perusahaan_block w-full focusout_f294a9'), 
    'swasta')

WebUI.setText(findTestObject('Object Repository/Page_Register - UC auction/Page_Register - UC auction/textarea_Alamat Perusahaan_block w-full foc_983ace'), 
    'alamat perusahaan')

WebUI.setText(findTestObject('Object Repository/Page_Register - UC auction/Page_Register - UC auction/input_Nomor Telepon Perusahaan_block w-full_e1d467'), 
    'no perusahaan')

WebUI.click(findTestObject('Object Repository/Page_Register - UC auction/Page_Register - UC auction/button_Tidak Ada'))

WebUI.click(findTestObject('Object Repository/Page_Register - UC auction/Page_Register - UC auction/input_Jenis Kendaraan_w-full absolute inset_9fe1dc'))

WebUI.click(findTestObject('Object Repository/Page_Register - UC auction/Page_Register - UC auction/li_Mobil'))

WebUI.click(findTestObject('Object Repository/Page_Register - UC auction/Page_Register - UC auction/input_Kendaraan yang dicari_w-full absolute_4e4648'))

WebUI.click(findTestObject('Object Repository/Page_Register - UC auction/Page_Register - UC auction/li_Kendaraan Penumpang'))

WebUI.click(findTestObject('Object Repository/Page_Register - UC auction/Page_Register - UC auction/input_Tujuan Pembelian_w-full absolute inse_acfa95'))

WebUI.click(findTestObject('Object Repository/Page_Register - UC auction/Page_Register - UC auction/li_Pribadi'))

WebUI.setText(findTestObject('Object Repository/Page_Register - UC auction/Page_Register - UC auction/input_Email_email'), 
    'falih@gmail.com')

WebUI.setEncryptedText(findTestObject('Object Repository/Page_Register - UC auction/Page_Register - UC auction/input_Kata Sandi_new_password'), 
    '9a5joOYvyhB7OpJMSzSBJw==')

WebUI.setEncryptedText(findTestObject('Object Repository/Page_Register - UC auction/Page_Register - UC auction/input_Konfirmasi Kata Sandi_confirm_password'), 
    'o+tS4OuGt32s9ezZj287yw==')

WebUI.click(findTestObject('Object Repository/Page_Register - UC auction/Page_Register - UC auction/button_Selanjutnya'))

WebUI.closeBrowser()

