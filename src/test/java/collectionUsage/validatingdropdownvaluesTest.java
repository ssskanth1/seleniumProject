package collectionUsage;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import java.util.List;
import java.util.ArrayList;
import java.util.Arrays;

public class validatingdropdownvaluesTest {
    public static void main(String[] args) {
        WebDriver driver = new ChromeDriver();
        driver.get("https://the-internet.herokuapp.com/dropdown");

        // capture dropdown options
        List<WebElement> options = driver.findElements(By.xpath("//select[@id='dropdown']/option"));

        // store dropdown text values
        List<String> actualtextvalues = new ArrayList<>();
        for (int i = 0; i < options.size(); i++) {
            String text = options.get(i).getText(); // accessing elements by index
            actualtextvalues.add(text);
        }

        // expected dropdown values
        List<String> expectedtextvalues = Arrays.asList("Please select an option", "Option 1", "Option 2");

        // validation
        if (actualtextvalues.equals(expectedtextvalues)) {
            System.out.println("Dropdown values are matching");
        } else {
            System.out.println("Dropdown values are NOT matching");
        }

        driver.quit();
    }
}
//
//WebDriver driver = new ChromeDriver();
//driver.get("https://the-internet.herokuapp.com/dropdown");
////caqpture dropdown options
//List<WebElement> options = driver.findElements(By.xpath("//select[@id='dropdown']/option"));
//
////List to store dropdown text values
//List<String> actualtextvalues = new ArrayList<>();
//
////loop to iterate
//for (int i=0;i<options.size();i++)
//{
// String text = 	options.get(i).getText(); // accessing elements based on index and get the text
// actualtextvalues.add(text); 
//}
//List<String> expectedtextvalues = Arrays.asList("Please select an option","Option 1","Option 2");
//
//if(actualtextvalues.equals(expectedtextvalues)) {
//	System.out.println("Dropdown values are matching");
//} else {
//	System.out.println("Dropdown values are NOT matching");
//}
//driver.quit();