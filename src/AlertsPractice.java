import java.time.Duration;
import java.util.Iterator;
import java.util.List;
import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

import io.github.bonigarcia.wdm.WebDriverManager;

public class AlertsPractice {

	public static void main(String[] args) 
	{
		
		WebDriverManager.chromedriver().setup(); 
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(200));
		
		//ALERTS HANDLING
		driver.get("https://rahulshettyacademy.com/AutomationPractice/");
		driver.findElement(By.id("name")).sendKeys("Rahul");
		driver.findElement(By.id("alertbtn")).click();
		String textInPopup = driver.switchTo().alert().getText();
		System.out.println(textInPopup);
		
		driver.switchTo().alert().accept();
		System.out.println("---------------------------------");
		//WINDOWS HANDLING
		String parentWindow = driver.getWindowHandle();
		driver.findElement(By.id("openwindow")).click();
		
		Set<String> window = driver.getWindowHandles();
		Iterator<String> it = window.iterator();
		
		while(it.hasNext())
		{
			String childWindow = it.next();
			
			if(!parentWindow.equals(childWindow))
			{
				driver.switchTo().window(childWindow);
			String newWindowString =driver.findElement(By.xpath("(//span[text()='info@qaclickacademy.com'])[2]")).getText();
			System.out.println(newWindowString);
		    driver.close();
		    }
		}
		driver.switchTo().window(parentWindow);
		System.out.println(driver.getTitle());
		System.out.println("---------------------------------");

		//FRAMES
		WebElement e = driver.findElement(By.xpath("//iframe[@id='courses-iframe']"));
		JavascriptExecutor js = (JavascriptExecutor)driver;
		js.executeScript("arguments[0].scrollIntoView(true)", e);
		driver.switchTo().frame(0);
		List<WebElement> ee = driver.findElements(By.xpath("//div[@class='count-outer count-box']"));
		for(WebElement finding : ee)
		{
			String pp=finding.getText();
			System.out.println(pp);
			
			if(pp.contains("30 +"));
			{
				String textt = finding.getText();
				System.out.println(textt);
			}
		}
		driver.switchTo().defaultContent();
		System.out.println(driver.getTitle());
		driver.close();
	
		
	}
	}

