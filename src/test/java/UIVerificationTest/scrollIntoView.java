package UIVerificationTest;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;
import org.testng.Assert;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

public class scrollIntoView {

	WebDriver driver;

    @BeforeTest
    public void setup() {
        driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.get("https://www.selenium.dev/documentation/webdriver/");
    }
    @Test
    public void ScrollIntoViewTest() throws InterruptedException {
    	
    	JavascriptExecutor jse = (JavascriptExecutor) driver;
    	WebElement elementtobescrolled = driver.findElement(By.xpath("//a[contains(text(),'Browser interactions')]"));
    	jse.executeScript("arguments[0].scrollIntoView(true);",elementtobescrolled);
    	Thread.sleep(5000);
    	elementtobescrolled.click();
        
    }
    
//    @AfterTest
//    public void tearDown() {
//        driver.quit();
//    }

}
