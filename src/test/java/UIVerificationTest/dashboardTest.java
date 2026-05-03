package UIVerificationTest;

import java.util.List;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.testng.Assert;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import base.BaseTest;
import pageobjects.dashboardPage;
import utils.ExcelUtil;

import org.testng.annotations.Listeners;
import base.TestListener; //This line only tells Java compiler,This class exists, you can use it
@Listeners(TestListener.class) // Attach this Listener class to this test class, tells testng to execute it


public class dashboardTest extends BaseTest{
    //dashboardPage ds = new dashboardPage(driver);
	
	dashboardPage ds;
    @BeforeMethod
    public void initPageObjects() {
        ds = new dashboardPage(driver);  // driver is initialized in BaseTest.setup()
    }

    
    
    @Test(priority = 0)
    public void loginTest() {
        //test = extent.createTest("Sauce Labs Login Test");
        //log.info("Starting Sauce Labs Login Test");

        String username = ExcelUtil.getCellData("Sheet1", 1, 0);
        String password = ExcelUtil.getCellData("Sheet1", 1, 1);

        ds.enterUsername(username);
        ds.enterPassword(password);
        ds.clickLogin();

        Assert.assertEquals(driver.getTitle(), "Swag Labs");
        test.pass("Login successful");
    }

    @Test(priority = 1)
    public void verifyProductsAreDisplayedOnDashboard() {
        //test = extent.createTest("Verify Products Displayed");
        List<WebElement> products = driver.findElements(By.className("inventory_item"));
        Assert.assertTrue(products.size() > 0, "No products found");
        test.pass("Products are displayed: " + products.size());
    }

    @Test(priority = 2)
    public void verifyAddToCartUpdatesCartBadge() {
        //test = extent.createTest("Verify Cart Badge Update");
        ds.addSauceLabsProductToCart();
        Assert.assertEquals(ds.getCartBadgeCount(), "1");
        test.pass("Cart badge updated correctly");
    }

    @Test(priority = 3)
    public void verifyUserNavigatesToProductDetailsPage() {
       // test = extent.createTest("Verify Product Navigation");
        ds.navigateToProductDetails();
        Assert.assertTrue(driver.getCurrentUrl().contains("inventory-item"));
        test.pass("Navigated to product details page");
        driver.navigate().back();
    }

    @Test(priority = 4)
    public void verifyDashboardUIElementsVisibility() {
        //test = extent.createTest("Verify Dashboard UI Elements");
        Assert.assertTrue(ds.isLogoVisible());
        Assert.assertTrue(ds.isCartVisible());
        Assert.assertTrue(ds.isMenuVisible());
        test.pass("All UI elements are visible");
    }

    @Test(priority = 5)
    public void verifyLogoutLoginIsUnsuccessful() {
        //test = extent.createTest("Verify Logout Functionality");
        ds.logout();
        Assert.assertTrue(driver.findElement(By.id("login-button")).isDisplayed());
        test.pass("Logout successful");
    }
}