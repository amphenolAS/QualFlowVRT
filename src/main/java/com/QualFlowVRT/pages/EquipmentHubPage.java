/**
* @author Deepika Arjala
*
*/

package com.QualFlowVRT.pages;

import java.io.IOException;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;

import com.QualFlowVRT.base.BaseClass;
import com.adavs.pages.Equipment_IRTDHubPage;
import com.adavs.pages.NewEquipmentCreation_Page;


public class EquipmentHubPage extends BaseClass {
	// IRTDHubPage IRTDHubPage;
	// EquipmentHubPage Element definition
	WebElement AddButton = null;
	WebElement VRTVRMLogger = null;
	WebElement EquipmentHeaderTextBlock = null;
	WebElement Back_btn = null;
	WebElement IntiQual_btn = null;
	WebElement IntiVerificationbtn = null;
	WebElement IntiCalbtn = null;

	private void initElements() {
		AddButton = driver.findElementByAccessibilityId("AddEquipmentsButton");
		VRTVRMLogger = driver.findElementByAccessibilityId("TitleTextBlock1");
		EquipmentHeaderTextBlock = driver.findElementByAccessibilityId("EquipmentHeaderTextBlock");
		Back_btn = driver.findElementByAccessibilityId("ArrowGlyph");
		IntiVerificationbtn = driver.findElementByAccessibilityId("SaveButton1");
	}

	EquipmentHubPage() throws IOException {
		super();
		initElements();

	}

	// Release memory
	public void resetWebElements() {
		AddButton = null;
		VRTVRMLogger = null;
		EquipmentHeaderTextBlock = null;
		Back_btn = null;
		IntiQual_btn = null;
		IntiCalbtn = null;
		IntiVerificationbtn = null;
	}

	// click intiqual
	public void IntiQual_Btn() throws InterruptedException {
		clickOn(IntiQual_btn);
		UserLoginPopup("1", "111111");
		Thread.sleep(1000);
	}

	public void IntiCalibrationBtn() throws InterruptedException {
		clickOn(IntiCalbtn);
		UserLoginPopup("1", "111111");
		Thread.sleep(1000);
	}

	// click intiqual
	public void clickIniatVerificationBtn() throws InterruptedException {
		clickOn(IntiVerificationbtn);
		UserLoginPopup("1", "111111");
		Thread.sleep(1000);
	}

	// click on loggerokbutton
	//
	public SetupVerificationPage loggerokbutton() throws IOException {
		WebElement okbtn = driver.findElementByAccessibilityId("OKButton1");
		clickOn(okbtn);
		return new SetupVerificationPage();
	}
	// Click any radio button by its visible name (e.g. "Temperature", "Humidity", "Thermocouple", "Valprobe RM")
	public void clickRadioButtonByName(String radioBtnName) throws IOException {
		if (radioBtnName == null || radioBtnName.trim().isEmpty()) {
			throw new IllegalArgumentException("radioName must not be null or empty");
		}
		WebElement radioBtn = driver.findElementByName(radioBtnName);
		clickOn(radioBtn);
		
	}
	
	public void clickHumidityRadioButton() throws IOException {
		WebElement humidityRadioBtn = driver.findElementByName("Humidity");
		clickOn(humidityRadioBtn);
	}

	// Click AddButton
	public NewEquipmentCreationPage ClickAddButton() throws InterruptedException, IOException {
		clickOn(AddButton);
		// Thread.sleep(1000);
		return new NewEquipmentCreationPage();
	}

	// AddButton Verification
	public boolean IsaddButtonVisibile() throws InterruptedException, IOException {

		return IsElementVisibleStatus(AddButton);
	}

	// IRTD
	// Click on IRTD List box of Equipment page
	public EquipmentIRTDHubPage click_IRTDTile() throws IOException {
		WebElement irtdbox = driver.findElementByName("IRTD");
		clickOn(irtdbox);
		return new EquipmentIRTDHubPage();
	}

	// Is IRTD Tile visible

	public boolean Is_IRTDTileVisible() throws IOException {
		WebElement irtdbox = driver.findElementByName("IRTD");
		return IsElementVisibleStatus(irtdbox);
	}

	// Is VRT Tile visible

	public boolean Is_VRTLoggerVisible() throws IOException {

		return IsElementVisibleStatus(VRTVRMLogger);
	}

	// Click on VRT List box of Equipment page
	public EquipmentVRTLoggerHubPage Click_VRTLogger_listbox() throws IOException {
		clickOn(VRTVRMLogger);
		return new EquipmentVRTLoggerHubPage();
	}

	// Click AddButton to get Alert message when supervisor does not have default
	// privilege
	public void Alert_ClickAddBtn() throws InterruptedException {
		clickOn(AddButton);
		Thread.sleep(1000);
	}

	// Fetch the Save Alert message
	public String AlertMsg() {
		WebElement Msg = driver.findElementByAccessibilityId("displayMessageTextBlock");
		return FetchText(Msg);
	}

	// Click on back button
	public MainHubPage ClickBackBtn() throws IOException {
		clickOn(Back_btn);
		return new MainHubPage();
	}

	// click Initiate Verification Tab
	public void ClickInitiateVerification() throws IOException {
		WebElement InitiateVerificationTab = driver.findElementByAccessibilityId("SaveButton1");
		clickOn(InitiateVerificationTab);
	}

	// Is EquipmentHeaderTextBlock visible
	public boolean IsEquipmentHeader_Visible() {
		return IsElementVisibleStatus(EquipmentHeaderTextBlock);
	}

	// is InitiateVerification button visible

	// Fetch EquipmentDueCalibration_Count and IRTD Equipment type text

	public String FetchTxt_DueCalibrationCount_IRTDtype(int j) throws InterruptedException, IOException {
		List<WebElement> Listcounts = driver.findElementByName("IRTD").findElements(By.className("TextBlock"));
		return Listcounts.get(j).getText();

	}

	// Fetch EquipmentDueCalibration_Count and IRTD Equipment type text

	public String FetchTxt_DueCalibrationCount_VRTLoggertype(int j) throws InterruptedException, IOException {
		List<WebElement> Listcounts = driver.findElementByName("VRT/VRM Loggers").findElements(By.className("TextBlock"));
		// System.out.println(Listcounts.size());
		return Listcounts.get(j).getText();

	}
	
	public int FetchTxt_DueCalibrationCountVRTVRMLoggertype() throws InterruptedException, IOException {
		List<WebElement> Listcounts = driver.findElementByName("VRT/VRM Loggers").findElements(By.className("TextBlock"));
		// System.out.println(Listcounts.size());
		return Listcounts.size();

	}
}