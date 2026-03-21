package UIVerificationTest;

import java.time.Duration;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

public class isEnabledTest {

    WebDriver driver;

   
    @Test(priority=0)
    public void applaunchtest() {
    	driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.get("https://the-internet.herokuapp.com/dynamic_controls");
    }

    @Test(priority=1)
    public void testcase() {
        WebElement inputbox = driver.findElement(By.xpath("//form[@id='input-example']/input"));        
        WebElement enablebtn = driver.findElement(By.xpath("//form[@id='input-example']/button"));        

        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));

        boolean enablebtnbeforeclick = inputbox.isEnabled();
        System.out.println("Before clicking enable btn the state is=" + enablebtnbeforeclick);

        enablebtn.click();
        wait.until(ExpectedConditions.elementToBeClickable(inputbox));

        boolean enablebtnafterclick = inputbox.isEnabled();
        System.out.println("After clicking enable btn the state is=" + enablebtnafterclick);

        inputbox.sendKeys("Entervalues");
        
    }
    
    @Test(priority = 2)
    public void closeBrowser() {
        driver.quit();
    }

}
