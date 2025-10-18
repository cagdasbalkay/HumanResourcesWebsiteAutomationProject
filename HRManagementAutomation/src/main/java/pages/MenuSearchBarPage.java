package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class MenuSearchBarPage {
	private WebDriver driver;
	
	public MenuSearchBarPage(WebDriver driver)
	{
		this.driver = driver;
	}
	
	private By searchBar = By.xpath("//*[@id=\"app\"]/div[1]/div[1]/aside/nav/div[2]/div/div/input");
	
	private By menuItem = By.xpath("//*[@id=\"app\"]/div[1]/div[1]/aside/nav/div[2]/ul/li/a/span");
	
	public void typeToSearchBar(String text)
	{
		driver.findElement(searchBar).sendKeys(text.toLowerCase());
	}
	
	
	
	
	
}
