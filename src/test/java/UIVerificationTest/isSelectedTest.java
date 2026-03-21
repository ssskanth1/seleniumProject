package UIVerificationTest;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.annotations.Test;

public class isSelectedTest {
	
	WebDriver driver;


	@Test (priority=0)
	public void applaunchtest() {
		//launch an app - a browser and a url
		//chrome
		driver = new ChromeDriver();
		driver.get("https://the-internet.herokuapp.com/checkboxes");
		driver.manage().window().maximize();
}
@Test (priority=1)
	public void testcase() {	
	
	 // Locate checkboxes individually
    WebElement checkbox1 = driver.findElement(
            By.xpath("(//input[@type='checkbox'])[1]"));

    WebElement checkbox2 = driver.findElement(
            By.xpath("(//input[@type='checkbox'])[2]"));

    // Verify default selection state
    boolean checkbox1Before = checkbox1.isSelected();
    boolean checkbox2Before = checkbox2.isSelected();

    System.out.println("Checkbox 1 before click = " + checkbox1Before);
    System.out.println("Checkbox 2 before click = " + checkbox2Before);

    // Select checkbox1 if not selected
    if (!checkbox1.isSelected()) {
        checkbox1.click();
    }

    // Verify checkbox1 after click
    boolean checkbox1After = checkbox1.isSelected();
    System.out.println("Checkbox 1 after click = " + checkbox1After);

 //   WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(30));
}
		
	
//@Test(priority=2)	 
//	public void closebrowser() {
//		driver.quit();
//	}

}
