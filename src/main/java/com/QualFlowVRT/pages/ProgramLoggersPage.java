package com.QualFlowVRT.pages;

import java.io.IOException;
import java.time.Duration;
import java.util.List;

import org.openqa.selenium.TimeoutException;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.FluentWait;
import org.openqa.selenium.support.ui.Wait;

import com.QualFlowVRT.base.BaseClass;
import com.QualFlowVRT.utility.TestUtilities;

import io.appium.java_client.windows.WindowsDriver;
import io.appium.java_client.windows.WindowsElement;

public class ProgramLoggersPage extends BaseClass {

	// Calculation page element variable declaration definition
	WebElement ProgramLoggersTitle = null;
	WebElement NextButton = null;
	TestUtilities tu = new TestUtilities();

	private void initializeEelements() {
		// ProgramLoggersTitle = driver.findElementByName("Program Loggers");
		NextButton = driver.findElementByAccessibilityId("NextButton");

	}

	ProgramLoggersPage() throws IOException {
		super();
		initializeEelements();
	}

	// Release memory
	public void resetWebElements() {
		ProgramLoggersTitle = null;
		NextButton = null;

	}

// Check the presence of Mapping Sensors Station header title
	public boolean SelectBaseStationTitle_state() {
		return IsElementVisibleStatus(ProgramLoggersTitle);
	}

	// Get the Qualification navigation button enable state
	public boolean QualificationBtnEnabled_status() {
		boolean QualificationBtn_state = driver.findElementByAccessibilityId("NextButton").isEnabled();
		return QualificationBtn_state;
	}
	// Get the Qualification navigation button enable state
		public void clickNextButton() {
		WebElement nextBtn = driver.findElementByAccessibilityId("NextButton");
		nextBtn.click();
			
		}
		//Click the inititate Verification button to move to Verification page after all loggers are programmed
		public StartVerificationPage click_initiateVerificationBtn(String destination) throws IOException, InterruptedException {
			boolean initiateVerificationBtnEnableState = driver.findElementByAccessibilityId("NextButton").isEnabled();
			System.out.println("initiate Verification button enable state: " + initiateVerificationBtnEnableState);
			Thread.sleep(2000);
			while (initiateVerificationBtnEnableState == false) {
				Thread.sleep(5000);

				try {
					click_ExcludeLoggersandContinue(destination);

				} catch (Exception e) {
					System.out.println("Continue with Missing Sample alert not displayed");
				}

				boolean initiateVerificationBtnEnableState2 = driver.findElementByName("Initiate Verification").isEnabled();
				System.out.println("initiate Verification button enable state 2: " + initiateVerificationBtnEnableState2);
				if (initiateVerificationBtnEnableState2 == true) {
					break;
				}
			}

			clickOn(NextButton);
			Thread.sleep(5000);
			return new StartVerificationPage();
		}

		public void click_ExcludeLoggersandContinue(String destination) throws InterruptedException, IOException {

		    boolean ExcludeLoggersandContinuePopup_Displayed = driver.findElementByAccessibilityId("Popup Window")
		            .isDisplayed();

		    if (ExcludeLoggersandContinuePopup_Displayed) {

		        Thread.sleep(2000);
		        tu.capture_Screenshot(driver, "ExcludeLoggersandContinue_ProgramLoggersPage", destination);

		        // Click Retry once
		        WebElement retryElement = driver.findElementByName("Retry");
		        clickOn(retryElement);

		        Thread.sleep(3000);

		        // If Popup Window is still displayed, click Exclude & Continue
		        if (ExcludeLoggersandContinuePopup_Displayed) {

		            WebElement ExcludeContinueLoggers = driver.findElementByAccessibilityId("Button1");
		            clickOn(ExcludeContinueLoggers);

		            Thread.sleep(2000);
		        }
		    }
		}

	// Handle ExcludeContinueLoggers Alert message (When sensor count is less than
	// the connected loggers) in Program Loggers page

	public void click_ExcludeLoggersandContinue1(String destination) throws InterruptedException, IOException {
		boolean ExcludeLoggersandContinuePopup_Displayed = driver.findElementByAccessibilityId("Popup Window")
				.isEnabled();
		if (ExcludeLoggersandContinuePopup_Displayed) {
			Thread.sleep(2000);
			tu.capture_Screenshot(driver, "ExcludeLoggersandContinue_ProgramLoggersPage", destination);
			WebElement ExcludeContinueLoggers = driver.findElementByAccessibilityId("Button1");
			clickOn(ExcludeContinueLoggers);
			Thread.sleep(2000);
		}
	}

	// Click the Qualification button to move to Qual page after all loggers are
	// programmed
	public QualificationPage click_nextbtn(String destination) throws IOException, InterruptedException {
		boolean QualBtnEnableState1 = driver.findElementByAccessibilityId("NextButton").isEnabled();
		System.out.println("Qualification Next button enable state1: " + QualBtnEnableState1);
		Thread.sleep(2000);
		while (QualBtnEnableState1 == false) {
			Thread.sleep(5000);

			try {
				click_ExcludeLoggersandContinue(destination);

			} catch (Exception e) {
				System.out.println("Continue with Missing Sample alert not displayed");
			}

			boolean QualBtnEnableState2 = driver.findElementByName("Qualification").isEnabled();
			System.out.println("Qualification Next button enable state 2: " + QualBtnEnableState2);
			if (QualBtnEnableState2 == true) {
				break;
			}
		}

		clickOn(NextButton);
		Thread.sleep(5000);
		return new QualificationPage();
	}


public QualificationPage clickQualificationBtn(String destination) throws IOException, InterruptedException {

int maxWaitSeconds = 90;
    int pollIntervalMs = 2000;
    int elapsed = 0;

    // ✅ Step 1: Wait for success message
    boolean isSuccessMessageVisible = false;

    while (elapsed < maxWaitSeconds * 1000) {
        try {
            String statusText = driver.findElementByName("Setup Loaded to Base Station Successfully").getText();

            if (statusText.contains("Setup Loaded to Base Station Successfully")) {
                System.out.println("✅ Setup success message detected");
                isSuccessMessageVisible = true;
                break;
            }
        } catch (Exception e) {
            // Ignore and retry
        }

        Thread.sleep(pollIntervalMs);
        elapsed += pollIntervalMs;
    }

    if (!isSuccessMessageVisible) {
        throw new RuntimeException("❌ Setup success message not found");
    }

    // ✅ Step 2: Try enabling Qualification button with retry
    int retryCount = 0;
    int maxRetries = 3;

    while (retryCount < maxRetries) {

        boolean isEnabled = false;

        try {
            isEnabled = driver.findElementByAccessibilityId("NextButton").isEnabled();
            System.out.println("Qualification button enabled state: " + isEnabled);
        } catch (Exception e) {
            System.out.println("Error finding NextButton");
        }

        if (isEnabled) {
            clickOn(NextButton);
            System.out.println("✅ Qualification button clicked");
            Thread.sleep(3000);
            return new QualificationPage();
        }

        // ✅ Step 3: Handle exception scenarios
        try {
            click_ExcludeLoggersandContinue(destination);
        } catch (Exception e) {
            System.out.println("No 'Continue with Missing Sample' popup");
        }

        // ✅ Optional: refresh small UI delay instead of long wait
        Thread.sleep(3000);

        retryCount++;
        System.out.println("Retry attempt: " + retryCount);
    }

    throw new RuntimeException("❌ Qualification button not enabled after retries");
}


}
