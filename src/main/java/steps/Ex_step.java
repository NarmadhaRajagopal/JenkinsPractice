package steps;
import org.openqa.selenium.*;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

import java.time.Duration;
import pages.Page2;

public class Ex_step {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		WebDriver driver=new ChromeDriver();

		driver.get("https://www.engineerdiaries.com/selenium");
		

		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(30));

		driver.findElement(By.id("input_text")).clear();

		driver.findElement(By.id("input_text")).sendKeys("hello");
		//ElementPage page=new ElementPage(driver);
		Page2 page = new Page2(driver);

		page.getInputBox().clear();

		page.getInputBox().sendKeys("hello");

	}

}
