package tests;

import java.time.Duration;

import org.openqa.selenium.By;
import org.testng.Assert;
import org.testng.annotations.Test;
import org.testng.asserts.Assertion;

import base.BaseTest;
import pages.MenuSearchBarPage;

public class MenuSearchBarTest extends BaseTest {

	@Test
	public void testSearchBar() throws InterruptedException
	{
		
		String textToSearch = "Admin";
		MenuSearchBarPage menuSearchBarPage = new MenuSearchBarPage(driver);
		driver.manage().timeouts().implicitlyWait(Duration.ofMinutes(20));
		
		Thread.sleep(2000);
		menuSearchBarPage.typeToSearchBar(textToSearch);
		Thread.sleep(2000);
		
		//burada assertion ile çıkan sonuç ile yazdığımız sonucun aynı olup olmadığını test et

		String menuItem = driver.findElement(By.xpath("//*[@id=\"app\"]/div[1]/div[1]/aside/nav/div[2]/ul/li/a/span")).getText();
		Assert.assertEquals(textToSearch.toLowerCase(), menuItem.toLowerCase(),"No data found");
		}
}
