package UIVerificationTest;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

public class scrollByPixels {
	WebDriver driver;

    @BeforeTest
    public void setup() {
        driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.get("https://www.selenium.dev/documentation/webdriver/");
    }
    @Test
    public void ScrollByPixelTest() throws InterruptedException {
    	
    	JavascriptExecutor jse = (JavascriptExecutor) driver;
    	jse.executeScript("window.scrollBy(0, 500)"); // scroll vertically downward
    	//jse.executeScript("window.scrollBy(500, 0)"); // scroll right
    	Thread.sleep(5000);
        
    }
    
    @AfterTest
    public void tearDown() {
        driver.quit();
    }

}
