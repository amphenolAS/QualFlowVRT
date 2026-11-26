package com.QualFlowVRT.pages;

import java.io.IOException;

import org.openqa.selenium.WebElement;

import com.QualFlowVRT.base.BaseClass;
import com.QualFlowVRT.utility.TestUtilities;

public class StartVerificationPage extends BaseClass{
	
	
	WebElement selectAll = null;
	WebElement initVer = null;
	
	TestUtilities tu = new TestUtilities();
	public void initialization()
	{
		selectAll = driver.findElementByAccessibilityId("btnVerCal");
		initVer = driver.findElementByAccessibilityId("btnStVerify");
		
	}
	

	public StartVerificationPage() throws IOException {
		super();
		initialization();
	}
	
	//Release Memory
		public void resetWebElements()
		{
			selectAll = null;
			initVer = null;
		}
		
		public void click_SelectAllBtn() throws InterruptedException
		{
			Thread.sleep(2000);
			clickOn(selectAll);
		}

		public SetupVerificationPage click_initVer() throws IOException
		{
			clickOn(initVer);
			return new SetupVerificationPage();
		}
		//Create a method to click hardwarebutton
		public HardwarePage click_hardwareBtn() throws InterruptedException, IOException
		{
			Thread.sleep(2000);
			WebElement hardwareBtn = driver.findElementByAccessibilityId("btCSHardwareConnection");
			clickOn(hardwareBtn);
			 return new HardwarePage();
		
			
		}
		//CReate a method to click on the back button to move to Start verification page
		public void click_backBtn() throws InterruptedException
		{
			Thread.sleep(2000);
			WebElement backBtn = driver.findElementByAccessibilityId("ArrowGlyph");
			clickOn(backBtn);
		}
		
		//Create a method to click start button to start the verification process
		public void click_startBtn() throws InterruptedException
		{
			Thread.sleep(2000);
			WebElement startBtn = driver.findElementByAccessibilityId("btnStartCalib");
			clickOn(startBtn);
		}
//Create a method to check the IRTD value should be equal to 0.012
		public boolean check_IRTD_value() throws InterruptedException
		{
			Thread.sleep(2000);
			WebElement irtdValue = driver.findElementByAccessibilityId("IRTDTextBox");
			String irtdValueText = irtdValue.getText();
			System.out.println("IRTD Value: " + irtdValueText);
			if(irtdValueText.equals("0.012"))
			{
				return true;
			}
			else
			{
				return false;
			}
		}

		
}
