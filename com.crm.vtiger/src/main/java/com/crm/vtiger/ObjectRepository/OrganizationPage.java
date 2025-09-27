package com.crm.vtiger.ObjectRepository;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import com.crm.vtiger.genericlibrary.SeleniumUtility;

public class OrganizationPage {
	
	//declaration
	@FindBy(xpath = "//img[@alt='Create Organization...']")
	private WebElement plusicon;
	
	@FindBy(name = "accountname")
	private WebElement accname;
	
	@FindBy(name = "industry")
	private WebElement industry;
	
	@FindBy(name = "accounttype")
	private WebElement acctype;
	
	@FindBy(name = "assigntype")
	private WebElement assigntype;
	
	@FindBy(name = "button")
	private WebElement savebtn;
	
	@FindBy(name = "//input[@value='  Cancel  ']")
	private WebElement cancelbtn;
	
	
	//Initialization
	public OrganizationPage (WebDriver driver) {
		PageFactory.initElements(driver, this);
	}


	//Utilization
	public WebElement getPlusicon() {
		return plusicon;
	}


	public WebElement getAccname() {
		return accname;
	}


	public WebElement getIndustry() {
		return industry;
	}


	public WebElement getAcctype() {
		return acctype;
	}


	public WebElement getAssigntype() {
		return assigntype;
	}


	public WebElement getSavebtn() {
		return savebtn;
	}


	public WebElement getCancelbtn() {
		return cancelbtn;
	}
	
	//Business logic
	public void createorg(WebDriver driver, String name, String value) {
		OrganizationPage op=new OrganizationPage(driver);
		op.getPlusicon().click();
		op.getAccname().sendKeys(name);
		WebElement address1 = op.getIndustry();
		SeleniumUtility sutil=new SeleniumUtility();
		sutil.selectOptionByValue(address1, value);
	}
	
}