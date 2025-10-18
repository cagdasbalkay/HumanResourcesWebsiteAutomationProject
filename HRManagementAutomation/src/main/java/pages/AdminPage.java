package pages;

import java.time.Duration;
import java.util.ArrayList;
import java.util.List;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import utils.GenerateRandomUserInfos;

public class AdminPage {
    private WebDriver driver;

    public AdminPage(WebDriver driver) {
        this.driver = driver;
    }

    private By usernameTextBox = By.xpath("//*[@id=\"app\"]/div[1]/div[2]/div[2]/div/div[1]/div[2]/form/div[1]/div/div[1]/div/div[2]/input");
    private By adminListItem = By.xpath("//*[@id=\"app\"]/div[1]/div[1]/aside/nav/div[2]/ul/li[1]");
    private By searchButton = By.xpath("//*[@id=\"app\"]/div[1]/div[2]/div[2]/div/div[1]/div[2]/form/div[2]/button[2]");
    private By userRoleDropdown = By.xpath("//*[@id=\"app\"]/div[1]/div[2]/div[2]/div/div[1]/div[2]/form/div[1]/div/div[2]/div/div[2]/div/div");
    private By employeeNameTextBox = By.xpath("//*[@id=\"app\"]/div[1]/div[2]/div[2]/div/div[1]/div[2]/form/div[1]/div/div[3]/div/div[2]/div/div/input");
    private By statusDropdown = By.xpath("//*[@id=\"app\"]/div[1]/div[2]/div[2]/div/div[1]/div[2]/form/div[1]/div/div[4]/div/div[2]/div/div");
    private By resetButton = By.xpath("//*[@id=\"app\"]/div[1]/div[2]/div[2]/div/div[1]/div[2]/form/div[2]/button[1]");
    private By addButton = By.xpath("//*[@id=\"app\"]/div[1]/div[2]/div[2]/div/div[2]/div[1]/button");
    
    private By userRoleDropdownAdd = By.xpath("//*[@id=\"app\"]/div[1]/div[2]/div[2]/div/div/form/div[1]/div/div[1]/div/div[2]/div/div/div[1]");
    private By employeeNameTextboxAdd = By.xpath("//*[@id=\"app\"]/div[1]/div[2]/div[2]/div/div/form/div[1]/div/div[2]/div/div[2]/div/div/input");
    private By statusDropdownAdd = By.xpath("//*[@id=\"app\"]/div[1]/div[2]/div[2]/div/div/form/div[1]/div/div[3]/div/div[2]/div/div/div[1]");
    private By usernameTextboxAdd = By.xpath("//*[@id=\"app\"]/div[1]/div[2]/div[2]/div/div/form/div[1]/div/div[4]/div/div[2]/input");
    private By passwordFieldAdd = By.xpath("//*[@id=\"app\"]/div[1]/div[2]/div[2]/div/div/form/div[2]/div/div[1]/div/div[2]/input");
    private By confirmPasswordFieldAdd = By.xpath("//*[@id=\"app\"]/div[1]/div[2]/div[2]/div/div/form/div[2]/div/div[2]/div/div[2]/input");
    private By saveButtonAdd = By.xpath("//*[@id=\"app\"]/div[1]/div[2]/div[2]/div/div/form/div[3]/button[2]");
    
    
    
    public void searchBasedOnUsername(String username) throws InterruptedException {
    	clickAdminListItem();
        driver.findElement(usernameTextBox).sendKeys(username);
        
    	clickSearchButton();
		Thread.sleep(2000);
    }
    
    public void searchBasedOnUserRole(String userRole) throws InterruptedException
    {
    	clickAdminListItem();
    	driver.findElement(userRoleDropdown).click();
    	
    	WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(5));
        List<WebElement> options = wait.until(
        	    ExpectedConditions.visibilityOfAllElementsLocatedBy(By.cssSelector(".oxd-select-option")));
        	    for (WebElement option : options) {
        	        if (option.getText().trim().equals(userRole)) {
        	            option.click();
        	            break;
        	        }
        	    }
        	    
        	   driver.findElement(searchButton).click();
        	   Thread.sleep(2000);
    }
    
    public void searchBasedOnEmployeeName(String text) throws InterruptedException
    {
    	clickAdminListItem();
    	driver.findElement(employeeNameTextBox).sendKeys(text);
    	  WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(5));
    	    WebElement firstOption = wait.until(
    	        ExpectedConditions.visibilityOfElementLocated(By.xpath("(//div[@role='option'])[1]"))
    	    );
    	    
    	    firstOption.click();
    	    
    	    Thread.sleep(2000);
    	    
    	    driver.findElement(searchButton).click();
    	
    	
    	
    }
    
    public void searchBasedOnStatus(String status) throws InterruptedException
    {
    	clickAdminListItem();
        Thread.sleep(2000);

        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(5));

       
        WebElement dropdown = wait.until(ExpectedConditions.elementToBeClickable(statusDropdown));
        dropdown.click();

        Actions actions = new Actions(driver);
        actions.moveToElement(dropdown).click().perform();
        Thread.sleep(500);

        
        if (status.equalsIgnoreCase("Enabled")) {
            actions.sendKeys(Keys.ARROW_DOWN).sendKeys(Keys.ARROW_DOWN).sendKeys(Keys.ENTER).perform();
        } else if (status.equalsIgnoreCase("Disabled")) {
            actions.sendKeys(Keys.ARROW_DOWN).sendKeys(Keys.ARROW_DOWN).sendKeys(Keys.ARROW_DOWN).sendKeys(Keys.ENTER).perform();
        } else {
            // default olarak "-- Select --"
            actions.sendKeys(Keys.HOME).sendKeys(Keys.ENTER).perform();
        }

        Thread.sleep(1500);
        driver.findElement(searchButton).click();
        Thread.sleep(1500);
    
    }
    
    public void resetSearchCriterias() throws InterruptedException
    {
    	clickAdminListItem();
    	Thread.sleep(2000);
    	driver.findElement(usernameTextBox).sendKeys("");
    	driver.findElement(userRoleDropdown).click();
    	WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(5));
        List<WebElement> options = wait.until(
        	    ExpectedConditions.visibilityOfAllElementsLocatedBy(By.cssSelector(".oxd-select-option")));
        	    for (WebElement option : options) {
        	        if (option.getText().trim().equals("-- Select --")) {
        	            option.click();
        	            break;
        	        }
        	    }
    	driver.findElement(employeeNameTextBox).sendKeys("");
    	
    	
    	
    	
    	WebElement dropDown = wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//*[@id=\"app\"]/div[1]/div[2]/div[2]/div/div[1]/div[2]/form/div[1]/div/div[4]/div/div[2]/div/div")));
    	dropDown.click();
    	
    	Actions action = new Actions(driver);
    	action.moveToElement(dropDown).click().perform();
    	Thread.sleep(2000);
    	
    	 action.sendKeys(Keys.HOME).sendKeys(Keys.ENTER).perform();
    	
    	
    	driver.findElement(resetButton).click();
    	
    }

    public void clickAdminListItem() throws InterruptedException {
        driver.findElement(adminListItem).click();
        
    }

    public void clickSearchButton() {
        driver.findElement(searchButton).click();
    }
    
    public void addUser(String userRole,String employeeName,String status,String username,String password,String confirmPassword) throws InterruptedException
    {
    	//Userrole dropdown'u dolduruyoruz.
    	driver.findElement(adminListItem).click();
    	Thread.sleep(2000);
    	driver.findElement(addButton).click();
    	WebDriverWait wait = new WebDriverWait(driver,Duration.ofSeconds(5));
    	WebElement roleDropdown = wait.until(ExpectedConditions.elementToBeClickable(userRoleDropdownAdd));
    	roleDropdown.click();
    	
    	Actions action = new Actions(driver);
    	action.moveToElement(roleDropdown);
    	
    	if (status.equalsIgnoreCase("Admin")) {
            action.sendKeys(Keys.ARROW_DOWN).sendKeys(Keys.ARROW_DOWN).sendKeys(Keys.ENTER).perform();
        } else if (status.equalsIgnoreCase("ESS")) {
            action.sendKeys(Keys.ARROW_DOWN).sendKeys(Keys.ARROW_DOWN).sendKeys(Keys.ARROW_DOWN).sendKeys(Keys.ENTER).perform();
        } else {
            // default olarak "-- Select --"
            action.sendKeys(Keys.HOME).sendKeys(Keys.ENTER).perform();
        }

        Thread.sleep(1500);
        
        
        // employee name'i dolduruyoruz.
        driver.findElement(employeeNameTextboxAdd).sendKeys(employeeName);
        
        Thread.sleep(2000);
        
        //status dropdown'dan element seçtiriyoruz.
        WebElement statusDropdown = wait.until(ExpectedConditions.elementToBeClickable(statusDropdownAdd));
        statusDropdown.click();
        action.moveToElement(statusDropdown);
        
        if (status.equalsIgnoreCase("Enabled")) {
            action.sendKeys(Keys.ARROW_DOWN).sendKeys(Keys.ARROW_DOWN).sendKeys(Keys.ENTER).perform();
        } else if (status.equalsIgnoreCase("Disabled")) {
            action.sendKeys(Keys.ARROW_DOWN).sendKeys(Keys.ARROW_DOWN).sendKeys(Keys.ARROW_DOWN).sendKeys(Keys.ENTER).perform();
        } else {
            // default olarak "-- Select --"
            action.sendKeys(Keys.HOME).sendKeys(Keys.ENTER).perform();
        }
        
        // Username oluşturuyoruz.
        driver.findElement(usernameTextboxAdd).sendKeys(username);
        
        driver.findElement(passwordFieldAdd).sendKeys(password);
        
        driver.findElement(confirmPasswordFieldAdd).sendKeys(password);
        
        driver.findElement(saveButtonAdd).click();
        Thread.sleep(2000);
        
       
    }

    }

