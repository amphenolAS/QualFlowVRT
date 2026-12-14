package com.QualFlowVRT.pages;

import java.awt.AWTException;
import java.awt.Robot;
import java.awt.event.KeyEvent;
import java.io.IOException;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.List;
import java.util.concurrent.TimeUnit;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;

import com.QualFlowVRT.base.BaseClass;
import com.QualFlowVRT.utility.TestUtilities;


public class SetupVerificationPage extends BaseClass{
	

	//Select AVS Page Elements
	WebElement start = null;
	WebElement cancel = null;
	WebElement saveStudy = null;
	WebElement NextButton = null;
	WebElement createSetup = null;
	WebElement saveBtn = null;
	WebElement addSetpoint = null;

	TestUtilities tu = new TestUtilities();
	public void initialization()
	{
		start = driver.findElementByAccessibilityId("btnStartCalib");
		cancel = driver.findElementByAccessibilityId("btnStopCalib");
		saveStudy = driver.findElementByAccessibilityId("btnSaveStudy");
		NextButton = driver.findElementByAccessibilityId("NextButton");
		createSetup = driver.findElementByAccessibilityId("AddSetPoint");
		saveBtn = driver.findElementByAccessibilityId("SaveButton");
		addSetpoint = driver.findElementByAccessibilityId("AddSetPoint");
	}
	

	public SetupVerificationPage() throws IOException {
		super();
		initialization();
	}
	
	//Release Memory
		public void resetWebElements()
		{
			 NextButton = null;
			start = null;
			cancel = null;
			saveStudy = null;
			createSetup = null;
			saveBtn=null;
		}
		
		public void click_StartBtn() throws InterruptedException
		{
			clickOn(start);
			Thread.sleep(1000);
			WebElement yes = driver.findElementByName("Yes");
			clickOn(yes);
			Thread.sleep(1000);
			UserLoginPopup(getUID("adminFull"), getPW("adminFull"));
			//tu.click_YesBtn_popup();
		}
		
		public void click_CancelBtn()
		{
			clickOn(cancel);
		}
		public void click_SaveStudyBtn() throws InterruptedException
		{
			Thread.sleep(4000);
			clickOn(saveStudy);
			UserLoginPopup(getUID("adminFull"), getPW("adminFull"));
			
			Thread.sleep(1000);
			WebElement okBtn = driver.findElementByAccessibilityId("SaveStudyOKButton");
			clickOn(okBtn);
		}
		
		public MainHubPage clickBackButton() throws IOException
		{
			WebElement back = driver.findElementByAccessibilityId("ArrowGlyph");
			clickOn(back);
			WebElement noBtn = driver.findElementByAccessibilityId("Button1");
			clickOn(noBtn);
			return new MainHubPage();
		}
		public boolean isSaveButtonEnableStatus() {
			return IsElementEnabledStatus(saveStudy);
		}
		
		public boolean waitForimgCheckSetpoint() throws InterruptedException
		{
			boolean status = false;
			try
			{
				int explicitWaitTimeout = 20000; 
		        driver.manage().timeouts().implicitlyWait(explicitWaitTimeout, TimeUnit.SECONDS);
				WebElement imgCheckSetpoint = driver.findElementByAccessibilityId("imgCheckSetpointDone");
				status = IsElementVisibleStatus(imgCheckSetpoint);
			}
			catch (Exception e) {
				e.getMessage();
			}
			
			return status;
			    	
//			    	try
//			    	{
//			    		WebElement imgCheckSetpoint = driver.findElementByAccessibilityId("imgCheckSetpointDone");
//			    		waitForElementVisible(imgCheckSetpoint);
//			    	}
//			    	catch (Exception e) {
//						e.printStackTrace();
//					}
		}
		//Create a method to click add setpoint button
		public void clickAddSetpointBtn() throws IOException, InterruptedException {
			clickOn(addSetpoint);
		}
		//Create a method to enter value in setpoint text box
		public void enterSetpointValue(String value) throws IOException, InterruptedException {
			WebElement setpointTextBox = driver.findElementByAccessibilityId("SetPointTextBox");
			clickOn(setpointTextBox);
			ClearText(setpointTextBox);
			enterText(setpointTextBox, value);
		}
		
		public EquipmentHubPage ClickBackBtn() throws IOException, InterruptedException {
			WebElement bckbtn = driver.findElementByAccessibilityId("BackButton");
			clickOn(bckbtn);
			Thread.sleep(500);
			return new EquipmentHubPage();
		}

		public SelectBaseStationPage ClicknextBtn() throws IOException, InterruptedException {
			clickOn(NextButton);
			return new SelectBaseStationPage();
		}

		public void CreateSetpoint() throws IOException, InterruptedException {
			clickOn(createSetup);
		}

		public void CreateSetup() throws IOException, InterruptedException {
			WebElement CreateSetupButton = driver.findElementByAccessibilityId("CreateSetupButton");
			clickOn(CreateSetupButton);
		}

		public void ChangesetpointSetup(String value) throws IOException, InterruptedException {
			WebElement SetupButton = driver.findElementByAccessibilityId("SetPointTextBox");
			clickOn(SetupButton);
			ClearText(SetupButton);
			enterText(SetupButton, value);
			clickOn(saveBtn);

		}

		public void ChangesetpointSetup_withoutsave(String value) throws IOException, InterruptedException {
			WebElement SetupButton = driver.findElementByAccessibilityId("SetPointTextBox");
			clickOn(SetupButton);
			ClearText(SetupButton);
			enterText(SetupButton, value);

		}

		public void click_Irtd() throws IOException, InterruptedException {
			WebElement IRTDTextBox = driver.findElementByAccessibilityId("IRTDTextBox");
			clickOn(IRTDTextBox);
		}

		// IRTDTextBox

		public void Enter_IrtdValue(String value) throws IOException, InterruptedException {
			WebElement IRTDTextBox = driver.findElementByAccessibilityId("IRTDTextBox");
			clickOn(IRTDTextBox);
			ClearText(IRTDTextBox);
			enterText(IRTDTextBox, value);
			clickOn(saveBtn);

		}

		public void Enter_IrtdValue_withousave(String value) throws IOException, InterruptedException {
			WebElement IRTDTextBox = driver.findElementByAccessibilityId("IRTDTextBox");
			clickOn(IRTDTextBox);
			ClearText(IRTDTextBox);
			enterText(IRTDTextBox, value);
			// clickOn(saveBtn);

		}

		public boolean Irtd_Editable() throws IOException, InterruptedException {
			WebElement IRTDTextBox = driver.findElementByAccessibilityId("IRTDTextBox");
			return IsElementEnabledStatus(IRTDTextBox);

		}

		public boolean delbtn_visible() {
			// WebElement IRTDTextBoxdel =
			// driver.findElementByAccessibilityId("DeleteButton");
			boolean flag = false;
			try {
				WebElement IRTDTextBoxdel = driver.findElementByAccessibilityId("DeleteButton");
				if (IsElementVisibleStatus(IRTDTextBoxdel)) {
					return true;
				}
			} catch (Exception e) {
				e.printStackTrace();
			}
			return flag;
		}

		public void ClicksaveBtn() throws IOException, InterruptedException {
			clickOn(saveBtn);

			Thread.sleep(500);
		}
		public void ClickOkBtn() throws IOException, InterruptedException {
			WebElement okbutton = driver.findElementByName("OK");
			okbutton.click();
		}
		public void ClicksaveBtn1() throws IOException, InterruptedException {
			clickOn(saveBtn);
			Thread.sleep(500);
		}

		public void ClickClosemark() throws IOException, InterruptedException {
			WebElement closeMark = driver.findElementByAccessibilityId("btnDelete");
			closeMark.click();
			
		}
		public void EntersetupName(String setupName) throws IOException, InterruptedException {
			// Create a timestamp string
			DateTimeFormatter formatter =  DateTimeFormatter.ofPattern("yyyyMMdd_HHmmss");
			String name = "Setup_" +LocalDateTime.now().format(formatter); 
			// Locate the SetupNameTextBox by AccessibilityId
			WebElement setupNameTextBox = driver.findElementByAccessibilityId("SetupNameTextBox");
			 ClearText(setupNameTextBox); 
			 enterText(setupNameTextBox, name); // Locate and
			// click OK button 
			 WebElement okBtn = driver.findElementByName("OK");
		 clickOn(okBtn);
		}
		

		public void Click_SetupName(String SetupName) throws IOException {
			WebElement FilesList = driver.findElementByClassName("ListView");
			clickOn(FilesList);
			List<WebElement> SetupList = driver.findElementByClassName("ListView")
					.findElements(By.className("ListViewItem"));

			// System.out.println("Total setup created: " +SetupList.size());
			// Loop for the different setup tiles created
			for (int i = 0; i < SetupList.size(); i++) {
				// System.out.println("setup list: " +SetupList.get(i).getText());

				List<WebElement> SetupTileInfoList = SetupList.get(i).findElements(By.className("TextBlock"));

				// System.out.println(" setup info count: " + SetupTileInfoList.size());
				// Fetch all the contents of the Asset tile
				for (int j = 0; j < SetupTileInfoList.size(); j++) {
					// System.out.println("setup TileInfo: "+SetupTileInfoList.get(j).getText());
					// SetupTileInfoList.get(j).click();
					String st = SetupTileInfoList.get(j).getText();
					if (st.equals(SetupName)) {
						SetupTileInfoList.get(j).click();

						break;
					} else {
						Actions ac = new Actions(driver);
						ac.sendKeys(Keys.ARROW_DOWN).sendKeys(Keys.RETURN).build().perform();
					}

				}
			}

		}

		public void DeleteSetup() {
			WebElement deletebtn = driver.findElementByAccessibilityId("DeleteButton");
			clickOn(deletebtn);
		}

		// PrintButton
		public void PrintSetup() {
			WebElement PrintSetup = driver.findElementByAccessibilityId("PrintButton");
			clickOn(PrintSetup);
		}

		// Verify the presence of "how do you want to open this file" window is
		// displaying
		public void click_PDFpopup_OkBtn() throws InterruptedException, AWTException {
			// hit enter
			Robot r = new Robot();
			r.keyPress(KeyEvent.VK_ENTER);
			r.keyRelease(KeyEvent.VK_ENTER);
			r = null;

		}


}
