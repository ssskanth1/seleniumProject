package tests;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.Select;
import org.testng.Assert;
import org.testng.annotations.Test;

import base.BaseTest;
import utils.ExcelUtil;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class SortingTest extends BaseTest {

    @Test(priority = 1)
    public void loginTest() {
        test = extent.createTest("Sauce Labs Login Test1");
        log.info("Starting Sauce Labs Login Test");

        // Read username and password from Excel Utility
        String username = ExcelUtil.getCellData("Sheet1", 1, 0);
        String password = ExcelUtil.getCellData("Sheet1", 1, 1);

//        LoginPage login = new LoginPage(driver);
//        
//        log.info("Entering username: " + username);
//        login.enterUsername(username);
//        
//        log.info("Entering password");
//        login.enterPassword(password);
//        
//        log.info("Clicking login button");
//        login.clickLogin();
        
        driver.findElement(By.id("user-name")).sendKeys(username);
        driver.findElement(By.id("password")).sendKeys(password);
        driver.findElement(By.id("login-button")).click();

        // Validation
        Assert.assertEquals(driver.getTitle(), "Swag Labs");
        test.pass("Login successful");
        log.info("Login successful");
    }

    @Test(priority = 2, dependsOnMethods = "loginTest")
    public void verifySortByPriceLowToHigh() {
        test = extent.createTest("Verify Sort By Price Low to High");

        // Step 1: Select "Price (low to high)" from the dropdown
        WebElement dropdown = driver.findElement(By.className("product_sort_container"));
        Select select = new Select(dropdown);
        select.selectByVisibleText("Price (low to high)");

        // Step 2: Capture all price elements after sorting
        List<WebElement> priceElements = driver.findElements(By.className("inventory_item_price"));

        // Step 3: Parse String prices into Double and store in a list
        List<Double> actualPrices = new ArrayList<>();
        for (WebElement element : priceElements) {
            String priceText = element.getText().replace("$", "");
            double price = Double.parseDouble(priceText);
            actualPrices.add(price);
        }

        // Step 4: Create a copy of the list and sort it programmatically for comparison
        List<Double> expectedSortedPrices = new ArrayList<>(actualPrices);
        Collections.sort(expectedSortedPrices);

        // Step 5: Assert that the UI order matches the expected sorted order
        Assert.assertEquals(actualPrices, expectedSortedPrices, "Prices are NOT sorted low to high!");
        test.pass("Products sorted correctly (Low to High)");
        log.info("Price sorting verification passed.");
    }
}