package collectionUsage;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class languageValidationTest {
	public static void main(String[] args) throws InterruptedException {
        WebDriver driver = new ChromeDriver();

        // Country → URL
        Map<String, String> countryUrl = new HashMap<>();
        countryUrl.put("USA", "https://www.amazon.com");
        countryUrl.put("Germany", "https://www.amazon.de");
        countryUrl.put("France", "https://www.amazon.fr");

        // Country → Expected Language
        Map<String, String> expectedLanguage = new HashMap<>();
        expectedLanguage.put("USA", "EN");
        expectedLanguage.put("Germany", "DE");
        expectedLanguage.put("France", "FR");

        // Convert HashMap keys to List
        List<String> countries = new ArrayList<>(countryUrl.keySet());
        
     // Iterate through countries
        for (int i = 0; i < countries.size(); i++) {
            String country = countries.get(i);
            String url = countryUrl.get(country);

            driver.get(url);
            Thread.sleep(5000); // wait for page to load

            // capture actual language text
            String actualLanguage = driver.findElement(By.id("icp-nav-flyout")).getText();
            String expected = expectedLanguage.get(country);

            // validation
            if (actualLanguage.contains(expected)) {
                System.out.println(country + " Language Test Passed");
            } else {
                System.out.println(country + " Language Test Failed");
            }
        }

        driver.quit();
    }


}
