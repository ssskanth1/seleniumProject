package UIVerificationTest;


import java.net.HttpURLConnection;
import java.net.URL;
import java.util.List;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

public class brokenLinksTest {
	WebDriver driver;

    @BeforeTest
    public void setup() {
        driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.get("https://www.google.com/");
    }
    
   @Test
   public void brokenlinksTestmethod() {
	   //find all tagnames with a and store in a list
	   List<WebElement> links = driver.findElements(By.tagName("a"));
	   System.out.println("Total links size is" +links.size());		 
	   //iterates through each link in the webpage using a loop
	   for (int i=0;i<links.size();i++) {
		   String url =links.get(i).getAttribute("href");
		   //ignore empty URL and move to next url
		   if(url==null||url.isEmpty())
		   {
			   System.out.println("URL IS NULL..Ignore it");
			   continue;
		   }
		  //HttpURLConnection creates a connection to the URL
		   try {
			   HttpURLConnection connection=(HttpURLConnection) new URL(url).openConnection();
			   connection.setConnectTimeout(5000);
			   connection.connect(); //connect to the server
			   //Get response code From the URL, 200->OK, 404,500,403 Error codes
			   int responsecode = connection.getResponseCode();
			   if (responsecode>=400) {
				   System.out.println(url + "Broken link");
			   }else {
				   System.out.println(url + "Valid link");
			   }
		   } catch (Exception e){
			   System.out.println(url + "Exception handling");
		   }
		   
	   }
   }

    @AfterTest
    public void tearDown() {
        driver.quit();
    }
}

