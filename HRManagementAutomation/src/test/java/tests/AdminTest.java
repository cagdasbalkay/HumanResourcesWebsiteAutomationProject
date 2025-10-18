package tests;

import org.testng.annotations.Test;

import base.BaseTest;
import pages.AdminPage;
import utils.GenerateRandomUserInfos;
import utils.PasswordGenerator;

public class AdminTest extends BaseTest {
	
	@Test
	public void testSearchBasedOnUsername() throws InterruptedException
	{
		AdminPage adminPage = new AdminPage(driver);
		
		Thread.sleep(2000);
		adminPage.searchBasedOnUsername("Admin");
		Thread.sleep(2000);
	}
	
	@Test
	public void testSearchBasedOnUserRole() throws InterruptedException
	{
		AdminPage adminPage = new AdminPage(driver);

		Thread.sleep(2000);
		adminPage.searchBasedOnUserRole("Admin");
	}
	
	@Test
	public void testSearchBasedOnEmployeeName() throws InterruptedException
	{
		AdminPage adminPage = new AdminPage(driver);
		Thread.sleep(2000);
		adminPage.searchBasedOnEmployeeName("a");
		Thread.sleep(2000);
	}
	
	@Test
	public void testSearchBasedOnStatus() throws InterruptedException
	{
		AdminPage adminPage = new AdminPage(driver);
		adminPage.searchBasedOnStatus("Enabled");
		Thread.sleep(2000);
		
	}
	
	@Test
	public void testResetButton() throws InterruptedException
	{
		AdminPage adminPage = new AdminPage(driver);
		adminPage.resetSearchCriterias();
		Thread.sleep(2000);
	}
	
	@Test
	public void testAddUserWithAllValidDatas() throws InterruptedException
	{
		AdminPage adminPage = new AdminPage(driver);
		
		String password = PasswordGenerator.generateRandomPassword(8);
		adminPage.addUser("Admin", GenerateRandomUserInfos.generateRandomUserInfo("employee_"), "Enabled", GenerateRandomUserInfos.generateRandomUserInfo("user_"), password, password);
	}

}
