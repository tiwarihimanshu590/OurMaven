package com.ourmaven.pom;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class TaskListPage {
	
	@FindBy(xpath="//div[text()='Add New']")
	private WebElement addNewBtn;	
	@FindBy(xpath="//div[text()='+ New Customer']")
	private WebElement addNewCustomerOption;	
	@FindBy(id="customerLightBox_nameField")
	private WebElement customerNameTbx;	
	@FindBy(id="customerLightBox_descriptionField")
	private WebElement customerDescriptionTbx;
	@FindBy(xpath="//button[contains(@id,'ext-gen')]")
	private WebElement selectCustomerDD;	
	@FindBy(xpath="//a[text()='Our Company']")
	private WebElement ourCompanyOption;	
	@FindBy(xpath="//span[text()='Create Customer']")
	private WebElement createCustomerBtn;	
	@FindBy(xpath="//div[@class='navigationLinks']/../div[2]")
	private WebElement actualCustomerCreated;	
	public TaskListPage(WebDriver driver) {
		PageFactory.initElements(driver, this);
	}

	public WebElement getAddNewBtn() {
		return addNewBtn;
	}
	public WebElement getAddNewCustomerOption() {
		return addNewCustomerOption;
	}
	public WebElement getCustomerNameTbx() {
		return customerNameTbx;
	}
	public WebElement getCustomerDescriptionTbx() {
		return customerDescriptionTbx;
	}
	public WebElement getSelectCustomerDD() {
		return selectCustomerDD;
	}
	public WebElement getOurCompanyOption() {
		return ourCompanyOption;
	}
	public WebElement getCreateCustomerBtn() {
		return createCustomerBtn;
	}

	public WebElement getActualCustomerCreated() {
		return actualCustomerCreated;
	}

}
