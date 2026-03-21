package UIVerificationTest;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

public class DragAndDropTest {

	WebDriver driver;

    @BeforeTest
    public void setup() {
        driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.get("https://the-internet.herokuapp.com/drag_and_drop");
    }
    @Test
    public void dragDropTest() throws InterruptedException {
    	
    	WebElement source = driver.findElement(By.xpath("//div[@id='column-a']"));
    	WebElement target = driver.findElement(By.xpath("//div[@id='column-b']"));
    	Actions actions = new Actions(driver);
    	actions.dragAndDrop(source, target).perform();
    	Thread.sleep(5000);

    }
    
    @AfterTest
    public void tearDown() {
        driver.quit();
    }

}
