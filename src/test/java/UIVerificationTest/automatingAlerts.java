package UIVerificationTest;

import java.util.List;

import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;
import org.testng.Assert;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

public class automatingAlerts {

	
	WebDriver driver;

    @BeforeTest
    public void setup() {
        driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.get("https://the-internet.herokuapp.com/javascript_alerts");
    }

    @Test(priority = 1)
    public void handleJSAlertTest() {
        driver.findElement(By.xpath("//button[text()='Click for JS Alert']")).click();
        Alert alert = driver.switchTo().alert();
        alert.accept();
        //use assertion code
        String defaultvalue = driver.findElement(By.id("result")).getText();
        Assert.assertEquals(defaultvalue, "You successfully clicked an alert");   
	    
    }
     
    
  /*  
    @Test(priority = 2)
    public void handleConfirmationAlertTest() {
        driver.findElement(By.xpath("//button[text()='Click for JS Confirm']")).click();
        Alert alert = driver.switchTo().alert();
        alert.dismiss();
        //use assertion code
    }
    
    @Test(priority = 3)
    public void handleJSPromptAlertTest() {
        driver.findElement(By.xpath("//button[text()='Click for JS Prompt']")).click();
        Alert alert = driver.switchTo().alert();
        alert.sendKeys("ajay");
        alert.accept();
        //use assertion code
    }  
*/
//    @AfterTest
//    public void tearDown() {
//        driver.quit();
//    }
}
