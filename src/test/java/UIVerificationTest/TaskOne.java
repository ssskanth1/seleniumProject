package UIVerificationTest;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

public class TaskOne {

WebDriver driver;
	
	@Test (priority=0)
		public void applaunch() {
			driver = new ChromeDriver();
			driver.get("https://opensource-demo.orangehrmlive.com/");
			driver.manage().window().maximize();
	}
	@Test (priority=1)
		public void Loginandverifydashboard() throws InterruptedException {	
		
		Thread.sleep(5000);
		String actualtitle = driver.getTitle();
		Assert.assertEquals(actualtitle, "OrangeHRM");
		
//	    Assert.assertFalse(driver.getPageSource().contains("404") 
//				|| driver.getPageSource().contains("500"), "MESSAGE");
//		Assert.assertFalse(
//			    driver.findElements(By.xpath("//*[contains(text(),'404')]")).size() > 0
//			    || driver.findElements(By.xpath("//*[contains(text(),'500')]")).size() > 0,
//			    "error"
//			);

		
		Assert.assertTrue(
				driver.findElement(By.name("username")).getAttribute("placeholder").equals("Username")
				&& driver.findElement(By.name("password")).getAttribute("placeholder").equals("Password"),
				"message");
		
		driver.findElement(By.name("username")).sendKeys("Admin");
		driver.findElement(By.name("password")).sendKeys("admin123");
		driver.findElement(By.xpath("//button[@type='submit']")).click();
		Thread.sleep(5000);
		Assert.assertTrue(driver.getCurrentUrl().contains("dashboard"), "user logged in");
			
		}
	
	
	@Test (priority=2)
	public void navigateToAdminModule() throws InterruptedException {	
		Thread.sleep(3000); 
		driver.findElement(By.xpath("//button[text()='Admin']")).click();
		Thread.sleep(3000); 
		Assert.assertTrue(driver.getCurrentUrl().contains("admin"), "Admin module not opened");
		
	}
	
	@Test(priority=3)	 
		public void addNewAdminUser() throws InterruptedException {
				// Add button
				driver.findElement(By.xpath("//button[text()='Add']")).click();
				Thread.sleep(3000);

				// User Role dropdown
				driver.findElement(By.xpath("(//div[contains(@class,'oxd-select-text')])[1]")).click();
				Thread.sleep(1000);
				driver.findElement(By.xpath("//div[@role='listbox']//span[normalize-space()='Admin']")).click();

				// Employee name
				driver.findElement(By.xpath("//input[@placeholder='Type for hints...']")).sendKeys("Paul");
				Thread.sleep(3000);
				driver.findElement(By.xpath("//span[text()='Rahul']")).click();

				// Status dropdown
				driver.findElement(By.xpath("(//div[contains(@class,'oxd-select-text')])[2]")).click();
				Thread.sleep(1000);
				driver.findElement(By.xpath("//div[@role='listbox']//span[normalize-space()='Enabled']")).click();

				// Username
				driver.findElement(By.xpath("(//input[@class='oxd-input oxd-input--active'])[2]"))
						.sendKeys("testadmin01");

				// Password
				driver.findElement(By.xpath("(//input[@type='password'])[1]"))
						.sendKeys("Admin@123");

				// Confirm password
				driver.findElement(By.xpath("(//input[@type='password'])[2]"))
						.sendKeys("Admin@123");

				// Save
				driver.findElement(By.xpath("//button[@type='submit']")).click();
				Thread.sleep(5000);

				Assert.assertTrue(driver.getPageSource().contains("testadmin01"), "User not created");
			
		}
	
	@Test(priority = 4)
	public void verifyCreatedUser() throws InterruptedException
	{
		driver.findElement(By.xpath("(//input[@class='oxd-input oxd-input--active'])[1]"))
		.sendKeys("testadmin01");

		driver.findElement(By.xpath("//button[@type='submit']")).click();
		Thread.sleep(3000);

		Assert.assertTrue(driver.getPageSource().contains("testadmin01"), "User not found");

	}
	@Test(priority = 5)
	public void logoutApplication() throws InterruptedException
	{
		driver.findElement(By.xpath("//span[@class='oxd-userdropdown-tab']")).click();
		Thread.sleep(2000);
		driver.findElement(By.xpath("//a[text()='Logout']")).click();
		Thread.sleep(3000);

		Assert.assertTrue(driver.getCurrentUrl().contains("login"), "Logout failed");
	
	}
	
	@Test(priority = 6)
	public void tearDown() {
		//driver.quit();
	}
}
