package UIVerificationTest;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;
import org.testng.Assert;
import org.testng.annotations.Test;

public class multiSelectDropdownTest {
	WebDriver driver;


	@Test (priority=0)
	public void applaunchtest() {
		//launch an app - a browser and a url
		//chrome
		driver = new ChromeDriver();
		driver.get("https://syntaxprojects.com/basic-select-dropdown-demo.php");
		driver.manage().window().maximize();
	}
	@Test (priority=1)
	public void testcase() {
		
		
		WebElement multiSelectList = driver.findElement(By.xpath("//select[@multiple]"));

        // Create Select object
        Select multiSelect = new Select(multiSelectList);

        // Check if it is multi-select
        System.out.println("Is Multiple: " + multiSelect.isMultiple());

        // Select multiple options
        multiSelect.selectByVisibleText("California");
        multiSelect.selectByVisibleText("New Jersey");
        multiSelect.selectByVisibleText("Texas");

        // Print all selected options
        List<WebElement> selectedOptions = multiSelect.getAllSelectedOptions();
        System.out.println("Selected States:");
        for (int i = 0; i < selectedOptions.size(); i++) {
            WebElement opt = selectedOptions.get(i);
            System.out.println(opt.getText());
        }

        // Deselect one option
        //multiSelect.deselectByVisibleText("Texas");
	}
}
