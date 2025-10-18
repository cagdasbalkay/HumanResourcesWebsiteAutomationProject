package tests;

import java.io.IOException;
import java.time.Duration;

import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.Test;

import base.BaseTest;
import pages.LoginPage;
import utils.ReadData;

public class LoginTest extends BaseTest {
String userName = "", password = "";
	

	@Test
	public  void testValidLogin() throws IOException, InterruptedException
	{
		LoginPage loginPage = new LoginPage(driver);
		
		   driver.manage().timeouts().implicitlyWait(Duration.ofMinutes(20));
		   
		   
		   userName = ReadData.readDataFromPropertiesFile(System.getProperty("user.dir") + "\\src\\test\\resources\\properties\\loginTest.properties","username");
		   password = ReadData.readDataFromPropertiesFile(System.getProperty("user.dir") +"\\src\\test\\resources\\properties\\loginTest.properties", "password");
		   
		
		loginPage.enterUserName(userName);
		loginPage.enterPassword(password);
		
		
		loginPage.clickLogin();
		
		
		
	}
	
	@Test
	public void testLoginWhenUsernameIsEmpty() throws IOException, InterruptedException
	{
      password = ReadData.readDataFromPropertiesFile(System.getProperty("user.dir") +"\\src\\test\\resources\\properties\\loginTest.properties", "password");
    LoginPage loginPage = new LoginPage(driver);
		
    driver.manage().timeouts().implicitlyWait(Duration.ofMinutes(20));
		loginPage.enterUserName("");
		loginPage.enterPassword(password);
		
		
		loginPage.clickLogin();
		
		 String actualMessage = loginPage.getUsernameEmptyErrorMessage();
		    String expectedMessage = "Required"; 

		    Assert.assertEquals(actualMessage, expectedMessage, "Username boşken mesaj görünmüyor veya yanlış.");
		
		
	}
	
	
	@Test
	public void testLoginWhenPasswordIsEmpty() throws IOException
	{
		driver.manage().timeouts().implicitlyWait(Duration.ofMinutes(20));
		LoginPage loginPage = new LoginPage(driver);
		   userName = ReadData.readDataFromPropertiesFile(System.getProperty("user.dir") + "\\src\\test\\resources\\properties\\loginTest.properties","username");

		
		loginPage.enterUserName(userName);
		loginPage.enterPassword("");
		
		
		loginPage.clickLogin();
	}
}
