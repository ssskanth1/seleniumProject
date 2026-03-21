package UITest;
import BasePackage.BaseTest;   // 👈 THIS IS REQUIRED


import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.AfterClass;
import org.testng.annotations.Test;

public class loginTest extends BaseTest{

	//WebDriver driver;
	
	@Test(priority=0)
	public void verifyLoginPageTitle() throws InterruptedException {
		Thread.sleep(5000);
		String actualtitle = driver.getTitle();
		Assert.assertEquals(actualtitle, "OrangeHRM");
	}
	@Test(priority=1)
	public void verifyLoginPageSourceDoesNotContainError(){
		
		Assert.assertFalse(driver.getPageSource().contains("404") 
				|| driver.getPageSource().contains("500"), "MESSAGE");
	}
	
	@Test(priority=2)
	public void verifyLoginFieldPlaceholders(){
		
		Assert.assertTrue(
		driver.findElement(By.name("username")).getAttribute("placeholder").equals("Username")
		&& driver.findElement(By.name("password")).getAttribute("placeholder").equals("Password"),
		"message");
	}
	
	@Test(priority=3)
	public void verifyErrorMessageForInvalidLogin() throws InterruptedException{
		driver.findElement(By.name("username")).sendKeys("Adminwe4r");
		driver.findElement(By.name("password")).sendKeys("padsjids32");
		driver.findElement(By.xpath("//button[@type='submit']")).click();
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        WebElement errormessage = wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//p[text()='Invalid credentials']")));
        errormessage.isDisplayed();
	}

	@Test(priority=4)
	public void verifyPasswordFieldIsMasked(){
		String pwdmask = driver.findElement(By.name("password")).getAttribute("type");
		Assert.assertEquals(pwdmask, "password", "message");
	}
	
	@Test(priority=5)
	public void verifyLoginWithValidCredentials() throws InterruptedException{	
		driver.findElement(By.name("username")).sendKeys("Admin");
		driver.findElement(By.name("password")).sendKeys("admin123");
		driver.findElement(By.xpath("//button[@type='submit']")).click();
		Thread.sleep(5000);
		Assert.assertTrue(driver.getCurrentUrl().contains("dashboard"), "user logged in");
	}
	
//	@AfterClass
//	public void teardown()
//	{
//	driver.quit();	
//	}

}
