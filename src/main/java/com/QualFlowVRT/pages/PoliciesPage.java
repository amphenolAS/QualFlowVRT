/**
* @author ruchika.behura
*
*/

package com.QualFlowVRT.pages;

import java.io.IOException;

import java.util.Iterator;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;


public class PoliciesPage extends com.QualFlowVRT.base.BaseClass {
	// Page element variable declaration definition
	WebElement UMHeaderText = null;
	WebElement PoliciesHeaderText = null;
	WebElement PreferencesHeaderText = null;
	WebElement HWMaintenanceHeaderText = null;
	WebElement pwdcombobox = null;
	WebElement SaveBtn = null;
	WebElement Passwords = null;
	WebElement UserManagement_TAB = null;
	WebElement ExpirePasswordComboBox = null;
	WebElement LoginFailuresComboBox = null;
	WebElement DisplayUserIdEntryCheckBox = null;
	WebElement DisablePasswordSystemCheckBox = null;
	WebElement PasswordAplhaNumericSystemCheckBox = null;
	WebElement InstrumentCalibWarningCheckBox = null;
	WebElement AutoSyncOutCheckBox = null;
	WebElement	LoginFailuresCheckBox=null;	
	WebElement pwdcheckbox = null;
	WebElement ExpirePasswordCheckBox = null;
	WebElement DisableUserafterAttemptsCheckBox = null;
	WebElement Preferences_TAB = null;
	WebElement InstrumentCalibWarningComboBox = null;
	WebElement CancelButton = null;
	WebElement DBTab = null;

	// Page element Initialize method
	private void initElements() {
		UMHeaderText = driver.findElementByName("User Management");
		PoliciesHeaderText = driver.findElementByAccessibilityId("PoliciesButton");
		PreferencesHeaderText = driver.findElementByAccessibilityId("PreferencesButton");		
		HWMaintenanceHeaderText= driver.findElementByAccessibilityId("HardwareMaintButton");	
		pwdcombobox = driver.findElementByAccessibilityId("RequireMinLengthPasswordComboBox");
		pwdcheckbox = driver.findElementByAccessibilityId("RequireMinLengthPasswordCheckBox");
		ExpirePasswordComboBox = driver.findElementByAccessibilityId("ExpirePasswordComboBox");
		ExpirePasswordCheckBox = driver.findElementByAccessibilityId("ExpirePasswordCheckBox");
		SaveBtn = driver.findElementByAccessibilityId("SaveButton");
		//Passwords = driver.findElementByName("Passwords");
		UserManagement_TAB = driver.findElementByAccessibilityId("UserManagementButton");
		Preferences_TAB = driver.findElementByAccessibilityId("PreferencesButton");
		LoginFailuresComboBox = driver.findElementByAccessibilityId("LoginFailuresComboBox");
		LoginFailuresCheckBox= driver.findElementByAccessibilityId("DisableUserafterAttemptsCheckBox");
		
		DisplayUserIdEntryCheckBox = driver.findElementByAccessibilityId("DisplayUserIdEntryCheckBox");
		//DisablePasswordSystemCheckBox = driver.findElementByAccessibilityId("DisablePasswordSystemCheckBox");
		PasswordAplhaNumericSystemCheckBox = driver.findElementByAccessibilityId("PasswordAplhaNumericSystemCheckBox");
		
		//InstrumentCalibWarningCheckBox = driver.findElementByAccessibilityId("InstrumentCalibWarningCheckBox");
		AutoSyncOutCheckBox = driver.findElementByAccessibilityId("AutoSyncOutCheckBox");
	
		DisableUserafterAttemptsCheckBox = driver.findElementByAccessibilityId("DisableUserafterAttemptsCheckBox");
		//InstrumentCalibWarningComboBox = driver.findElementByAccessibilityId("InstrumentCalibWarning_A_ID3");
		CancelButton = driver.findElementByAccessibilityId("CancelButton");
		DBTab = driver.findElementByAccessibilityId("DatabaseConfigButton");
	}

	// Constructor for initializing the page elements
	PoliciesPage() throws IOException {
		super();
		initElements();
	}

	// Release memory
	public void resetWebElements() {
		UMHeaderText = null;
		PoliciesHeaderText = null;
		PreferencesHeaderText = null;
		pwdcheckbox = null;
		ExpirePasswordCheckBox = null;
		DisableUserafterAttemptsCheckBox = null;
		Preferences_TAB = null;
		InstrumentCalibWarningComboBox = null;
		CancelButton = null;
		Passwords = null;
		UserManagement_TAB = null;
		LoginFailuresCheckBox=null;
		DBTab=null;
	}

	/*----------------------
	Methods of Policies Page
	------------------------*/
	
	// Check if UserManagement header tab is displayed & enabled
	public boolean IsUMHeaderTabEnabled() {
		return IsElementEnabledStatus(UMHeaderText);
	}
	
	public boolean IsDBConfigTabEnabled() {
		return IsElementVisibleStatus(DBTab);
	}
	
	
	// Check if Policies page is displayed
	public boolean IsPolicies_screenDisplayed() {
		return IsElementEnabledStatus(PoliciesHeaderText);
	}
	
	
	// Check if Policies page is displayed
		public boolean IsPolicies_tabDisplayed() {
			//PoliciesButton
			return IsElementVisibleStatus(PoliciesHeaderText);
		}
	
	// Check if Preferences tab is Enabled
	public boolean IsPreferenceTab_Enabled() {
		return IsElementEnabledStatus(PreferencesHeaderText);
	}

	// Check if Preferences tab is Enabled
	public boolean IsHWMaintenanceTab_Enabled() {
		return IsElementEnabledStatus(HWMaintenanceHeaderText);
	}
	
	//Navigate to UM page
	public UserManagementPage click_UMHeader() throws IOException {
		clickOn(UserManagement_TAB);
		return new UserManagementPage();
	}
	
	// click on clickOn(pwdcombobox);
	public void PWDLengthBox_Click() throws InterruptedException {
		clickOn(pwdcombobox);
	}
	

	// FetchText from Disable User Account with Consecutive Logins
	public String DisableUserAccountcombobotext() {
		return FetchText(LoginFailuresComboBox.findElement(By.className("TextBlock")));
	}

	

	// FetchText from pwd char combobox
	public String pwdLengthcombobox_text() {
		return FetchText(pwdcombobox.findElement(By.className("TextBlock")));
	}

	// click on InstrumentCalibWarningComboBox
	public void Click_InstrumentCalibWarningComboBox() throws InterruptedException {
		clickOn(InstrumentCalibWarningComboBox);
	}

	// fetch text from InstrumentCalibWarningComboBox
	public String InstrumentCalibWarningComboBox_text() {
		return FetchText(InstrumentCalibWarningComboBox);

	}

	public void ICW_9Months() throws InterruptedException {
		Click_InstrumentCalibWarningComboBox();
		WebElement option1 = driver.findElementByName("9 Months");
		clickOn(option1);
	}

	// Select any minimum length pwd
	public void SelectAny_Option_FromPWDLengthBox(String CharLength) throws InterruptedException {
		String ch1 = pwdLengthcombobox_text();
		// System.out.println(ch1);
		String SPart = ch1.split(" ")[0];
		// System.out.println(SPart);

		PWDLengthBox_Click();
		PWDLengthBox_Click();
		Actions ac = new Actions(driver);

		if (CharLength.equals("6")) {
			Thread.sleep(1000);
			ClickSaveButton();
		} else {
			for (int i = 0; i <= 11; i++) {
				ac.sendKeys(Keys.ARROW_DOWN).build().perform();
				Thread.sleep(1000);
				String ch2 = pwdLengthcombobox_text().split(" ")[0];
				// System.out.println(ch2);
				if (ch2.equals(CharLength)) {
					Thread.sleep(1000);
					break;
				}
			}
			
			ClickSaveButton();
		}

	}
	
	public void SelectAny_Option_FromPWDLengthBox_WithoutSave(String CharLength) throws InterruptedException {
		String ch1 = pwdLengthcombobox_text();
		// System.out.println(ch1);
		String SPart = ch1.split(" ")[0];
		// System.out.println(SPart);

		PWDLengthBox_Click();
		PWDLengthBox_Click();
		Actions ac = new Actions(driver);

		if (CharLength.equals("6")) {
			Thread.sleep(1000);
			//ClickSaveButton();
		} else {
			for (int i = 0; i <= 11; i++) {
				ac.sendKeys(Keys.ARROW_DOWN).build().perform();
				Thread.sleep(1000);
				String ch2 = pwdLengthcombobox_text().split(" ")[0];
				// System.out.println(ch2);
				if (ch2.equals(CharLength)) {
					Thread.sleep(1000);
					break;
				}
			}
			
		}

	}
	
	/*public void selectMonthsForCalibration()
	{
		
		WebElement month = driver.findElementByAccessibilityId("InstrumentCalibWarningComboBox");
		month.click();
		Actions act = new Actions(driver);
		
		for(int i=0;i<=24;i++) {
			act.sendKeys(Keys.ARROW_DOWN).build().perform();
		}
		
		
	}*/
	public void SelectAny_OptionToTop_FromPWDLengthBox(String CharLength) throws InterruptedException {
		String ch1 = pwdLengthcombobox_text();
		// System.out.println(ch1);
		String SPart = ch1.split(" ")[0];
		// System.out.println(SPart);

		PWDLengthBox_Click();
		PWDLengthBox_Click();
		Actions ac = new Actions(driver);

		if (CharLength.equals("32")) {
			Thread.sleep(1000);
			ClickSaveButton();
		} else {
			for (int i = 0; i <= 11; i++) {
				ac.sendKeys(Keys.ARROW_UP).build().perform();
				Thread.sleep(1000);
				String ch2 = pwdLengthcombobox_text().split(" ")[0];
				// System.out.println(ch2);
				if (ch2.equals(CharLength)) {
					Thread.sleep(1000);
					break;
				}
			}
			Thread.sleep(1000);
			ClickSaveButton();
		}

	}
   //Is Disable User Account Consecutive Login failures visible
	public boolean IsdisableUserAccountcomboboxVisible() {
		return IsElementVisibleStatus(DisableUserafterAttemptsCheckBox);
	}
	//Is Disable User Account Consecutive Login failures enabled
		public boolean IsdisableUserAccountcomboboxEnable() {
			return checkboxSelectStatus(DisableUserafterAttemptsCheckBox);
		}
	// Is password combobox visible
	public boolean IspwdcomboboxVisible() {
		return IsElementEnabledStatus(pwdcombobox);
	}
	
	// Is password combobox visible
		public boolean Ispwdcombobox_enable() {
			return checkboxSelectStatus(LoginFailuresCheckBox);
		}
	
	
	// Is LoginFailuresComboBox enable
		public boolean IsLoginFailuresComboBoxVisible() {
			return IsElementEnabledStatus(LoginFailuresComboBox);
		}

	// Is LoginFailuresComboBox enable
	public boolean IsLoginFailuresComboBox_Enable() {
		return checkboxSelectStatus(LoginFailuresCheckBox);
	}

	// DisplayUserIdEntryCheckBox
	public boolean IsUserIdEntryCheckBoxVisible() {
		return IsElementVisibleStatus(DisplayUserIdEntryCheckBox);
	}

	public boolean IsUserIdEntryCheckBox_Enabled() {
		return checkboxSelectStatus(DisplayUserIdEntryCheckBox);
	}
	public boolean IsUserIdEntryCheckBoxSelected() {
		return checkboxSelectStatus(DisplayUserIdEntryCheckBox);
	}

//	public void UserIdEntryCheckBox_Status() throws InterruptedException {
//		if (checkboxSelectStatus(DisplayUserIdEntryCheckBox) == true) {
//			System.out.println("DisplayUserIdEntryCheckBox is selected");
//		} else {
//			clickOn(AllowDValueEditingCheckBox);
//			ClickSaveButton();
//		}
//	}

	// DisablePasswordSystemCheckBox
	public boolean IsPwdsystemcheckBoxVisible() {
		return IsElementEnabledStatus(DisablePasswordSystemCheckBox);
	}

	// PasswordAplhaNumericSystemCheckBox
	public boolean IsSpecialCharCheckBoxVisible() {
		return IsElementEnabledStatus(PasswordAplhaNumericSystemCheckBox);
	}
	
	
	public void click_specialcheckbox() {
		clickOn(PasswordAplhaNumericSystemCheckBox);

	}
	
	
	// PasswordAplhaNumericSystemCheckBox
	public boolean SpecialCharCheckBox_Enable() {
		return checkboxSelectStatus(PasswordAplhaNumericSystemCheckBox);
	}

	// click PasswordAplhaNumericSystemCheckBox
	public void click_RequireSpecialCharacters() {
		clickOn(PasswordAplhaNumericSystemCheckBox);
	}
	
	
	public void select_RequireSpecialCharacters() {
		if(!checkboxSelectStatus(PasswordAplhaNumericSystemCheckBox))
		{
			clickOn(PasswordAplhaNumericSystemCheckBox);
		}
		
	}
	public void unSelect_RequireSpecialCharacters() {
		if(checkboxSelectStatus(PasswordAplhaNumericSystemCheckBox))
		{
			clickOn(PasswordAplhaNumericSystemCheckBox);
		}
		
	}
	// InstrumentCalibWarningCheckBox
	public boolean IsInstrumentCalibWarningCheckBoxVisible() {
		return IsElementEnabledStatus(InstrumentCalibWarningCheckBox);
	}

	// ExpirePasswordComboBox is visible
	public boolean IsExpirePasswordComboBoxVisible() {
		return IsElementEnabledStatus(ExpirePasswordComboBox);
	}
	
	// ExpirePasswordComboBox is visible
		public boolean ExpirePasswordComboBox_enable() {
			return checkboxSelectStatus(ExpirePasswordCheckBox);
		}
		
	// AutoSyncOutCheckBox
	public boolean IsAutoSyncOutCheckBoxVisible() {
		return IsElementEnabledStatus(AutoSyncOutCheckBox);
	}


	// AutoSyncOutCheckBox
	public boolean IsAutoSyncOutCheckBox_Enable() {
		return checkboxSelectStatus(AutoSyncOutCheckBox);
	}
	
	public void EnterUID(String UN, String PW) {
		WebElement LgInUID = driver.findElementByAccessibilityId("UserIdTextBox");
		WebElement LgInPW = driver.findElementByAccessibilityId("PasswordTextBox");
		LgInUID.sendKeys(UN);
		LgInPW.sendKeys(PW);
	}

	// Click Save button
	public void ClickSaveButton() throws InterruptedException {
		clickOn(SaveBtn);
		clickOn(SaveBtn);
	}

	
	
			
	// Click Cancel Button
	public void ClickCancelButton() throws InterruptedException {
		Thread.sleep(1000);
		clickOn(CancelButton);
	}

	// Click on um tab
	public UserManagementPage ClickUserManagement_TAB() throws InterruptedException, IOException {
		clickOn(UserManagement_TAB);
		return new UserManagementPage();
	}

	
	public boolean UserLoginPopupVisible() throws InterruptedException {
		WebElement LgInPopup = driver.findElementByName("Enter User Credentials");
		return IsElementVisibleStatus(LgInPopup);
	}

	// click on BackButton
	public MainHubPage click_BackBtn() throws InterruptedException, IOException {
		WebElement BackButton = driver.findElementByAccessibilityId("BackButton");
		clickOn(BackButton);
		Thread.sleep(1000);
		return new MainHubPage();
	}

	// click on pwdcombobox for check/Uncheck combo box
	public void clickOn_PWDcheckbox() throws InterruptedException {
		clickOn(pwdcheckbox);
		Thread.sleep(1000);
		ClickSaveButton();
	}
	public void unSelect_PWDcheckbox() throws InterruptedException {
		if(checkboxSelectStatus(pwdcheckbox))
		{
			clickOn(pwdcheckbox);
		}
		
	}
	public void select_PWDcheckbox() throws InterruptedException {
		if(!checkboxSelectStatus(pwdcheckbox))
		{
			clickOn(pwdcheckbox);
		}
		
	}
	public void deSelect_PWDcheckbox() throws InterruptedException {
		if(checkboxSelectStatus(pwdcheckbox))
		{
			clickOn(pwdcheckbox);
			Thread.sleep(1000);
		}
		
		
		//ClickSaveButton();
	}
	public boolean is_ReqMinLenPswdSelected()
	{
		return checkboxSelectStatus(pwdcheckbox);
	}
	public void click_PWDcheckbox() throws InterruptedException {
		clickOn(pwdcheckbox);
	}

	public void Enable_Editing_PWDcheckbox() throws InterruptedException {
		if (checkboxSelectStatus(pwdcheckbox) == true) {
			System.out.println("Min Length Password CheckBox is selected");
		} else {
			clickOn(pwdcheckbox);
			ClickSaveButton();
		}
	}

	public void Select_PWDcheckbox() throws InterruptedException {
		clickOn(pwdcheckbox);

	}

//Get text of the Delete Alert message
	public String get_text_from_Alertpopup() {
		WebElement deleteAsset_popup = driver.findElementByAccessibilityId("Content_String");
		return deleteAsset_popup.getAttribute("Name");
	}

//Fetch the  Alert message
	public String AlertMsg() {
		WebElement Msg = driver.findElementByAccessibilityId("displayMessageTextBlock");
		return FetchText(Msg);
	}

//fetch text

	public String ExpirePasswordComboBox_text() {
		return FetchText(ExpirePasswordComboBox.findElement(By.className("TextBlock")));
	}
	
	
	public void SelectAny_Value_fromExpirePwd_DD(int index) throws InterruptedException {
		List<WebElement> options = driver.findElementByAccessibilityId("ExpirePasswordComboBox_A_ID2")
				.findElements(By.className("ComboBoxItem"));
		options.get(index).click();
		Thread.sleep(1000);
		ClickSaveButton();
	}

	public String FetchTxt_from_ExpirePwdDD(int index) throws InterruptedException {
		List<WebElement> options = driver.findElementByAccessibilityId("ExpirePasswordComboBox_A_ID2")
				.findElements(By.className("ComboBoxItem"));

		return FetchText(options.get(index));
	}

//click On ExpirePasswordCheckBox
	public void click_ExpirePasswordCheckBox() throws InterruptedException {

		clickOn(ExpirePasswordCheckBox);
	}

	// DisableUserafterAttemptsCheckBox
	public void click_DisableUserafterAttemptsCheckBox() throws InterruptedException {

		clickOn(DisableUserafterAttemptsCheckBox);
	}
	public void select_DisableUserafterAttemptsCheckBox() throws InterruptedException {

		if(!checkboxSelectStatus(DisableUserafterAttemptsCheckBox))
		{
			clickOn(DisableUserafterAttemptsCheckBox);
		}
	}

	//
	public void Select_From_LoginFailuresDD(int index) throws InterruptedException {

		clickOn(LoginFailuresComboBox);
		List<WebElement> options = driver.findElementByAccessibilityId("LoginFailuresComboBox")
				.findElements(By.className("ComboBoxItem"));
		options.get(index).click();
		Thread.sleep(1000);
		ClickSaveButton();
	}
	

	
	
	
	public void Select_requirePWDbox() throws InterruptedException {
		clickOn(pwdcombobox);//
	}	
	public void Select_failedPWDcheckbox() throws InterruptedException {
		clickOn(LoginFailuresComboBox);//pwdcombobox

	}
	
	
	
	public int requirePswdssize() throws InterruptedException {
		List<WebElement> options = driver.findElementByAccessibilityId("RequireMinLengthPasswordComboBox")
				.findElements(By.className("ComboBoxItem"));
		//System.out.println(options.size());
		return options.size();
		
	}
	
	
	
	public int LoginFailuressize() throws InterruptedException {

		//clickOn(LoginFailuresComboBox);
		List<WebElement> options = driver.findElementByAccessibilityId("LoginFailuresComboBox")
				.findElements(By.className("ComboBoxItem"));
		//System.out.println(options.size());
		return options.size();
		
	}
	

	// Verify the Asset ID Field is enable or not

	public String UseID_Masked() {
		WebElement Idfield = driver.findElementByAccessibilityId("UserIdAsetrik");
		return Idfield.getAttribute("Value.Value");

	}

	public String Fetch_UseID() {
		WebElement Idfield = driver.findElementByAccessibilityId("UserIdTextBox");
		return Idfield.getAttribute("Value.Value");

	}

	// click on DisplayUserIdEntryCheckBox

	public void click_DisplayUserIdEntryCheckBox() {
		clickOn(DisplayUserIdEntryCheckBox);
	}

	// click on DisablePasswordSystemCheckBox

	public void click_DisablePasswordSystemCheckBox() {
		clickOn(DisablePasswordSystemCheckBox);
	}

	// click on yes or No btn in the alert message
	public LoginPage alertOptionYES() throws IOException {

		WebElement Yes_Alert_btn = driver.findElementByName("Yes");
		clickOn(Yes_Alert_btn);
		return new LoginPage();
	}

	public void clickalertYes() throws IOException {
		WebElement Yes_Alert_btn = driver.findElementByName("Yes");
		clickOn(Yes_Alert_btn);

	}


	// click on ExpirePasswordComboBox

	public void click_ExpirePasswordComboBox() {
		clickOn(ExpirePasswordComboBox);

	}
	public boolean Permission_AlertMsg_text() throws InterruptedException {
		boolean status = false;
		try
		{
			WebElement Msg = driver.findElementByAccessibilityId("displayMessageTextBlock");
			IsElementVisibleStatus(Msg);
			status = true;
		}
		catch (Exception e) {
			status = false;
		}
		
		return status;
	}
	// Select Expire Password
	public void selectExpirePassword(String pw) throws InterruptedException {
		click_ExpirePasswordComboBox();
		Thread.sleep(1000);
		//String pw1 = ExpirePasswordComboBox_text();
		//String SPart = pw1.split(" ")[0];
		String ch1 = ExpirePasswordComboBox_text();
		// System.out.println(ch1);
		String SPart = ch1.split(" ")[0];
		
		int val = Integer.parseInt(SPart);
		 System.out.println("ActPW: "+val);

		// String firstPart = pw.split(" ")[0];
		int val1 = Integer.parseInt(pw);
		// System.out.println("SetPW: "+val1);

		click_ExpirePasswordComboBox();
		click_ExpirePasswordComboBox();
		Actions ac = new Actions(driver);

		if (val1 < val) {
			for (int i = 0; i <= val; i++) {
				ac.sendKeys(Keys.ARROW_UP).build().perform();
				if (ExpirePasswordComboBox_text().split(" ")[0].equals(pw)) {
					Thread.sleep(1000);
					break;
				}
			}

		} else if (val1 > val) {
			for (int i = 0; i <= (368 - val); i++) {
				ac.sendKeys(Keys.ARROW_DOWN).build().perform();
				if (ExpirePasswordComboBox_text().split(" ")[0].equals(pw)) {
					Thread.sleep(1000);
					break;
				}
			}

		}
	}
	
	// Enable the  Instrument Calibration warning by clicking on Click_InstrumentCalibWarningCheckBox
	public void Enable_InstrumentCalibWarningCheckBox() throws InterruptedException {
		String InstruCalCheckBx_State =  InstrumentCalibWarningCheckBox.getAttribute("Toggle.ToggleState");
		//System.out.println(InstruCalCheckBx_State);
		//For enabling the Instru. Cal warning feature enter Yes as parameter
		if (InstruCalCheckBx_State.equals("0")) {
			clickOn(InstrumentCalibWarningCheckBox);
			ClickSaveButton();
			UserLoginPopup(getUID("adminFull"), getPW("adminFull"));
		}
		
	}
	
	// Disable the  Instrument Calibration warning by clicking on Click_InstrumentCalibWarningCheckBox
	public void Disable_InstrumentCalibWarningCheckBox() throws InterruptedException {
		String InstruCalCheckBx_State =  InstrumentCalibWarningCheckBox.getAttribute("Toggle.ToggleState");
		//System.out.println(InstruCalCheckBx_State);
		//For enabling the Instru. Cal warning feature enter Yes as parameter
		if (InstruCalCheckBx_State.equals("1")) {
			clickOn(InstrumentCalibWarningCheckBox);
			ClickSaveButton();
			UserLoginPopup(getUID("adminFull"), getPW("adminFull"));
		}
		
	}
	
	
	public void uncheckallfeilds() {
		clickOn(pwdcheckbox);
		clickOn(ExpirePasswordCheckBox);
		clickOn(DisplayUserIdEntryCheckBox);
		clickOn(AutoSyncOutCheckBox);
		clickOn(DisableUserafterAttemptsCheckBox);
	}

	
	
	public void uncheckpswdfeild() {
		clickOn(pwdcheckbox);
	}
	
	
	
	
	public void SelectAny_OptionToTop_FromPWDLengthBox_1(String CharLength) throws InterruptedException {
		
		PWDLengthBox_Click();
		
		List<WebElement> combo=driver.findElementsByClassName("TextBlock");
		System.out.println(combo.size());
		
		Actions ac = new Actions(driver);

		for (int i=0;i<=combo.size();i++) {
			if(combo.get(i).getText().equals(CharLength)) {
				combo.get(i).click();
				Thread.sleep(1000);
				ClickSaveButton();
				break;
			}else {
				 ac.sendKeys(Keys.ARROW_DOWN).build().perform();
			}
			
		}
			
		}
}
