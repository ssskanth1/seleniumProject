package collectionUsage;


import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

import java.util.ArrayList;
import java.util.List;
import java.util.Set;

public class windowHandlingTest {
    WebDriver driver;

    @BeforeTest
    public void setup() {
        driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.get("https://the-internet.herokuapp.com/windows");
    }

    @Test(priority = 1)
    public void windowhandling() {
        // Get parent window details or ID
        String parentWindow = driver.getWindowHandle();

        // Click the link to open a new window
        driver.findElement(By.linkText("Click Here")).click();

        // Get all window handles
        Set<String> windows = driver.getWindowHandles();

        // Convert Set to List for indexing
        List<String> windowList = new ArrayList<>(windows);

        // Loop through all windows
        for (int i = 0; i < windowList.size(); i++) {
            String window = windowList.get(i);

            // If it's not the parent, switch to child
            if (!window.equals(parentWindow)) {
                driver.switchTo().window(window);

                // Perform validation/assertion
                System.out.println(driver.findElement(By.tagName("h3")).getText());

                // Close child window
                driver.close();
            }
        }

        // Switch back to parent window
        driver.switchTo().window(parentWindow);
        System.out.println("Came back to main parent window");
    }

    @AfterTest
    public void tearDown() {
        driver.quit();
    }
}
//https://the-internet.herokuapp.com/windows