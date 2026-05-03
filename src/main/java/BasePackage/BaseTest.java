package BasePackage;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;

public class BaseTest {

    protected WebDriver driver;   // 👈 IMPORTANT

    @BeforeClass
    public void setup() {

        driver = new ChromeDriver();
        driver.manage().window().maximize();
        //driver.get("https://opensource-demo.orangehrmlive.com/web/index.php/auth/login");
        driver.get("https://www.saucedemo.com/");
    }

    @AfterClass
    public void teardown() {

        driver.quit();
    }
}