package collectionUsage;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class elementPresentinDOMTest {
	public static void main(String[] args) {
        WebDriver driver = new ChromeDriver();
        driver.get("https://the-internet.herokuapp.com/");
        
        // verify element present in DOM..
        List<WebElement> links = driver.findElements(By.linkText("Elemental Selenium"));
        
        if (links.size() > 0) {
            System.out.println("Element present in DOM");
        } else {
            System.out.println("Element NOT present in DOM");
        }
        
        driver.quit();
    }

}
