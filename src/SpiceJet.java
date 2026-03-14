import java.time.Duration;
import java.util.List;

import org.junit.Assert;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

import io.github.bonigarcia.wdm.WebDriverManager;

public class SpiceJet {

	public static void main(String[] args) throws InterruptedException {

		WebDriverManager.chromedriver().setup();
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(200));

		//DROPDOWN-WITH SELECTION INSIDE
		driver.get("https://rahulshettyacademy.com/dropdownsPractise/");
		driver.findElement(By.id("divpaxinfo")).click();
		for (int i = 0; i < 3; i++) {
			driver.findElement(By.id("hrefIncAdt")).click();
		}

		String answer = driver.findElement(By.id("divpaxinfo")).getText();
		System.out.println(answer);
		Assert.assertEquals(answer, "4 Adult");
		driver.findElement(By.id("btnclosepaxoption")).click();
		System.out.println("----------------------");

		//AUTOSUGESSION
		driver.findElement(By.id("autosuggest")).sendKeys("Ind");
		List<WebElement> option = driver.findElements(By.cssSelector("li[class='ui-menu-item']"));
		Thread.sleep(2000);
		for (WebElement options : option) {
			String opt = options.getText();
			if (opt.equalsIgnoreCase("India")) {
				options.click();
			}
		}

		System.out.println("---------------------------");
        //STATIC DROPDOWN
		WebElement drop = driver.findElement(By.id("ctl00_mainContent_DropDownListCurrency"));
		Select s = new Select(drop);
		s.selectByIndex(1);
		s.selectByValue("USD");
		s.selectByVisibleText("AED");
		System.out.println(s.getFirstSelectedOption());

		System.out.println("---------------------------");
        //DYNAMIC DROPDOWN
		driver.findElement(By.xpath("//input[contains(@id,'originStation1_CTXT')]")).click();
		driver.findElement(By.xpath("//a[contains(text(),'Amritsar (ATQ')]")).click();
		driver.findElement(By.xpath("//div[@id='ctl00_mainContent_ddl_destinationStation1_CTNR']//a[@value='CJB']"))
				.click();
		System.out.println("---------------------------");
        //CHECKBOX
		List<WebElement> check = driver.findElements(By.xpath("//input[@type='checkbox']"));
		System.out.println(check.size());
		driver.findElement(By.id("ctl00_mainContent_chk_IndArm")).click();
		System.out.println(driver.findElement(By.id("ctl00_mainContent_chk_IndArm")).isSelected());

	}

}
