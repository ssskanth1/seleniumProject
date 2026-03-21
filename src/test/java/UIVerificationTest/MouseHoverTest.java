package UIVerificationTest;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

public class MouseHoverTest {

	WebDriver driver;

    @BeforeTest
    public void setup() {
        driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.get("https://the-internet.herokuapp.com/hovers");
    }
    @Test
    public void hoverAndClick() throws InterruptedException {
    	
    	WebElement img = driver.findElement(By.xpath("(//div[@class='figure'])[1]"));
    	WebElement imglink = driver.findElement(By.xpath("(//*[contains(text(),'View profile')])[1]"));
    	Actions actions = new Actions(driver);
    	Thread.sleep(5000);
    	imglink.click();
        
    }
    
    @AfterTest
    public void tearDown() {
        driver.quit();
    }

}
