package pageobjects;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class dashboardPage {
    WebDriver driver;

    public dashboardPage(WebDriver driver) {
        this.driver = driver;
    }

    // Locators
    By username = By.id("user-name");
    By password = By.id("password");
    By loginBtn = By.id("login-button");
    By addToCart = By.id("add-to-cart-sauce-labs-backpack");
    By cartBadge = By.className("shopping_cart_badge");
    By productName = By.className("inventory_item_name");
    By appLogo = By.className("app_logo");
    By cartLink = By.className("shopping_cart_link");
    By menuBtn = By.id("react-burger-menu-btn");
    By logoutLink = By.id("logout_sidebar_link");

    // Actions
    public void enterUsername(String user) {
        driver.findElement(username).sendKeys(user);
    }

    public void enterPassword(String pass) {
        driver.findElement(password).sendKeys(pass);
    }

    public void clickLogin() {
        driver.findElement(loginBtn).click();
    }

    public void addSauceLabsProductToCart() {
        driver.findElement(addToCart).click();
    }

    public String getCartBadgeCount() {
        return driver.findElement(cartBadge).getText();
    }

    public void navigateToProductDetails() {
        driver.findElement(productName).click();
    }

    public boolean isLogoVisible() {
        return driver.findElement(appLogo).isDisplayed();
    }

    public boolean isCartVisible() {
        return driver.findElement(cartLink).isDisplayed();
    }

    public boolean isMenuVisible() {
        return driver.findElement(menuBtn).isDisplayed();
    }

    public void logout() {
        driver.findElement(menuBtn).click();
        
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(5));
        wait.until(ExpectedConditions.elementToBeClickable(logoutLink));


        
        driver.findElement(logoutLink).click();
    }
}