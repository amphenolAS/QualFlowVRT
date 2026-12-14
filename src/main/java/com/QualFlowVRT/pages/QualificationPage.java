package com.QualFlowVRT.pages;

import java.io.IOException;
import java.util.List;

import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;

import com.QualFlowVRT.base.BaseClass;
import com.QualFlowVRT.utility.TestUtilities;

public class QualificationPage extends BaseClass {

	// Qualification page element variable declaration definition

	// WebElement qualification = null;
	WebElement Start_qual = null;
	TestUtilities tu = new TestUtilities();

	private void initializeEelements() {

		// qualification = driver.findElementByAccessibilityId("qualification");
	//	Start_qual = driver.findElementByAccessibilityId("btnStartQual");

	}

	QualificationPage() throws IOException {
		super();
		initializeEelements();
	}

	// Release memory
	public void resetWebElements() {
		// qualification = null;
		Start_qual = null;

	}

	// Check the presence of Mapping Sensors Station header title
	public boolean qualificationTitle_state() {
		WebElement qualification_Title = driver.findElementByAccessibilityId("qualification");
		return IsElementVisibleStatus(qualification_Title);
	}

	// fetch text from qual page
	public String qualificationTitle_Fetch() {
		WebElement qualification_Title = driver.findElementByAccessibilityId("qualification");
		return FetchText(qualification_Title);
	}

	//click on Stop_qual
	public ReadLoggersPage Click_Stop_qual() throws InterruptedException, IOException {
		WebElement Stop_qual = driver.findElementByAccessibilityId("btnStopQual");
		clickOn(Stop_qual);
		UserLoginPopup(getUID("adminFull"), getPW("adminFull"));

		return new ReadLoggersPage();

	}
	
	// Fetch Logger status text
	public String fetch_LgrStatusPopupTitle_txt() {
		WebElement loggerstatus = driver.findElementByAccessibilityId("LiveLoggerStatusPageTitle");
		return FetchText(loggerstatus);

	}

	public boolean LgrStatusPopup_enableStatus() {
		boolean LgrStatusPopup_enableState = driver.findElementByAccessibilityId("LiveLoggerStatusPageTitle")
				.isEnabled();
		return LgrStatusPopup_enableState;
	}

	// click on Exclude & Continue btn in the alert message
	public void click_ExcludeContinue_Btn() throws IOException {
		// capture_screenshot(driver, "New", "exclude");
		WebElement Exclude_btn = driver.findElementByAccessibilityId("skipButton");
		clickOn(Exclude_btn);

	}

	public void Click_ExcludeLoggers_BtnAndTakeScreenshot() {
		WebElement exclude_alertBtn = driver.findElementByAccessibilityId("skipButton");
		clickOn(exclude_alertBtn);
	}

	// Methos to click the Qual STop button
	public void click_Stop_qualbtn() {
		WebElement Stop_qual = driver.findElementByAccessibilityId("btnStopQual");
		clickOn(Stop_qual);

	}

	// Method to dynamically handle the wait time of the logger status popup
	public void handle_ExcludelgrPopup1(String destination) throws IOException, InterruptedException {
		boolean ExcludeLoggersPopup_Displayed = driver.findElementByAccessibilityId("Popup Window").isEnabled();
		if (ExcludeLoggersPopup_Displayed) {
			Thread.sleep(1000);
			tu.capture_Screenshot(driver, "ExcludelgrPopup_QualificationPage", destination);
			WebElement exclude_alertBtn = driver.findElementByAccessibilityId("skipButton");
			clickOn(exclude_alertBtn);
			Thread.sleep(2000);
		}
	}
	// Method to dynamically handle the wait time of the logger status popup
		public void handle_ExcludelgrPopupAtStoppingTheStudy1(String destination) throws IOException, InterruptedException {
			boolean ExcludeLoggersPopup_Displayed = driver.findElementByAccessibilityId("grdLoggerStatus").isEnabled();
			if (ExcludeLoggersPopup_Displayed) {
				Thread.sleep(1000);
				tu.capture_Screenshot(driver, "ExcludelgrPopup_QualificationPage", destination);
				WebElement exclude_alertBtn = driver.findElementByName(" Exclude & Continue ");
				clickOn(exclude_alertBtn);
				Thread.sleep(2000);
			}
		}

		public void handle_ExcludelgrPopupAtStoppingTheStudy(String destination) throws IOException, InterruptedException {
		    
		    boolean ExcludeLoggersPopup_Displayed = driver.findElementByAccessibilityId("grdLoggerStatus").isEnabled();
		    
		    if (ExcludeLoggersPopup_Displayed) {
		        
		        Thread.sleep(1000);
		        tu.capture_Screenshot(driver, "ExcludelgrPopup_QualificationPage", destination);

		        WebElement retryPopup = driver.findElementByName(" Retry ");
		        clickOn(retryPopup);

		        Thread.sleep(3000);

		        // If popup is still visible after Retry, click Exclude & Continue
		        try {
		            if (driver.findElementByAccessibilityId("grdLoggerStatus").isDisplayed()) {
		                WebElement exclude_alertBtn = driver.findElementByName(" Exclude & Continue ");
		                clickOn(exclude_alertBtn);
		                Thread.sleep(2000);
		            }
		        } catch (Exception e) {
		            System.out.println("Logger Status popup disappeared after Retry.");
		        }
		    }
		}
	// Method to dynamically handle the wait time of the logger status popup to go
		// away during Qual Stop
		public ReadLoggersPage handle_lgrStatusPopup_QualSTop(String destination) throws IOException, InterruptedException {
			try {
				while (LgrStatusPopup_enableStatus()) {
					Thread.sleep(3000);
					System.out.println(
							"Logger Status popup still displayed in the " + "Qual Page during the Qual Stop process...");
					try {
						handle_ExcludelgrPopupAtStoppingTheStudy(destination);
					} catch (Exception e) {
						System.out.println("Exclude Logger(s) and Continue pop up not displayed...");
					}
				}

			} catch (Exception e) {
				System.out.println("Logger Status popup either went away else not displayed in the "
						+ "Qual Page during the Qual start process...");
			}
			Thread.sleep(10000);
			return new ReadLoggersPage();

		}
		
	public ReadLoggersPage handleloggerStatusPopup_QualSTop1(String destination) throws IOException, InterruptedException {
	    long timeout = 20000; // 20 seconds max wait
	    long pollInterval = 1000; // check every 1 second
	    long startTime = System.currentTimeMillis();

	    try {
	        for (; System.currentTimeMillis() - startTime < timeout; Thread.sleep(pollInterval)) {
	            if (!LgrStatusPopup_enableStatus()) {
	                break; // popup disappeared
	            }
	            System.out.println("Logger Status popup still displayed in Qual Page during Qual Stop...");
	            try {
	                handle_ExcludelgrPopup1(destination);
	            } catch (Exception e) {
	                System.out.println("Exclude Logger(s) and Continue popup not displayed...");
	            }
	        }
	    } catch (Exception e) {
	        System.out.println("Logger Status popup either went away or was not displayed during Qual start process...");
	    }

	    return new ReadLoggersPage();
	}

	public ReadLoggersPage handleloggerStatusPopup(String destination) throws IOException, InterruptedException {

int maxWaitSeconds = 60;     // ✅ Hard stop (prevents 10 min wait)
    int pollIntervalMs = 1500;   // ✅ Faster polling
    int elapsed = 0;

    while (elapsed < maxWaitSeconds * 1000) {

        // ✅ Use element existence instead of exception-heavy method
        boolean isPopupVisible = false;

        try {
            isPopupVisible = LgrStatusPopup_enableStatus();
        } catch (Exception e) {
            isPopupVisible = false;
        }

        // ✅ Exit immediately if popup gone
        if (!isPopupVisible) {
            System.out.println("✅ Logger Status popup disappeared.");
            break;
        }

        System.out.println("Logger Status popup still displayed during Qual Stop...");

        // ✅ Handle exclude popup safely
        try {
            handle_ExcludelgrPopup1(destination);
        } catch (Exception e) {
            System.out.println("Exclude Logger popup not shown");
        }

        Thread.sleep(pollIntervalMs);
        elapsed += pollIntervalMs;
    }

    // ✅ Timeout safety (important)
    if (elapsed >= maxWaitSeconds * 1000) {
        System.out.println("⚠ Timeout: Logger popup did not disappear within 60 sec");
    }

    // ✅ Small stabilization wait (not long)
    Thread.sleep(1000);

    return new ReadLoggersPage();


	}
	public boolean is_StopQualBtnEnabled()
	{
		WebElement Stop_qual = driver.findElementByAccessibilityId("btnUserEvents");//btnUserEvents PART_ScrollViewer btnStopQual
		
		    	boolean status = false;
		    	
		    	try
		    	{
		    		waitForElementEnabled(Stop_qual);
		    		status = true;
		    	}
		    	catch (Exception e) {
					status = false;
				}
		    	return status;
	
	}
	public void waitForStopQualBtnEabled()
	{
		WebElement Stop_qual = driver.findElementByAccessibilityId("btnUserEvents");
		try
    	{
    		waitForElementEnabled(Stop_qual);
    	}
    	catch (Exception e) {
			e.getMessage();
		}
	}
/*	 public void waitForStopQualBtnEabled() throws InterruptedException
	    {
	    	while(is_StopQualBtnEnabled() == true)
	    	{
	    	if(is_StopQualBtnEnabled() == false)
	    	{
	    		break;
	    	}
	    	} 
	    
	    } */
	    public void waitForDisplayMsgVisible()
	    {
	    	try
	    	{
	    		WebElement deleteBtn = driver.findElementByAccessibilityId("displayMessageTextBlock");
	    		Thread.sleep(3000);
	    		waitForElementVisible(deleteBtn);
	    	}
	    	catch (Exception e) {
				e.printStackTrace();
			}
	    }
	  public void waitForStatusPageVisible()
	    {
	    	
	    	try
	    	{
	    		WebElement statusPage = driver.findElementByAccessibilityId("LiveLoggerStatusPageTitle");
	    		Thread.sleep(3000);
	    		waitForElementVisible(statusPage);
	    	}
	    	catch (Exception e) {
				e.printStackTrace();
			}
	    }
	 public String get_SetupName()
	    {
	    	WebElement text = driver.findElementByAccessibilityId("SetUpName1");
	    	return FetchText(text);
	    }
	
	// Method to Start Qualification
	public void click_Start_qualbtn() throws InterruptedException {
		WebElement Start_qual = driver.findElementByAccessibilityId("btnStartQual");
		clickOn(Start_qual);
		Thread.sleep(2000);
	}

	// Method to dynamically handle the wait time of the logger status popup to go
	// away
	public void handle_lgrStatusPopup_QualStart(String destination) throws IOException, InterruptedException {
		try {
			while (LgrStatusPopup_enableStatus()) {
				Thread.sleep(3000);
				System.out.println(
						"Logger Status popup still displayed in the " + "Qual Page during the Qual start process...");
				try {
					handle_ExcludelgrPopup1(destination);
				} catch (Exception e) {
					System.out.println("Exclude Logger(s) and Continue pop up not displayed...");
				}
			}

		} catch (Exception e) {
			System.out.println("Logger Status popup either went away else not displayed in the "
					+ "Qual Page during the Qual start process...");
		}

	}

	public boolean waitForHistoricalData_AlertTo_Disapper() {
		boolean flag = false;
		try {
			flag = driver.findElementByAccessibilityId("displayMessageTextBlock").isEnabled();
		} catch (Exception e) {
			System.out.println("wait for Historical Alert disappear dissapered");
		}
		return flag;
	}

	//
	public void clickQstop_ToGetRidOfHistoricalData_AlertMsg() throws IOException, InterruptedException {
		WebElement Stop_qual = driver.findElementByAccessibilityId("btnStopQual");
		clickOn(Stop_qual);
		while (waitForHistoricalData_AlertTo_Disapper()) {
			Thread.sleep(2000);
		}
		// clickOn(Stop_qual);
		System.out.println("Historical data alert not displayed");
	}

	// Click on the Home icon of the bottom apps bar to move to Main Hub page
	public MainHubPage Click_Home_Icon_AppBar() throws InterruptedException, IOException {
		WebElement qualification_Title = driver.findElementByAccessibilityId("qualification");
		clickOn(qualification_Title);
		Actions ac = new Actions(driver);
		ac.contextClick().build().perform();
		WebElement bottomMenu_Home_Icon = driver.findElementByAccessibilityId("HomeAppBarButton");
		clickOn(bottomMenu_Home_Icon);
		Thread.sleep(2000);
		return new MainHubPage();
	}

}
