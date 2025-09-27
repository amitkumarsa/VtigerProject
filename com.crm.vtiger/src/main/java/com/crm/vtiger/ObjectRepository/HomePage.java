package com.crm.vtiger.ObjectRepository;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import com.crm.vtiger.genericlibrary.SeleniumUtility;

public class HomePage {
	
	//declaration
	@FindBy(xpath="//img[@src='themes/softed/images/user.PNG']")
	private WebElement imgaddress;
	
	@FindBy(linkText ="Sign Out")
	private WebElement signout;
	
	@FindBy(linkText = "Organizations")
	private WebElement orgelement;
	
	@FindBy(linkText = "Contacts")
	private WebElement contactelement;
	
	@FindBy(linkText = "Opportunities")
	private WebElement Opportunitieselement;
	
	
	//Initialization
	public HomePage (WebDriver driver) {
		PageFactory.initElements(driver, this);
	}

	
	//Utilization
	public WebElement getImgaddress() {
		return imgaddress;
	}

	public WebElement getSignout() {
		return signout;
	}
	
	public WebElement getOrgelement() {
		return orgelement;
	}

	public WebElement getContactelement() {
		return contactelement;
	}

	public WebElement getOpportunitieselement() {
		return Opportunitieselement;
	}


	//Business logic
	public void logout (WebDriver driver) {
	    HomePage hp =new HomePage(driver);
		WebElement element = hp.getImgaddress();
		SeleniumUtility sutil=new SeleniumUtility();
		sutil.mouseHover(driver,element);
		hp.getSignout().click();			
	}

	public void clickonOrganization(WebDriver driver) {
		HomePage hp =new HomePage(driver);
		hp.getOrgelement().click();
	}
	
	
	
}