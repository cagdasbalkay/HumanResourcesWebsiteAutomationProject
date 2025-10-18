package base;

import java.io.IOException;
import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;

import pages.LoginPage;
import utils.ReadData;

public class BaseTest {

	
	protected WebDriver driver;
	protected String userName;
    protected String password;
	
	@BeforeMethod
	public void setUp() throws Exception
	{
       

		
		String browserName = ReadData.readDataFromPropertiesFile(System.getProperty("user.dir")+ "\\src\\test\\resources\\properties\\baseTest.properties", "browser");
		
		if(browserName.equalsIgnoreCase("chrome"))
		{
			driver = new ChromeDriver();
			
		}
		
		else if(browserName.equalsIgnoreCase("firefox"))
		{
			driver = new FirefoxDriver();
		}
		
		else if(browserName.equalsIgnoreCase("edge"))
		{
			driver = new EdgeDriver();
		}
		
		else 
		{
			throw new Exception("You should define browser name on the baseTest.properties file");
		}
		
		String url = ReadData.readDataFromPropertiesFile(System.getProperty("user.dir")+ "\\src\\test\\resources\\properties\\baseTest.properties", "url");
		driver.get(url);
		driver.manage().window().maximize();
		
		
		driver.manage().timeouts().implicitlyWait(Duration.ofMinutes(20));

        userName = ReadData.readDataFromPropertiesFile(
                System.getProperty("user.dir") + "\\src\\test\\resources\\properties\\loginTest.properties",
                "username");

        password = ReadData.readDataFromPropertiesFile(
                System.getProperty("user.dir") + "\\src\\test\\resources\\properties\\loginTest.properties",
                "password");

        if (!this.getClass().getSimpleName().equals("LoginTest")) {
            doLogin();
        }
	}
	
	
	protected void doLogin() throws IOException {
	    LoginPage loginPage = new LoginPage(driver);

	    userName = ReadData.readDataFromPropertiesFile(
	            System.getProperty("user.dir") + "\\src\\test\\resources\\properties\\loginTest.properties",
	            "username");

	    password = ReadData.readDataFromPropertiesFile(
	            System.getProperty("user.dir") + "\\src\\test\\resources\\properties\\loginTest.properties",
	            "password");

	    loginPage.enterUserName(userName);
	    loginPage.enterPassword(password);
	    loginPage.clickLogin();
	}
	
	@AfterMethod
	public void tearDown()
	{
		driver.close();
	}
}
