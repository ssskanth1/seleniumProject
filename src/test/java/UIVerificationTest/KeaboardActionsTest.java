package UIVerificationTest;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;
import org.testng.Assert;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

public class KeaboardActionsTest {

	WebDriver driver;

    @BeforeTest
    public void setup() {
        driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.get("https://the-internet.herokuapp.com/key_presses");
    }
    @Test
    public void multipleactionsTest() throws InterruptedException {
    	
    	Actions action = new Actions(driver);
    	//we have to press shift key
    	action.keyDown(Keys.SHIFT)//press shift key no release
    	.sendKeys("a")// ente a value
    	.keyUp(Keys.SHIFT)//release shift button
    	.build().perform();//execute the code
    	
    	WebElement result = driver.findElement(By.id("result"));
    	String testresult = result.getText();
    	System.out.println(testresult);
    	Assert.assertEquals(testresult.contains("A"), true);
        
    }
    
    @AfterTest
    public void tearDown() {
        driver.quit();
    }

}
