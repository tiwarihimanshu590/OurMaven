package com.ourmaven.generic;

import java.io.IOException;
import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.AfterClass;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeMethod;

import com.ourmaven.pom.LoginPage;
import com.ourmaven.pom.HomePage;

public class BaseClass {
	
	public static WebDriver driver;
	@BeforeClass
	public static void openBrowser() 
	{
		driver=new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));
	}
	
	@AfterClass
	public void closeBrowser()
	{
		driver.quit();
	}
	
	@BeforeMethod
	public void login() throws IOException
	{
		FileLib fl= new FileLib();
		String url = fl.getPropertyData("url");
		String un = fl.getPropertyData("username");
		String pw = fl.getPropertyData("password");
		
		driver.get(url);
		LoginPage l = new LoginPage(driver);
		l.setLogin(un, pw);
	}
	
	@AfterMethod
	public void logout() 
	{
		HomePage h=new HomePage(driver);
		h.setLogOut();
	}

}
