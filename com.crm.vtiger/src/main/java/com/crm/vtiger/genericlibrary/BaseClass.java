package com.crm.vtiger.genericlibrary;
import java.io.IOException;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Reporter;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.AfterSuite;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.BeforeSuite;
import org.testng.annotations.BeforeTest;

import com.crm.vtiger.ObjectRepository.HomePage;
import com.crm.vtiger.ObjectRepository.LoginPage;


public class BaseClass {
	public static WebDriver driver;
	FileUtils f = new FileUtils();// create object of the class to access property file
	 SeleniumUtility sutil=new SeleniumUtility();// By creating the object we can call the method
	
	@BeforeSuite         // connect database
	public void  databaseConnected() {
		Reporter.log("database connected successfully",true);
	}
	
	@BeforeTest          // before launching browser
	public void  launchBrowser() throws IOException{	
        driver = new ChromeDriver();
        
//		// By creating the object we can call the method
//        SeleniumUtility sutil=new SeleniumUtility();
        sutil.maximizeBrowser(driver);
        sutil.implicitwait(driver);
		
//		// create object of the class to access property file
//		FileUtils f = new FileUtils();
		
		String URL = f.readDataFromProperty("url");
		sutil.navigateToUrl(driver, URL);
		Reporter.log("Browser launched successfully",true);
	}
	
	@BeforeMethod
	public void loginToVtiger() throws IOException {
		LoginPage lp=new LoginPage(driver);
		String un = f.readDataFromProperty("username");
		String pw = f.readDataFromProperty("password");
		lp.login(driver, un, pw);
		
		Reporter.log("login successfully..",true);
	}
	
	@AfterMethod
	public void logoutFromVtiger() {
		HomePage hp =new HomePage(driver);
		hp.logout(driver);
	    
	    Reporter.log("logged out successfully",true);
	}
	
	@AfterTest
	public void  closeBrower() {
	     sutil.closeBrowser(driver);
		Reporter.log("browser closed successfully",true);
	}
	
	@AfterSuite
	public void  disconnectTodatabase() {
		Reporter.log("database disconnected",true);
	}
	
  	
}