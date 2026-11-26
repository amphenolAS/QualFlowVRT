/**
* @author manoj.ghadei
*
*/

package com.QualFlowVRT.pages;

import java.awt.AWTException;

import java.io.IOException;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;

import java.util.List;
import org.openqa.selenium.By;
import org.openqa.selenium.Keys;

import com.QualFlowVRT.base.BaseClass;
import com.QualFlowVRT.utility.TestUtilities;


public class assetDetailsPage2 extends BaseClass {

	TestUtilities tu = new TestUtilities();
	// Asset Details element variable declaration definition
	WebElement Asset_SetupTile = null;
	WebElement InitiateQual_Btn = null;
	WebElement Asset_QualTile = null;

	private void initElements() {
		Asset_SetupTile = driver.findElementByAccessibilityId("SetupsButton");
		InitiateQual_Btn = driver.findElementByAccessibilityId("StartQualificationButton");
		Asset_QualTile = driver.findElementByAccessibilityId("QualificationsButton");

	}

	assetDetailsPage2() throws IOException {
		super();
		initElements();
	}

	// Release memory
	public void resetWebElements() {
		Asset_SetupTile = null;
		InitiateQual_Btn = null;
		Asset_QualTile = null;
	}

	
	// Click the Setup list panel
	public void click_SetupListPanel() throws InterruptedException {
		clickOn(driver.findElementByClassName("ListView"));
		Thread.sleep(1000);
	}

	// click on the setup tile
	public void click_SetupTile() throws InterruptedException {
		clickOn(Asset_SetupTile);
		Thread.sleep(2000);
	}
	  public int VerCnt()
      {
      	WebElement verCnt = driver.findElementByAccessibilityId("VerificationsCountTextBlock");
      	String value = FetchText(verCnt);
      	int count = Integer.parseInt(value);
      	return count;
      }
	//Select the target Setup file
	public void Click_SetupName(String SetupName) throws IOException, InterruptedException, AWTException {
		
		List<WebElement> SetupList = driver.findElementByClassName("ListView")
				.findElements(By.className("ListViewItem"));
		//System.out.println("Total setup created: " +SetupList.size());
		
		// Loop for the different setup tiles created
		for (int i = 0; i < SetupList.size(); i++) {
			//System.out.println("setup list: " +SetupList.get(i).getText());
			List<WebElement> SetupTileInfoList = SetupList.get(i).findElements(By.className("TextBlock"));
			// System.out.println(" setup info count: " + SetupTileInfoList.size());
			
			// Fetch all the contents of the Asset tile
			for (int j = 0; j < SetupTileInfoList.size(); j++) {
				//System.out.println("setup TileInfo: "+SetupTileInfoList.get(j).getText());
				String st = SetupTileInfoList.get(j).getText();
				if (st.equals(SetupName)) {
					SetupTileInfoList.get(j).click();	
					break;					
				}
			}
		}
	}
	  
    //Select the Setup
    public void select_Setup(String SName)
    {
    	List<WebElement> listItem = driver.findElementByAccessibilityId("AssetCyclesGridView").findElements(By.className("ListViewItem"));
    	clickOn(listItem.get(0));
    	
    	Actions act = new Actions(driver);
    	for(int i=0; i<=listItem.size(); i++)
    	{
    		
    		try
    		{
    			WebElement sName = driver.findElementByAccessibilityId("AssetCyclesGridView").findElement(By.name(SName));
    			if(FetchText(sName).equals(SName))
    			{
    				clickOn(sName);
    				break;
    				}
    				
    		}
    		catch (Exception e) {
    			act.sendKeys(Keys.ARROW_DOWN).build().perform();
			}
    	} 
    }
 // click on Initiate Qual button under Setup tile
	public SelectVRTPage click_InitiateVerBtn() throws IOException {
		WebElement InitiateVer_Btn=driver.findElementByAccessibilityId("StartVerificationButton");
		clickOn(InitiateVer_Btn);
		return new SelectVRTPage();
	}
	/*
	public void Click_SetupName(String SetupName) throws IOException, InterruptedException, AWTException {
		Actions ac = new Actions(driver);
		
		List<WebElement> SetupList = driver.findElementByClassName("ListView")
				.findElements(By.className("ListViewItem"));
		clickOn(SetupList.get(0));
		System.out.println("Total setup created: " +SetupList.size());
		// Loop for the different setup tiles created
		for (int i = 0; i < SetupList.size(); i++) {
			//ac.click(SetupList.get(i));
			
			System.out.println("setup list: " +SetupList.get(i).getText());
			List<WebElement> SetupTileInfoList = SetupList.get(i).findElements(By.className("TextBlock"));
			// System.out.println(" setup info count: " + SetupTileInfoList.size());

			//ClkscrollBar_down();
			// Fetch all the contents of the Asset tile
			for (int j = 0; j < SetupTileInfoList.size(); j++) {
				System.out.println("setup TileInfo: "+SetupTileInfoList.get(j).getText());
				String st = SetupTileInfoList.get(j).getText();
				//System.out.println(st);
				if (st.equals(SetupName)) {
					//ac.click(SetupTileInfoList.get(j));
					//ac.click(SetupList.get(i));
					ac.sendKeys(Keys.ARROW_DOWN).sendKeys(Keys.RETURN).build().perform();
					//clickOn(SetupTileInfoList.get(j));
					SetupTileInfoList.get(j).click();
					Thread.sleep(2000);

					break;							
				}	
				
				//else {
					//ac.click(SetupList.get(i));
					//ac.sendKeys(Keys.ARROW_DOWN).sendKeys(Keys.RETURN).build().perform();
					//Thread.sleep(1000);
					//ac.click(SetupList.get(i));
					//clickOn(SetupList.get(i));
				//}
			}
		}

	}
*/
	
// click on Initiate Qual button under Setup tile
	public void click_InitiateQualBtn() {
		clickOn(InitiateQual_Btn);
	}
	
	// Enter Value into Sop Protocol Text Box
	public void Enter_SOPNum(String SOPNum) {
		WebElement SopNum_Field = driver.findElementByAccessibilityId("SopProtocolTextBox");
		clickOn(SopNum_Field);
		ClearText(SopNum_Field);
		enterText(SopNum_Field, SOPNum);
	}
	
	// Click on OK button for SOP/Run creation
	public void StartQual_OKButton() {
		WebElement OK_Btn_InSOPBlock = driver.findElementByAccessibilityId("StartQualificationOKButton");
		clickOn(OK_Btn_InSOPBlock);
	}
	 public boolean is_PromptQualificationStartDateTimePopup()
     {
     	WebElement timePopup = driver.findElementByAccessibilityId("PromptQualificationStartDateTimePopup");
     	boolean status = false;
     	try
     	{
     		IsElementVisibleStatus(timePopup);
					status = true;
     	}
     	catch (Exception e) {
				status = false;
			}
     	
     	return status; 
     }
	// SOP valid value
	public SelectBaseStationPage Enter_SOP(String SNum, String hours, String mins, String secs) throws InterruptedException, IOException {
		Enter_SOPNum(SNum);
		StartQual_OKButton();
		 try
         {
          if(is_PromptQualificationStartDateTimePopup()==true)
          {
          	Thread.sleep(1000);
//                	selectReqDate(mon, date, yr);
          	
          	WebElement hrs = driver.findElementByAccessibilityId("Hours");
          	Thread.sleep(1000);
          	clickOn(hrs);
          	ClearText(hrs);
          	enterText(hrs, hours);
          	
          	WebElement min = driver.findElementByAccessibilityId("Min");
          	Thread.sleep(1000);
          	clickOn(min);
          	ClearText(min);
          	enterText(min, mins);
          	
  /*        	WebElement sec = driver.findElementByAccessibilityId("Sec");
          	Thread.sleep(1000);
          	clickOn(sec);
          	ClearText(sec);
          	enterText(sec, secs); */
          	
          	WebElement okPopup = driver.findElementByAccessibilityId("PromptQualificationStartPopupOKButton");
          	Thread.sleep(1000);
          	clickOn(okPopup);
          }
         }
         catch (Exception e) {
      	   e.getMessage();
		}
		
		return new SelectBaseStationPage();
	}

	// click on the Qual tile
	public void click_QualTile() throws InterruptedException {
		clickOn(Asset_QualTile);
		Thread.sleep(3000);
	}
	
	// Click the Qual files list panel
	public void click_QualListPanel() throws InterruptedException {
		clickOn(driver.findElementByClassName("ListView"));
		Thread.sleep(1000);
	}

	// Comments given during saving the study for syncIn Setup
	public String qual_StudyFile_Comments_txt() {
		List<WebElement> comment = driver.findElementByClassName("ListViewItem")
				.findElements(By.className("TextBlock"));
		return FetchText(comment.get(5));
	}
	
	// Select any qual file based on study save comment and click on that
	public RW_FileSelctionPage Select_QualFile(String StudyComment) throws InterruptedException, IOException {
		List<WebElement> QUALList = driver.findElementByClassName("ListView")
				.findElements(By.className("ListViewItem"));
		
		//Click the 1st study file in the list
		QUALList.get(0).click();
		
		List<WebElement> QUALInfoList = QUALList.get(0).findElements(By.className("TextBlock"));
		
		// Fetch all the contents of the Asset tile
		for (int j = 0; j < QUALInfoList.size(); j++) {
			// System.out.println("AssetTileInfo: "+IRTDTileInfoList.get(j).getText());
			String st = QUALInfoList.get(j).getText();
			if (st.equals(StudyComment)) {
				WebElement GenerateReports = driver.findElementByAccessibilityId("GenerateReportsForQualButton");
				clickOn(GenerateReports);
				Thread.sleep(2000);
				break;
			}
			else {
				System.out.println("Study file not generated");
			}
		}
		return new RW_FileSelctionPage();
	}
	
/*	// user who has access will navigate to next page
	public RW_FileSelctionPage Click_GenerateReportsBtn_RWpage() throws IOException {
		WebElement GenerateReports = driver.findElementByAccessibilityId("GenerateReportsForQualButton");
		clickOn(GenerateReports);
		return new RW_FileSelctionPage();
	}*/
	
}
