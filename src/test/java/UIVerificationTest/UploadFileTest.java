package UIVerificationTest;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

public class UploadFileTest {

	WebDriver driver;

    @BeforeTest
    public void setup() {
        driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.get("https://the-internet.herokuapp.com/upload\r\n");
    }
    @Test
    public void UploadFile() throws InterruptedException {
    	
    	WebElement filepath = driver.findElement(By.id("file-upload"));
    	filepath.sendKeys("\\Users\\sreek\\Documents\\image_0.jpg");
    	//in windows filepath.sendKeys("\\Users\\sundar\\Documents\\sampleimage.png");
    	
    	driver.findElement(By.id("file-submit")).click();
    	//after clicking upload verify file uploaded message is present and file name is validated
    	
    	WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
    	WebElement successmsg = wait.until(ExpectedConditions.visibilityOfElementLocated(By.tagName("h3")));
    	Assert.assertEquals(successmsg.getText(), "File Uploaded!");
    	
    	WebElement filename = wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("uploaded-files")));
    	Assert.assertEquals(filename.getText(), "sampleimage.png");


    }
    
    @AfterTest
    public void tearDown() {
        driver.quit();
    }

}
