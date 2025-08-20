package com.ourmaven.testscript;

import java.io.IOException;
import java.time.Duration;

import org.apache.poi.EncryptedDocumentException;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.Reporter;
import org.testng.annotations.Listeners;
import org.testng.annotations.Test;
import com.ourmaven.generic.BaseClass;
import com.ourmaven.generic.FileLib;
import com.ourmaven.pom.HomePage;
import com.ourmaven.pom.TaskListPage;

@Listeners(com.ourmaven.generic.ListenerClass.class)
public class CustomerModule extends BaseClass {
	@Test
	public void createCustomer() throws EncryptedDocumentException, IOException {
		Reporter.log("createCustomer", true);
		FileLib f = new FileLib();
		String expectedCustomer = f.getExcelData("CreateCustomer", 1, 5);
		String customerDescription = f.getExcelData("CreateCustomer", 1, 6);
		HomePage h = new HomePage(driver);
		h.setTasksTab();
		TaskListPage t = new TaskListPage(driver);
		t.getAddNewBtn().click();
		t.getAddNewCustomerOption().click();
		t.getCustomerNameTbx().sendKeys(expectedCustomer);
		t.getCustomerDescriptionTbx().sendKeys(customerDescription);
		t.getSelectCustomerDD().click();
		t.getOurCompanyOption().click();
		t.getCreateCustomerBtn().click();
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
		wait.until(ExpectedConditions.textToBePresentInElement(t.getActualCustomerCreated(),expectedCustomer));
		String actualCustomer = t.getActualCustomerCreated().getText();
		Assert.assertEquals(actualCustomer, expectedCustomer);

	}

	@Test(enabled=false)
	public void modifyCustomer() {
		Reporter.log("modifyCustomer", true);	}

	@Test(enabled=false)
	public void deleteCustomer() {
		Reporter.log("deleteCustomer", true);	}
}
