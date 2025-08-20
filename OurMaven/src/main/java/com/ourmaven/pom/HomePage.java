package com.ourmaven.pom;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class HomePage {
	
	@FindBy(xpath="//div[text()='TASKS']")
	private WebElement taskBtn;
	
	@FindBy(id="logoutLink")
	private WebElement logOut;
	
	public HomePage(WebDriver driver)
	{
		PageFactory.initElements(driver, this);
	}
	public void setLogOut() {
		logOut.click();
	}
	public void setTasksTab() {
		taskBtn.click();
	}
	

}
