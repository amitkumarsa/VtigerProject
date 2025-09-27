package com.crm.vtiger.Organization;

import java.io.IOException;

import org.apache.poi.EncryptedDocumentException;
import org.testng.Assert;
import org.testng.annotations.Listeners;
import org.testng.annotations.Test;

import com.crm.vtiger.ObjectRepository.HomePage;
import com.crm.vtiger.ObjectRepository.OrganizationPage;
import com.crm.vtiger.genericlibrary.BaseClass;
import com.crm.vtiger.genericlibrary.FileUtils;
import com.crm.vtiger.genericlibrary.JavaUtility;
import com.crm.vtiger.genericlibrary.ListenerImplementation;
@Listeners(ListenerImplementation.class)
public class CreateOrganizationTest extends BaseClass {
	
	@Test
	public void createOrg() throws EncryptedDocumentException, IOException {
		HomePage hp=new HomePage(driver);
		hp.clickonOrganization(driver);
		OrganizationPage op=new OrganizationPage(driver);
		FileUtils f=new FileUtils();
		JavaUtility jutil = new JavaUtility();
		int ran = jutil.getRandom(25);
		String name= f.readDataFromExceel("Sheet1", 1, 1);
		op.createorg(driver, name+" "+ran, "Engineering");
	}
	
	@Test
	public void intentionalFail() {
		Assert.fail();
	}
}