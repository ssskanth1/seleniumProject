package UIVerificationTest;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

public class crosswordWebsite {
	WebDriver driver;

    @BeforeClass
    public void applaunch() {
        driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.get("https://www.crossword.in/");
    }
    

    @Test(priority = 1, enabled = true, description = "Search for the text manifest")
    public void searchManifest() throws InterruptedException {

       // Thread.sleep(3000);
        
        WebElement searchBox = driver.findElement(By.id("search"));
        searchBox.sendKeys("manifest");
        searchBox.sendKeys(Keys.ENTER);

        Thread.sleep(5000);

        Assert.assertTrue(driver.getCurrentUrl().contains("search"), "Search failed");
    }
//    
//    @Test(priority = 2, description = "Click View More Button")
//    public void clickViewMore() throws InterruptedException {
//
//    	WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
//
//        // Wait until View More button is visible
//        WebElement viewMoreBtn = wait.until(ExpectedConditions.visibilityOfElementLocated(
//           By.xpath("//button[contains(text(),'View More')]")));
//
//        // Assertion
//        Assert.assertTrue(viewMoreBtn.isDisplayed(), "View More button not visible");
//
//        // Click
//        viewMoreBtn.click();
//
//        System.out.println("Clicked View More");
//        
//    }
    
    @Test(priority = 2, description = "Sort results Low to High")
    public void sortLowToHigh() {

        // Click sort dropdown (use single class only)
        driver.findElement(By.className("wizzy-common-select-options")).click();

        // Click Low to High option
        driver.findElement(By.xpath("//div[normalize-space()='Price: Low to High']")).click();

        System.out.println("Sorting applied");

        // Assertion: verify products are displayed
        Assert.assertTrue(
            driver.findElements(By.className("product-item")).size() > 0,
            "Products not displayed after sorting"
        );
    }
    
    @AfterClass
    public void tearDown() {
        driver.quit();
    }
    
}
