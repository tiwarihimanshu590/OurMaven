package com.ourmaven.pom;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class LoginPage {

	@FindBy(id="username")
	private WebElement unTbx;

	@FindBy(name="pwd")								//Declaration
	private WebElement pwTbx;

	@FindBy(xpath="//div[text()='Login ']")
	private WebElement lgBtn;

	public LoginPage(WebDriver driver)
	{
		PageFactory.initElements(driver, this);		//Initialization
	}

	public void setLogin(String un, String pw)
	{
		unTbx.sendKeys(un);
		pwTbx.sendKeys(pw);							//Utilization
		lgBtn.click();
	}
}

