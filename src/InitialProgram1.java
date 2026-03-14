import java.text.SimpleDateFormat;
import java.time.Duration;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Calendar;
import java.util.Date;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;

import org.junit.Assert;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import io.github.bonigarcia.wdm.WebDriverManager;

public class InitialProgram1
{
	
	public static void main(String[] args) throws InterruptedException
	{
	 //System.setProperty("webdriver.chrome.driver", "C:/Eclipse/chromedriver-win64/chromedriver-win64/chromedriver.exe");
	    WebDriverManager.chromedriver().setup(); 
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(200));
		
		
		driver.get("https://rahulshettyacademy.com/locatorspractice/");
		driver.findElement(By.id("inputUsername")).sendKeys("Rahul");
		driver.findElement(By.name("inputPassword")).sendKeys("123");
		driver.findElement(By.linkText("Forgot your password?")).click();
		
		//WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(20));
		//WebElement heading = driver.findElement(By.xpath("//h2[text='Forgot password']"));
		//wait.until(ExpectedConditions.presenceOfElementLocated(By.xpath("//h2[contains(text,'Forgot password')]")));
		Thread.sleep(1000);
		System.out.println("pass");
		driver.findElement(By.xpath("//div[@class='forgot-pwd-btn-conainer']/button[2]")).click();
		String orginalPassword = passwordOfLoginPage(driver);
		System.out.println(orginalPassword);
		driver.findElement(By.xpath("//div[@class='forgot-pwd-btn-conainer']/button[1]")).click();
		Thread.sleep(2000);
		//WebElement head = driver.findElement(By.xpath("//h1[text='Sign in']"));
		//wait.until(ExpectedConditions.visibilityOf(head));
		driver.findElement(By.id("inputUsername")).sendKeys("Rahul");
		driver.findElement(By.name("inputPassword")).clear();
		driver.findElement(By.name("inputPassword")).sendKeys(orginalPassword);
		driver.findElement(By.xpath("//button[@class='submit signInBtn']")).click();
		Assert.assertEquals(driver.findElement(By.xpath("//p[text()='You are successfully logged in.']")).getText(), "You are successfully logged in.");
		driver.close();		
		}
	
	public static String passwordOfLoginPage(WebDriver driver)
	{
		String loginPassword = driver.findElement(By.cssSelector("p.infoMsg")).getText();
		String Password1= loginPassword.split("'")[1];
		String password = Password1.split("1")[0];
		return password;
		 
}

}



