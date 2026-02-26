package com.QualFlowVRT.testcases;

import java.awt.AWTException;
import java.io.IOException;
import java.text.ParseException;
import java.util.concurrent.TimeUnit;

import org.testng.ITestResult;
import org.testng.annotations.AfterClass;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import com.QualFlowVRT.base.BaseClass;
import com.QualFlowVRT.pages.FM_SyncInPage;
import com.QualFlowVRT.pages.FileManagementPage;
import com.QualFlowVRT.pages.LoginPage;
import com.QualFlowVRT.pages.MainHubPage;
import com.QualFlowVRT.pages.MappingSensorsPage;
import com.QualFlowVRT.pages.ProgramLoggersPage;
import com.QualFlowVRT.pages.QualificationPage;
import com.QualFlowVRT.pages.RW_FileSelctionPage;
import com.QualFlowVRT.pages.ReadLoggersPage;
import com.QualFlowVRT.pages.SelectBaseStationPage;
import com.QualFlowVRT.pages.SelectLoggersPage;
import com.QualFlowVRT.pages.SyncInAssetListPage;
import com.QualFlowVRT.pages.UserManagementPage;
import com.QualFlowVRT.pages.assetCreationPage;
import com.QualFlowVRT.pages.assetDetailsPage2;
import com.QualFlowVRT.pages.assetHubPage;
import com.QualFlowVRT.utility.QualificationUtility;
import com.QualFlowVRT.utility.TestUtilities;
import com.relevantcodes.extentreports.ExtentReports;
import com.relevantcodes.extentreports.ExtentTest;
import com.relevantcodes.extentreports.LogStatus;

public class QualificationProcessE2ETest extends BaseClass{
	
	public QualificationProcessE2ETest() throws IOException
	{
		super();
	}

	public ExtentReports extent;
	public ExtentTest extentTest;

	// Initialization of the Pages
	LoginPage LoginPage;
	MainHubPage MainHubPage;
	UserManagementPage UserManagementPage;
	assetHubPage assetHubPage;
	assetCreationPage assetCreationPage;
	assetDetailsPage2 assetDetailsPage2;

	SelectBaseStationPage SelectBaseStationPage;
	SelectLoggersPage SelectLoggersPage;
	MappingSensorsPage MappingSensorsPage;
	ProgramLoggersPage ProgramLoggersPage;
	QualificationPage QualificationPage;
	ReadLoggersPage ReadLoggersPage;
	RW_FileSelctionPage RWFileSelctionPage;
	FileManagementPage FileManagementPage;
	FM_SyncInPage FM_SyncInPage;
	SyncInAssetListPage SyncInAssetListPage;
	TestUtilities tu = new TestUtilities();

	// Before Class -All the tests are conducted
	@BeforeClass
	public void PreSetup() throws InterruptedException, IOException, ParseException, AWTException {

		//extent = new ExtentReports(System.getProperty("user.dir") + "/test-output/ER_" + "QualificationProcessTest" + ".html", true);
		extent = new ExtentReports(System.getProperty("user.dir") + "/test-output/ER_" + "VRT_QualificationE2ETest" + ".html", true);
		//extent = new ExtentReports(System.getProperty("user.dir") + "/test-output/ER_" + "Qualification_STOPTest" + ".html", true);
		extent.addSystemInfo("TestSuiteName", "VRT_QualificationE2ETest");
		extent.addSystemInfo("BS Firmware Version", prop.getProperty("BS_Version"));
		extent.addSystemInfo("Lgr Firmware Version", prop.getProperty("Lgr_Version"));
		//		extent.addSystemInfo("Software Version", prop.getProperty("ScriptVersion"));
		extent.addSystemInfo("User Name", prop.getProperty("User_Name1"));
		//System.out.println("Qualification Process Test is in Progress..");
		System.out.println("Qualification E2E Test is in Progress..");
		//System.out.println("Qualification STOP Test is in Progress..");	

		LaunchApp("Kaye.ValProbeRT_racmveb2qnwa8!App");
		Thread.sleep(500);
		LoginPage = new LoginPage();
		extent.addSystemInfo("VRT Software Version", LoginPage.get_SWVersion_About_Text());

		MainHubPage = LoginPage.Login(getUID("adminFull"), getPW("adminFull"));
		assetHubPage = MainHubPage.Click_AssetTile2();
		
		if(!assetHubPage.is_AssetDisplayed("Asset01"))
		{
		MainHubPage = assetHubPage.click_BackBtn();	
		FileManagementPage = MainHubPage.ClickFileManagementTitle();
		FM_SyncInPage = FileManagementPage.ClickSyncInBtn_SyncinPage(getUID("adminFull"), getPW("adminFull"));
		//FM_SyncInPage = FileManagementPage.ClickSyncInBtn_SyncinPage("1","111111");
		FM_SyncInPage.enter_Filepath("syncin");
		FM_SyncInPage.unSelect_FilterBtn();
		SyncInAssetListPage = FM_SyncInPage.click_SyncInOK_btn();
		SyncInAssetListPage.click_SelectAllBtn();
		SyncInAssetListPage.click_OkOnSyncInSelections();
		Thread.sleep(1000);
		tu.click_YesBtn_popup();
		Thread.sleep(3000);
		SyncInAssetListPage.click_OK_popup();  
		}
		
		else
		{
			Thread.sleep(3000);
			AppClose();
			Thread.sleep(3000); 
		}  
	}

	// @AfterClass-All the tests are conducted
	@AfterClass
	public void endReport_releaseMomory() throws InterruptedException {
		Thread.sleep(1000);
		extent.flush();
		extent.close();
	}

	// Before Method(Test) method
	@BeforeMethod(alwaysRun = true)
	public void Setup() throws InterruptedException, IOException {
		Thread.sleep(3000);
		LaunchApp("Kaye.ValProbeRT_racmveb2qnwa8!App");
		Thread.sleep(500);
		LoginPage = new LoginPage();

	}

	// @AfterMethod TearDown of the App
	@AfterMethod(alwaysRun = true)
	public void Teardown(ITestResult result) throws IOException {
		if (result.getStatus() == ITestResult.FAILURE) {
			// to add name in extent report
			extentTest.log(LogStatus.FAIL, "TEST CASE FAILED IS # " + result.getName() + " #");
			// to add error/exception in extent report
			extentTest.log(LogStatus.FAIL, "TEST CASE FAILED IS # " + result.getThrowable() + " #");
			// to add screenshot in extent report
			String screenshotPath1 = TestUtilities.getFailedTCScreenshot(driver, result.getName());
			extentTest.log(LogStatus.FAIL, extentTest.addScreenCapture(screenshotPath1));
			// to add screencast/video in extent report
			// extentTest.log(LogStatus.FAIL, extentTest.addScreencast(screenshotPath));

		} else if (result.getStatus() == ITestResult.SKIP) {
			extentTest.log(LogStatus.SKIP, "Test Case SKIPPED IS " + result.getName());
		} else if (result.getStatus() == ITestResult.SUCCESS) {
			extentTest.log(LogStatus.PASS, "Test Case PASSED IS # " + result.getName() + " #");

		}
		extent.endTest(extentTest); // ending test and ends the current test and prepare to create html report
		driver.quit();
	}
	

	// Qualification Cases
	// QUALIFICATION START-STOP process for a 10 mnt study
	
	@Test(priority = 0, dataProvider = "QUAL001", dataProviderClass = QualificationUtility.class, 
			description = "Qualification process flow")
	public void QUAL001(String RunNo,String UID,String  PW, String Aname, String Sname, String BSIP, String SetupSOP, 
			String StartQual_Hours, String StartQual_Min, String StartQual_Sec, String StudyTimeInMinutes, String StudySaveComment) throws InterruptedException, IOException, AWTException {

		extentTest = extent.startTest(RunNo);
		//SoftAssert sa = new SoftAssert();

		//Deleting/CLearing the log files present in the C-Drive comlog folder
		String path1 = "C:\\DataFiles\\COMMLog";
		tu.DeleteFiles(path1);
		//Deleting/Clearing the log files present in the App DataFiles folder

		String path2 = "C:\\Program Files (x86)\\Kaye\\Kaye AVS Service\\DataFiles\\Logs";
		tu.DeleteFiles(path2);

		String FPath2 = System.getProperty("user.home") + "\\Documents"+"\\" +RunNo+"-"+Aname+"_"+Sname+"_"+tu.get_CurrentDateandTimeStamp2("ddMMyyyy-HHmmss");
		//System.out.println(Path);
		tu.create_Folder(FPath2);

		MainHubPage = LoginPage.Login(UID, PW);
		
		assetHubPage = MainHubPage.Click_AssetTile2();
		assetDetailsPage2 = assetHubPage.click_Asset(Aname);
		Thread.sleep(2000);
		assetDetailsPage2.Click_SetupName(Sname);
		Thread.sleep(1000);
		assetDetailsPage2.click_InitiateQualBtn();
		SelectBaseStationPage = assetDetailsPage2.Enter_SOP(SetupSOP, StartQual_Hours, StartQual_Min, StartQual_Sec);
		Thread.sleep(20000);
		SelectBaseStationPage.Enter_BS_IPAddress(BSIP);
		Thread.sleep(2000);
		SelectBaseStationPage.Enter_Add_btn();
		Thread.sleep(8000);
		SelectBaseStationPage.click_BaseStation(BSIP);
		Thread.sleep(2000); 
		SelectLoggersPage = SelectBaseStationPage.Click_ConnectBtn();   
		Thread.sleep(3000);
		//Conduct Force Idle Operation
		SelectLoggersPage.click_SelectAllLoggers_Btn();
		Thread.sleep(2000);
		SelectLoggersPage.click_ForceIdle_Btn();
		SelectLoggersPage.click_SelectAllLoggers_Btn();
		tu.getScreenshot(driver, "Loggers_count");
		SelectLoggersPage.clickNext_MappingSensorBtn();

		try {
			SelectLoggersPage.click_AddEqp(FPath2);
			SelectLoggersPage.click_YesTo_BatteryAlert(FPath2);
		} catch (Exception e) {
			System.out.println("No Equipment addition alert message displayed");
		}

		MappingSensorsPage = SelectLoggersPage.lgrStatusPopup_wait();  
		Thread.sleep(3000);
		MappingSensorsPage.click_btnAutoMap_Btn();
		MappingSensorsPage.sensorAutoMao_operation();
		ProgramLoggersPage = MappingSensorsPage.click_NextButton_withUnmappedSensors();
		Thread.sleep(2000);
		QualificationPage = ProgramLoggersPage.click_nextbtn(FPath2);
		
		QualificationPage.waitForStopQualBtnEabled();
		Thread.sleep(1000);
		int TimeInput = Integer.parseInt(StudyTimeInMinutes);
		TimeUnit.MINUTES.sleep(TimeInput);
		QualificationPage.click_Stop_qualbtn();
		UserLoginPopup(UID, PW);
		ReadLoggersPage = QualificationPage.handle_lgrStatusPopup_QualSTop(FPath2);
		Thread.sleep(10000);
		ReadLoggersPage.click_SaveSTudybtn(FPath2);
//		ReadLoggersPage.click_saveBtn(FPath2); 
		UserLoginPopup(UID, PW);

		MainHubPage = ReadLoggersPage.click_okAndEnterComment(StudySaveComment, UID, PW, FPath2);

		LoginPage = MainHubPage.UserSignOut();
		tu.Copy_FolderFromOneDirectoryToANother(path2, FPath2);
		LoginPage.ClickCancelBtn();  
	} 
	
	@Test(priority = 3, dataProvider = "QUAL002", dataProviderClass = QualificationUtility.class, 
			description = "Qualification process flow")
	public void QUAL002(String RunNo,String UID,String  PW, String Aname, String Sname, String BSIP, String SetupSOP, 
			String StartQual_Hours, String StartQual_Min, String StartQual_Sec, String StudyTimeInMinutes, String StudySaveComment) throws InterruptedException, IOException, AWTException {

		extentTest = extent.startTest(RunNo);
		//SoftAssert sa = new SoftAssert();

		//Deleting/CLearing the log files present in the C-Drive comlog folder
		String path1 = "C:\\DataFiles\\COMMLog";
		tu.DeleteFiles(path1);
		//Deleting/Clearing the log files present in the App DataFiles folder

		String path2 = "C:\\Program Files (x86)\\Kaye\\Kaye AVS Service\\DataFiles\\Logs";
		tu.DeleteFiles(path2);

		String FPath2 = System.getProperty("user.home") + "\\Documents"+"\\" +RunNo+"-"+Aname+"_"+Sname+"_"+tu.get_CurrentDateandTimeStamp2("ddMMyyyy-HHmmss");
		//System.out.println(Path);
		tu.create_Folder(FPath2);

		MainHubPage = LoginPage.Login(UID, PW);

		assetHubPage = MainHubPage.Click_AssetTile2();
		assetDetailsPage2 = assetHubPage.click_Asset(Aname);
		Thread.sleep(2000);
		assetDetailsPage2.Click_SetupName(Sname);
		Thread.sleep(1000);
		assetDetailsPage2.click_InitiateQualBtn();
		SelectBaseStationPage = assetDetailsPage2.Enter_SOP(SetupSOP, StartQual_Hours, StartQual_Min, StartQual_Sec);
		Thread.sleep(20000);
		SelectBaseStationPage.Enter_BS_IPAddress(BSIP);
		Thread.sleep(2000);
		SelectBaseStationPage.Enter_Add_btn();
		Thread.sleep(8000);
		SelectBaseStationPage.click_BaseStation(BSIP);
		Thread.sleep(2000); 
		SelectLoggersPage = SelectBaseStationPage.Click_ConnectBtn();   
		Thread.sleep(3000);
		//Conduct Force Idle Operation
		SelectLoggersPage.click_SelectAllLoggers_Btn();
		Thread.sleep(2000);
		SelectLoggersPage.click_ForceIdle_Btn();
		SelectLoggersPage.click_SelectAllLoggers_Btn();
		tu.getScreenshot(driver, "Loggers_count");
		SelectLoggersPage.clickNext_MappingSensorBtn();

		try {
			SelectLoggersPage.click_AddEqp(FPath2);
			SelectLoggersPage.click_YesTo_BatteryAlert(FPath2);
		} catch (Exception e) {
			System.out.println("No Equipment addition alert message displayed");
		}

		MappingSensorsPage = SelectLoggersPage.lgrStatusPopup_wait();  
		Thread.sleep(3000);
		MappingSensorsPage.click_btnAutoMap_Btn();
		MappingSensorsPage.sensorAutoMao_operation();
		ProgramLoggersPage = MappingSensorsPage.click_NextButton_withUnmappedSensors();
		Thread.sleep(2000);
		QualificationPage = ProgramLoggersPage.click_nextbtn(FPath2);
		QualificationPage.waitForStopQualBtnEabled();
		Thread.sleep(1000);
	//	QualificationPage.waitForDisplayMsgVisible();
		TimeUnit.MINUTES.sleep(5);
		ReadLoggersPage = QualificationPage.handle_lgrStatusPopup_QualSTop(FPath2);
		Thread.sleep(10000);
		ReadLoggersPage.click_SaveSTudybtn(FPath2); 
//		ReadLoggersPage.click_saveBtn(FPath2); 
		UserLoginPopup(UID, PW);
		MainHubPage = ReadLoggersPage.click_okAndEnterComment(StudySaveComment, UID, PW, FPath2);

		LoginPage = MainHubPage.UserSignOut();
		tu.Copy_FolderFromOneDirectoryToANother(path2, FPath2);
		LoginPage.ClickCancelBtn();  
	}
	
	@Test(priority = 1, dataProvider = "QUAL003", dataProviderClass = QualificationUtility.class, 
			description = "Qualification process flow")
	public void QUAL003(String RunNo,String UID,String  PW, String Aname, String Sname, String BSIP, String SetupSOP, 
			String StartQual_Hours, String StartQual_Min, String StartQual_Sec, String StudyTimeInMinutes, String StudySaveComment) throws InterruptedException, IOException, AWTException {

		extentTest = extent.startTest(RunNo);
		//SoftAssert sa = new SoftAssert();

		//Deleting/CLearing the log files present in the C-Drive comlog folder
		String path1 = "C:\\DataFiles\\COMMLog";
		tu.DeleteFiles(path1);
		//Deleting/Clearing the log files present in the App DataFiles folder

		String path2 = "C:\\Program Files (x86)\\Kaye\\Kaye AVS Service\\DataFiles\\Logs";
		tu.DeleteFiles(path2);

		String FPath2 = System.getProperty("user.home") + "\\Documents"+"\\" +RunNo+"-"+Aname+"_"+Sname+"_"+tu.get_CurrentDateandTimeStamp2("ddMMyyyy-HHmmss");
		//System.out.println(Path);
		tu.create_Folder(FPath2);

		MainHubPage = LoginPage.Login(UID, PW);
		assetHubPage = MainHubPage.Click_AssetTile2();
		assetDetailsPage2 = assetHubPage.click_Asset(Aname);
		Thread.sleep(2000);
		assetDetailsPage2.Click_SetupName(Sname);
		Thread.sleep(1000);
		assetDetailsPage2.click_InitiateQualBtn();
		SelectBaseStationPage = assetDetailsPage2.Enter_SOP(SetupSOP, StartQual_Hours, StartQual_Min, StartQual_Sec);
		Thread.sleep(20000);
		SelectBaseStationPage.Enter_BS_IPAddress(BSIP);
		Thread.sleep(2000);
		SelectBaseStationPage.Enter_Add_btn();
		Thread.sleep(8000);
		SelectBaseStationPage.click_BaseStation(BSIP);
		Thread.sleep(2000); 
		SelectLoggersPage = SelectBaseStationPage.Click_ConnectBtn();   
		Thread.sleep(3000);
		//Conduct Force Idle Operation
		SelectLoggersPage.click_SelectAllLoggers_Btn();
		Thread.sleep(2000);
		SelectLoggersPage.click_ForceIdle_Btn();
		SelectLoggersPage.click_SelectAllLoggers_Btn();
		tu.getScreenshot(driver, "Loggers_count");
		SelectLoggersPage.clickNext_MappingSensorBtn();

		try {
			SelectLoggersPage.click_AddEqp(FPath2);
			SelectLoggersPage.click_YesTo_BatteryAlert(FPath2);
		} catch (Exception e) {
			System.out.println("No Equipment addition alert message displayed");
		}

		MappingSensorsPage = SelectLoggersPage.lgrStatusPopup_wait();  
		Thread.sleep(3000);
		MappingSensorsPage.click_btnAutoMap_Btn();
		MappingSensorsPage.sensorAutoMao_operation();
		ProgramLoggersPage = MappingSensorsPage.click_NextButton_withUnmappedSensors();
		Thread.sleep(2000);
		QualificationPage = ProgramLoggersPage.click_nextbtn(FPath2);
		QualificationPage.waitForStopQualBtnEabled();
		Thread.sleep(1000);
	//	QualificationPage.waitForDisplayMsgVisible();
		TimeUnit.MINUTES.sleep(6);
		ReadLoggersPage = QualificationPage.handle_lgrStatusPopup_QualSTop(FPath2);
		Thread.sleep(10000);
		ReadLoggersPage.click_SaveSTudybtn(FPath2); 
//		ReadLoggersPage.click_saveBtn(FPath2); 
		UserLoginPopup(UID, PW);
		MainHubPage = ReadLoggersPage.click_okAndEnterComment(StudySaveComment, UID, PW, FPath2);

		LoginPage = MainHubPage.UserSignOut();
		tu.Copy_FolderFromOneDirectoryToANother(path2, FPath2);
		LoginPage.ClickCancelBtn();  
	}
	
	@Test(priority = 2, dataProvider = "QUAL004", dataProviderClass = QualificationUtility.class, 
			description = "Qualification process flow")
	public void QUAL004(String RunNo,String UID,String  PW, String Aname, String Sname, String BSIP, String SetupSOP, 
			String StartQual_Hours, String StartQual_Min, String StartQual_Sec, String StudyTimeInMinutes, String StudySaveComment) throws InterruptedException, IOException, AWTException {

		extentTest = extent.startTest(RunNo);
		//SoftAssert sa = new SoftAssert();

		//Deleting/CLearing the log files present in the C-Drive comlog folder
		String path1 = "C:\\DataFiles\\COMMLog";
		tu.DeleteFiles(path1);
		//Deleting/Clearing the log files present in the App DataFiles folder

		String path2 = "C:\\Program Files (x86)\\Kaye\\Kaye AVS Service\\DataFiles\\Logs";
		tu.DeleteFiles(path2);

		String FPath2 = System.getProperty("user.home") + "\\Documents"+"\\" +RunNo+"-"+Aname+"_"+Sname+"_"+tu.get_CurrentDateandTimeStamp2("ddMMyyyy-HHmmss");
		//System.out.println(Path);
		tu.create_Folder(FPath2);

		MainHubPage = LoginPage.Login(UID, PW);
		assetHubPage = MainHubPage.Click_AssetTile2();
		assetDetailsPage2 = assetHubPage.click_Asset(Aname);
		Thread.sleep(2000);
		assetDetailsPage2.Click_SetupName(Sname);
		Thread.sleep(1000);
		assetDetailsPage2.click_InitiateQualBtn();
		SelectBaseStationPage = assetDetailsPage2.Enter_SOP(SetupSOP, StartQual_Hours, StartQual_Min, StartQual_Sec);
		Thread.sleep(20000);
		SelectBaseStationPage.Enter_BS_IPAddress(BSIP);
		Thread.sleep(2000);
		SelectBaseStationPage.Enter_Add_btn();
		Thread.sleep(8000);
		SelectBaseStationPage.click_BaseStation(BSIP);
		Thread.sleep(2000); 
		SelectLoggersPage = SelectBaseStationPage.Click_ConnectBtn();   
		Thread.sleep(3000);
		//Conduct Force Idle Operation
		SelectLoggersPage.click_SelectAllLoggers_Btn();
		Thread.sleep(2000);
		SelectLoggersPage.click_ForceIdle_Btn();
		SelectLoggersPage.click_SelectAllLoggers_Btn();
		tu.getScreenshot(driver, "Loggers_count");
		SelectLoggersPage.clickNext_MappingSensorBtn();

		try {
			SelectLoggersPage.click_AddEqp(FPath2);
			SelectLoggersPage.click_YesTo_BatteryAlert(FPath2);
		} catch (Exception e) {
			System.out.println("No Equipment addition alert message displayed");
		}

		MappingSensorsPage = SelectLoggersPage.lgrStatusPopup_wait();  
		Thread.sleep(3000);
		MappingSensorsPage.click_btnAutoMap_Btn();
		MappingSensorsPage.sensorAutoMao_operation();
		ProgramLoggersPage = MappingSensorsPage.click_NextButton_withUnmappedSensors();
		Thread.sleep(2000);
		QualificationPage = ProgramLoggersPage.click_nextbtn(FPath2);
		
		QualificationPage.waitForStopQualBtnEabled();
		Thread.sleep(1000);
		int TimeInput = Integer.parseInt(StudyTimeInMinutes);
		TimeUnit.MINUTES.sleep(TimeInput);
		QualificationPage.click_Stop_qualbtn();
		UserLoginPopup(UID, PW);
		ReadLoggersPage = QualificationPage.handle_lgrStatusPopup_QualSTop(FPath2);
		Thread.sleep(10000);
		ReadLoggersPage.click_SaveSTudybtn(FPath2);
//		ReadLoggersPage.click_saveBtn(FPath2); 
		UserLoginPopup(UID, PW);

		MainHubPage = ReadLoggersPage.click_okAndEnterComment(StudySaveComment, UID, PW, FPath2);

		LoginPage = MainHubPage.UserSignOut();
		tu.Copy_FolderFromOneDirectoryToANother(path2, FPath2);
		LoginPage.ClickCancelBtn();  
	}  
	
	@Test(priority = 4, dataProvider = "QUAL005", dataProviderClass = QualificationUtility.class, 
			description = "Qualification process flow")
	public void QUAL005(String RunNo,String UID,String  PW, String Aname, String Sname, String BSIP, String SetupSOP, 
			String StartQual_Hours, String StartQual_Min, String StartQual_Sec, String StudyTimeInMinutes, String StudySaveComment) throws InterruptedException, IOException, AWTException {

		extentTest = extent.startTest(RunNo);
		//SoftAssert sa = new SoftAssert();

		//Deleting/CLearing the log files present in the C-Drive comlog folder
		String path1 = "C:\\DataFiles\\COMMLog";
		tu.DeleteFiles(path1);
		//Deleting/Clearing the log files present in the App DataFiles folder

		String path2 = "C:\\Program Files (x86)\\Kaye\\Kaye AVS Service\\DataFiles\\Logs";
		tu.DeleteFiles(path2);

		String FPath2 = System.getProperty("user.home") + "\\Documents"+"\\" +RunNo+"-"+Aname+"_"+Sname+"_"+tu.get_CurrentDateandTimeStamp2("ddMMyyyy-HHmmss");
		//System.out.println(Path);
		tu.create_Folder(FPath2);

		MainHubPage = LoginPage.Login(UID, PW);

		assetHubPage = MainHubPage.Click_AssetTile2();
		assetDetailsPage2 = assetHubPage.click_Asset(Aname);
		Thread.sleep(2000);
		assetDetailsPage2.Click_SetupName(Sname);
		Thread.sleep(1000);
		assetDetailsPage2.click_InitiateQualBtn();
		SelectBaseStationPage = assetDetailsPage2.Enter_SOP(SetupSOP, StartQual_Hours, StartQual_Min, StartQual_Sec);
		Thread.sleep(20000);
		SelectBaseStationPage.Enter_BS_IPAddress(BSIP);
		Thread.sleep(2000);
		SelectBaseStationPage.Enter_Add_btn();
		Thread.sleep(8000);
		SelectBaseStationPage.click_BaseStation(BSIP);
		Thread.sleep(2000); 
		SelectLoggersPage = SelectBaseStationPage.Click_ConnectBtn();   
		Thread.sleep(3000);
		//Conduct Force Idle Operation
		SelectLoggersPage.click_SelectAllLoggers_Btn();
		Thread.sleep(2000);
		SelectLoggersPage.click_ForceIdle_Btn();
		SelectLoggersPage.click_SelectAllLoggers_Btn();
		tu.getScreenshot(driver, "Loggers_count");
		SelectLoggersPage.clickNext_MappingSensorBtn();

		try {
			SelectLoggersPage.click_AddEqp(FPath2);
			SelectLoggersPage.click_YesTo_BatteryAlert(FPath2);
		} catch (Exception e) {
			System.out.println("No Equipment addition alert message displayed");
		}

		MappingSensorsPage = SelectLoggersPage.lgrStatusPopup_wait();  
		Thread.sleep(3000);
		MappingSensorsPage.click_btnAutoMap_Btn();
		MappingSensorsPage.sensorAutoMao_operation();
		ProgramLoggersPage = MappingSensorsPage.click_NextButton_withUnmappedSensors();
		Thread.sleep(2000);
		QualificationPage = ProgramLoggersPage.click_nextbtn(FPath2);
		QualificationPage.waitForStopQualBtnEabled();
		Thread.sleep(1000);
	//	QualificationPage.waitForDisplayMsgVisible();
		TimeUnit.MINUTES.sleep(5);
		ReadLoggersPage = QualificationPage.handle_lgrStatusPopup_QualSTop(FPath2);
		Thread.sleep(10000);
		ReadLoggersPage.click_SaveSTudybtn(FPath2); 
//		ReadLoggersPage.click_saveBtn(FPath2); 
		UserLoginPopup(UID, PW);
		MainHubPage = ReadLoggersPage.click_okAndEnterComment(StudySaveComment, UID, PW, FPath2);

		LoginPage = MainHubPage.UserSignOut();
		tu.Copy_FolderFromOneDirectoryToANother(path2, FPath2);
		LoginPage.ClickCancelBtn();  
	}
}
