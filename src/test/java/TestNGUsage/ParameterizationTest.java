package TestNGUsage;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.testng.annotations.Parameters;
import org.testng.annotations.Test;

public class ParameterizationTest {
	WebDriver driver;
	@Test
	@Parameters({"browser","env"})
	public void launchapp(String browser, String env) throws InterruptedException {
		if(browser.equalsIgnoreCase("chrome")) {
			 driver= new ChromeDriver();
		} 
		else if(browser.equalsIgnoreCase("edge")) {
			 driver= new EdgeDriver();
		}
		
		String url="";
		
		if(env.equalsIgnoreCase("qa")) {
			url="https://qa.google.com";
		} 
		else if(env.equalsIgnoreCase("prod")) 
		{
			url="https://www.google.com";
		}	
		
		driver.get(url);
		Thread.sleep(5000);
		driver.quit();
	}
}

