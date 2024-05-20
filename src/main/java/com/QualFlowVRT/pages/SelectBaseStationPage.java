package com.QualFlowVRT.pages;

import java.io.IOException;
import java.util.List;
import java.util.concurrent.TimeUnit;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;

import com.QualFlowVRT.base.BaseClass;
import com.QualFlowVRT.utility.TestUtilities;

public class SelectBaseStationPage extends BaseClass {

	TestUtilities tu = new TestUtilities();
	
	// Calculation page element variable declaration definition
	WebElement SelectBaseStationTitle = null;
	WebElement DiscoverIOBoxButton = null;
	//WebElement btnIpConfigChange = null;
	WebElement Connect_Btn = null;
	WebElement BS_IPAddress = null;
	WebElement Add_btn = null;
	WebElement BackBtn = null;
	WebElement bsSetting = null;

	private void initializeEelements() {
		SelectBaseStationTitle = driver.findElementByName("Select Base Station");
		DiscoverIOBoxButton = driver.findElementByAccessibilityId("DiscoverIOBoxButton");
		//btnIpConfigChange = driver.findElementByAccessibilityId("btnIpConfigChange");
		Connect_Btn = driver.findElementByAccessibilityId("btnConnect");
		BS_IPAddress = driver.findElementByAccessibilityId("txtIOBox");
		Add_btn = driver.findElementByAccessibilityId("btnIOIPconnect");
		BackBtn = driver.findElementByAccessibilityId("ArrowGlyph");
		bsSetting = driver.findElementByAccessibilityId("btnBsSettings");
	}

	SelectBaseStationPage() throws IOException {
		super();
		initializeEelements();
	}

	// Release memory
	public void resetWebElements() {
		SelectBaseStationTitle = null;
		DiscoverIOBoxButton = null;
		//btnIpConfigChange = null;
		Connect_Btn = null;
		BS_IPAddress = null;
		Add_btn = null;
		BackBtn = null;
		bsSetting = null;
	}

// Check the presence of Select Base Station header title
	public boolean SelectBaseStationTitle_state() {
		return IsElementVisibleStatus(SelectBaseStationTitle);
	}

//click on DiscoverIOBoxButton
	public void Click_DiscoverBS() throws InterruptedException {
		clickOn(DiscoverIOBoxButton);
		Thread.sleep(5000);
	}

	// BS list box is displayed
	public boolean BSListbox_Isdisplayed() {
		WebElement BSListbox = driver.findElementByName("VRT.DataObjects.DataContracts.BSBoxDetails");
		return BSListbox.isDisplayed();

	}

// click on BS listbox        

	public void Select_BSListbox(String BSName) throws IOException, InterruptedException {
		List<WebElement> BSList = driver.findElementByAccessibilityId("Set1TextTileLandingGrid")
				.findElements(By.className("GridViewItem"));

		for (int i = 0; i < BSList.size(); i++) {
			System.out.println(BSList.size());
			//System.out.println("BS list: " +BSList.get(i).getText());

			List<WebElement> BSTileInfoList = BSList.get(i).findElements(By.className("TextBlock"));

			for (int j = 0; j < BSTileInfoList.size(); j++) {
				 System.out.println("BS TileInfo: "+BSTileInfoList.get(j).getText());

				if (BSTileInfoList.get(j).getText().equals(BSName)) {
					clickOn(BSTileInfoList.get(j));
					Thread.sleep(2000);
					break;

				}
			}
		}

	}
	public void click_BaseStation(String ip) throws InterruptedException
	{
		List<WebElement> ipAdd = driver.findElementsByAccessibilityId("textBlockIpAddress");
		
		for(WebElement AVSIP:ipAdd)
		{
			if(FetchText(AVSIP).equalsIgnoreCase("Ethernet IP-- "+ip))
			{
		//		waitForElementLoad(AVSIP, 50000);
				Thread.sleep(2000);
				clickOn(AVSIP);
				break;
			}
			
		}
	}
	public boolean is_BaseStationVisible(String ip) throws InterruptedException
	{
		List<WebElement> ipAdd = driver.findElementsByAccessibilityId("textBlockIpAddress");
		boolean status = false;
		for(WebElement AVSIP:ipAdd)
		{
			
			try
			{
				String txt = FetchText(AVSIP);
				
			if(IsElementVisibleStatus(AVSIP))
			{
				txt.equalsIgnoreCase("Ethernet IP-- "+ip);
				System.out.println(txt);
			//	 IsElementVisibleStatus(AVSIP);
				 status = true;
				break;
			}
			}
			catch (Exception e) {
				status = false;
			}
			
		}
		return status;
	}
	
/*	public void select_BS(String ip) throws InterruptedException
	{
		Thread.sleep(20000);
		if(!is_BaseStationVisible("Ethernet IP-- "+ip))
		{
			System.out.println(is_BaseStationVisible(ip)+"false");
			Enter_BS_IPAddress(ip);
			Enter_Add_btn();
			Thread.sleep(3000);
			click_BaseStation("Ethernet IP-- "+ip);
		}
		else
		{
			System.out.println(is_BaseStationVisible(ip)+"true");
			click_BaseStation("Ethernet IP-- "+ip);
		}
	}
	*/
	// click on btnIpConfigChange
	public void Click_ConfigBtn() {
		//clickOn(btnIpConfigChange);
		WebElement BStoIdeal = driver.findElementByAccessibilityId("btnQuitQual");
		clickOn(BStoIdeal);
		WebElement Yes = driver.findElementByAccessibilityId("Button1");
		clickOn(Yes);
	}

//set BS to ideal 
	public void Click_SetBSideal() throws InterruptedException {
		WebElement BStoIdeal = driver.findElementByAccessibilityId("btnQuitQual");
		clickOn(BStoIdeal);
//		WebElement Yes = driver.findElementByAccessibilityId("Button1");
//		clickOn(Yes);
		tu.click_YesBtn_popup();
	}

	// click on connect btn to navigate SelectLoggersPage
	public SelectLoggersPage Click_ConnectBtn() throws IOException, InterruptedException {
		Thread.sleep(1000);
		clickOn(Connect_Btn);
		Thread.sleep(2000);
		try
		{
			WebElement alert_Msg = driver.findElementByName("Base station is in Join Mode. Use ‘BS Settings’ Screen to set Base Station to IDLE and try to connect again.");
			WebElement dltBtn = driver.findElementByAccessibilityId("btnDelete");
			int explicitWaitTimeout = 10; 
	        driver.manage().timeouts().implicitlyWait(explicitWaitTimeout, TimeUnit.SECONDS);
			if(IsElementVisibleStatus(alert_Msg))
			{
				Thread.sleep(1000);
				clickOn(dltBtn);
				Thread.sleep(1000);
				clickOn(bsSetting);
				Click_SetBSideal();
				Thread.sleep(1000);
				UserLoginPopup(getUID("adminFull"), getPW("adminFull"));
				Thread.sleep(30000);
				clickOn(Connect_Btn);
				Thread.sleep(1000);
				
			}
			
		}
		catch (Exception e) {
			e.getMessage();
		}
		try
		{
			WebElement qualMode = driver.findElementByAccessibilityId("Content_String");
			if(IsElementVisibleStatus(qualMode))
			{
				WebElement Yes = driver.findElementByAccessibilityId("Button0");
				clickOn(Yes);
				Thread.sleep(1000);
				clickOn(bsSetting);
				Click_SetBSideal();
				Thread.sleep(1000);
				UserLoginPopup(getUID("adminFull"), getPW("adminFull"));
				Thread.sleep(30000);
				clickOn(Connect_Btn);
				Thread.sleep(1000);
			}
		}
			catch (Exception e) {
				e.getMessage();
			}
	
//		int explicitWaitTimeout = 50; 
//        driver.manage().timeouts().implicitlyWait(explicitWaitTimeout, TimeUnit.SECONDS);
		
		return new SelectLoggersPage();
	}

	// click on connect btn to navigate QualificationPage via Discover tile while any study is already running
	public QualificationPage ClickConnectBtn_ViaDiscovertile() throws IOException, InterruptedException {
		clickOn(Connect_Btn);
		Thread.sleep(3000);
		return new QualificationPage();
	}

	// BS_IPAddress
	public void Enter_BS_IPAddress(String IP) {
		clickOn(BS_IPAddress);
		ClearText(BS_IPAddress);
		enterText(BS_IPAddress, IP);

	}
	

	// click_on ADD btn

	public void Enter_Add_btn() throws InterruptedException {
		Thread.sleep(1000);
		clickOn(Add_btn);
	}

	// click on backbtn

	public MainHubPage clickBackBtn() throws IOException {
		clickOn(BackBtn);
		return new MainHubPage();
	}
}
