package UIVerificationTest;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

public class IframeTest {
    WebDriver driver;

    @BeforeClass
    public void setUp() {
        driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.get("https://demoqa.com/frames"); // Example page with iframes
    }

    @Test(priority = 1)
    public void iframetestvalidation() {
        driver.switchTo().frame("frame1");
        String textofiframe1 = driver.findElement(By.id("sampleHeading")).getText();
        System.out.println("iframe1 text is: " + textofiframe1);

        driver.switchTo().defaultContent();

        driver.switchTo().frame("frame2");
        String textofiframe2 = driver.findElement(By.id("sampleHeading")).getText();
        System.out.println("iframe2 text is: " + textofiframe2);

        driver.switchTo().defaultContent();
    }

    @AfterClass
    public void tearDown() {
        driver.quit();
    }
}