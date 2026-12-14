/**
 * @author manoj ghadei
 *
 */

package com.QualFlowVRT.pages;

import java.awt.AWTException;
import java.awt.Robot;
import java.awt.event.KeyEvent;
import java.io.IOException;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;

import com.QualFlowVRT.base.BaseClass;
import com.QualFlowVRT.utility.TestUtilities;

public class FM_SyncInPage extends BaseClass{
	TestUtilities tu = new TestUtilities();
	//Page element variable declaration definition
	WebElement SyncInHeaderBtn = null;
	WebElement SyncInBrowseBtn = null;
	WebElement FltrByDtBtn = null;
	WebElement SyncInTextBox = null;
	WebElement SyncInOKbtn = null;
	WebElement SyncInBackbtn = null;
		
	//Page element Initialize method
	private void initElements()
	{
		SyncInHeaderBtn = driver.findElementByAccessibilityId("SyncIn");
		SyncInBrowseBtn = driver.findElementByAccessibilityId("SyncInFolderBrowseButton");
		SyncInTextBox = driver.findElementByAccessibilityId("SyncInFolderTextBox");
		FltrByDtBtn = driver.findElementByAccessibilityId("SyncInDateFilterCheckBox");
		SyncInOKbtn = driver.findElementByAccessibilityId("SyncInFolderOKButton");
		SyncInBackbtn = driver.findElementByAccessibilityId("BackButton");

	}
	
	//Constructor for initializing the page elements
	FM_SyncInPage() throws IOException
	{
		super();
		initElements();
	}
	
	//Release memory
	public void resetWebElements()
	{
		SyncInHeaderBtn = null;
		SyncInBrowseBtn = null;
		FltrByDtBtn = null;		
		SyncInTextBox = null;
		SyncInOKbtn = null;
		SyncInBackbtn = null;
		
	}
	
	/*----------------------
	Methods of Sync In Page
	------------------------*/

	// SyncInTextBox is visible
	public boolean SyncInTextBoxVisible() throws InterruptedException {
		return IsElementVisibleStatus(SyncInTextBox);
	}
	public boolean is_SyncInHeaderVisible()
	{
		return IsElementVisibleStatus(SyncInHeaderBtn);
	}
	public boolean is_SyncInHeaderEnable()
	{
		return IsElementEnabledStatus(SyncInHeaderBtn);
	}
	public boolean is_BrowseBtnVisible()
	{
		return IsElementVisibleStatus(SyncInBrowseBtn);
	}
	public boolean is_FltrByDateBtnVisible()
	{
		return IsElementVisibleStatus(FltrByDtBtn);
	}
	public boolean is_ToDateVisible()
	{
		List<WebElement> toDate = driver.findElementsByAccessibilityId("PART_PickerButton");
		
		return IsElementVisibleStatus(toDate.get(1));
	}
	public boolean is_FromDateVisible()
	{
		List<WebElement> fromDate = driver.findElementsByAccessibilityId("PART_PickerButton");
		
		return IsElementVisibleStatus(fromDate.get(0));
	}
	public String fetch_Date()
	{
		List<WebElement> fromDate = driver.findElementsByAccessibilityId("PART_PickerButton");
		
		return FetchText(fromDate.get(0));
	}
	public boolean is_OkBtnVisible()
	{
		return IsElementVisibleStatus(SyncInOKbtn);
	}
	public void enterTxt_SyncInTextBox(String val)
	{
		enterText(SyncInTextBox, val);
	}
	public String getTxt_SyncInTextBox()
	{
		return FetchText(SyncInTextBox);
	}
	
	// Enter sync in folder path
	public void enter_Filepath(String pathname) throws AWTException, IOException, InterruptedException{
		clickOn(SyncInBrowseBtn);
		Thread.sleep(3000);
		// switch to the file upload window
		WebElement alert = driver.switchTo().activeElement();  
		Thread.sleep(3000);
		//Eclipse
	//String fp2 = System.getProperty("user.dir") +  "\\src\\test\\resources\\TestData\\" + pathname;
		//System.out.println(fp2);

		//placed present in the jar.exe path location.
		String fp2 = System.getProperty("user.dir") + "\\" + pathname;
		alert.sendKeys(fp2);
		Thread.sleep(2000);

		//Click Select Folder button

		WebElement SelectFolderBtn = driver.findElementByAccessibilityId("1");
		Thread.sleep(1000);
		clickOn(SelectFolderBtn);
		
		// switch back
		driver.switchTo().activeElement();
		Thread.sleep(1000);
	}
	public void click_FromDate()
	{
		List<WebElement> fromDate = driver.findElementsByAccessibilityId("PART_PickerButton");
		clickOn(fromDate.get(0));
	}
	public void click_ToDate()
	{
		List<WebElement> toDate = driver.findElementsByAccessibilityId("PART_PickerButton");
		
		clickOn(toDate.get(1));
	}
	public void unSelect_FilterBtn() throws InterruptedException
	{
		if(checkboxSelectStatus(FltrByDtBtn))
			Thread.sleep(5000);
		clickOn(FltrByDtBtn);
	}
	public void click_Ok_DateSelectionPopUp() throws InterruptedException
	{
		WebElement okSymbol = driver.findElementByAccessibilityId("PART_SelectorOKButton");
		Thread.sleep(1000);
		clickOn(okSymbol);
	}
	public boolean is_PassFailCriteriaVisible()
	{
		boolean status = false;
		try
		{
			WebElement syncInPopup = driver.findElementByAccessibilityId("SyncOutTemplateCheckBox");
			if(IsElementVisibleStatus(syncInPopup))
			{
				status = true;
			}
			else
			{
				status = false;
			}
		}
		catch (Exception e) {
			e.getMessage();
		}
	//	return IsElementVisibleStatus(syncInPopup);
		return status;
	}
	public boolean is_DateSelectorDisplayed()
	{
		WebElement dateSelector = driver.findElementByAccessibilityId("PART_Popup");
		return IsElementVisibleStatus(dateSelector);
	}
	public  void selectReqDate(String mon, String dt, String yr) throws InterruptedException
	{
		click_FromDate();
		
		//PART_Popup    TextBlock  
		Actions act = new Actions(driver);
		Thread.sleep(1000);
		act.sendKeys(Keys.ARROW_RIGHT).sendKeys(Keys.ARROW_RIGHT).build().perform();
		for(int i=0; i<31;i++)
		{
			try
			{
				//WebElement year = driver.findElementByAccessibilityId("PART_Popup").findElement(By.name("2020"));
				WebElement year = driver.findElementByAccessibilityId("PART_Popup").findElement(By.name(yr));
				if(IsElementVisibleStatus(year))
				{
					clickOn(year);
					break;
				}
			}
			catch (Exception e) {
				act.sendKeys(Keys.ARROW_UP).build().perform();
			}
		}
		Thread.sleep(1000);
		act.sendKeys(Keys.ARROW_LEFT).build().perform();
		
		for(int i=0; i<31;i++)
		{
			try
			{
				//WebElement date = driver.findElementByAccessibilityId("PART_Popup").findElement(By.name("13"));
				WebElement date = driver.findElementByAccessibilityId("PART_Popup").findElement(By.name(dt));
				if(IsElementVisibleStatus(date))
				{
					clickOn(date);
					break;
				}
			}
			catch (Exception e) {
				act.sendKeys(Keys.ARROW_UP).build().perform();
			}
		}
		Thread.sleep(1000);
		act.sendKeys(Keys.ARROW_LEFT).build().perform();
		for(int i=0; i<12;i++)
		{
			try
			{
				//WebElement month = driver.findElementByAccessibilityId("PART_Popup").findElement(By.name("October"));
				WebElement month = driver.findElementByAccessibilityId("PART_Popup").findElement(By.name(mon));
				if(IsElementVisibleStatus(month))
				{
					clickOn(month);
					break;
				}
			}
			catch (Exception e) {
				act.sendKeys(Keys.ARROW_UP).build().perform();
			}
		}
		
		
	}

	
	//Click the Filter button
	public void click_FltrBtn() {
		clickOn(FltrByDtBtn);
	}
	
	// Click the Filter button
	public SyncInAssetListPage click_SyncInOK_btn() throws IOException, InterruptedException {
		//Thread.sleep(1000);
	//	clickOn(SyncInOKbtn);
		clickOn(SyncInOKbtn);
		return new SyncInAssetListPage();
	}
	public void click_OKBtn() throws IOException, InterruptedException {
		Thread.sleep(1000);
		clickOn(SyncInOKbtn);
	}
	public void click_BrowseBtn()
	{
		clickOn(SyncInBrowseBtn);
	}
	public boolean is_ExplorerWinInvoked()
	{
		//Switch to file explorer window 
		driver.switchTo().activeElement();
		
		WebElement win = driver.findElementByXPath("//*[normalize-space(.='Select Folder')]");
		return IsElementVisibleStatus(win);
	}
	//Click the SycnIn Alert confirmation message
	public void click_SyncIn_AlrtMag() {
		clickOn(FltrByDtBtn);
	}

	//Click Back button to move to File Management Page
	public MainHubPage click_BackBtn() throws IOException {
		clickOn(SyncInBackbtn);
		return new MainHubPage();
	}
	
}
