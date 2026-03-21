package tests;

import org.testng.Assert;
import org.testng.annotations.Test;

import base.BaseTest;
import utils.ExcelUtil;
import pages.LoginPage;

public class SauceLabsLoginTest extends BaseTest {

    @Test
    public void loginTest() {
        test = extent.createTest("Sauce Labs Login Test");
        log.info("Starting Sauce Labs Login Test");

        // Read username & password from Excel
        String username = ExcelUtil.getCellData("Sheet1", 1, 0);
        String password = ExcelUtil.getCellData("Sheet1", 1, 1);

        // Use Page Object for login
        LoginPage login = new LoginPage(driver);
        log.info("Entering username");
        login.enterUsername(username);
        log.info("Entering password");
        login.enterPassword(password);
        log.info("Clicking login button");
        login.clickLogin();

        // Validation
        Assert.assertEquals(driver.getTitle(), "Swag Labs");
        test.pass("Login successful");
    }
}