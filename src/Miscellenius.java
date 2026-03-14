import java.io.File;
import java.io.IOException;
import java.net.HttpURLConnection;
import java.net.URI;
import java.net.URISyntaxException;
import java.time.Duration;
import java.util.List;

import org.apache.commons.io.FileUtils;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.asserts.SoftAssert;

import io.github.bonigarcia.wdm.WebDriverManager;

public class Miscellenius {

	public static void main(String[] args) throws IOException, URISyntaxException 
	{
		
		WebDriverManager.chromedriver().setup(); 
		WebDriver driver = new ChromeDriver();
		driver.navigate().to("https://rahulshettyacademy.com/AutomationPractice/");
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(200));
		
		//driver.manage().deleteAllCookies();
		//driver.manage().deleteCookieNamed("give any name");//to delete any particular cookie
		//now if we click any link, it should redirect to login page
		//this is an example of testcase-session time out checking
		
		
			File src = ((TakesScreenshot)driver).getScreenshotAs(OutputType.FILE);
			FileUtils.copyFile(src, new File("E:\\Screenshots\\screenshot.png"));
			
			WebElement downward = driver.findElement(By.xpath("//a[@href='https://www.soapui.org/']"));
			
			JavascriptExecutor js = (JavascriptExecutor)driver;
			js.executeScript("arguments[0].scrollIntoView(true)", downward);
			
			List <WebElement> links = driver.findElements(By.xpath("//li[@class='gf-li']/a"));
			for(WebElement link:links)
				{
				String url = link.getDomAttribute("href");
				HttpURLConnection conn = (HttpURLConnection) new URI(url).toURL().openConnection();
				conn.setRequestMethod("HEAD");
				conn.connect();
				int Resp = conn.getResponseCode();
				if(Resp>400)
				{
					System.out.println("Broken code link is: " + url);
					System.out.println("response is :" + Resp);
					//Assert.assertTrue(false);
				}
				
	}
			driver.close();
			
			//SOFT ASSERTION
			//SoftAssert asser = new SoftAssert();
			//asser.assertEquals(actual, expected);
			//asser.assertAll();
					
			
			
			
			
	}

}
