package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;



public class LoginPage {
	
	private WebDriver driver;
	
	public LoginPage(WebDriver driver)
	{
		this.driver = driver;
	}

	private By userNameTextBox = By.cssSelector("input[name='username']");
	
	private By passwordTextBox = By.cssSelector("input[name ='password']");
	
	private By loginButton = By.xpath("//*[@id=\"app\"]/div[1]/div/div[1]/div/div[2]/div[2]/form/div[3]/button");
	
	private By usernameEmptyErrorMessage = By.xpath("//*[@id=\"app\"]/div[1]/div/div[1]/div/div[2]/div[2]/form/div[1]/div/span");
	
	
	
	public void enterUserName(String username)
	{
		driver.findElement(userNameTextBox).sendKeys(username);
	}
	
	public void enterPassword(String password)
	{
		driver.findElement(passwordTextBox).sendKeys(password);
	}
	
	public void clickLogin()
	{
		driver.findElement(loginButton).click();
	}
	
	public String getUsernameEmptyErrorMessage()
	{
		return driver.findElement(usernameEmptyErrorMessage).getText();
	}
	
	
}
