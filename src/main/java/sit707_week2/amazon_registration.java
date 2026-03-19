package sit707_week2;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.OutputType;

import java.io.File;

import org.apache.commons.io.FileUtils;

public class amazon_registration{
	public static void sleep(int sec) {
		try {
			Thread.sleep(sec*1000);
		} catch (InterruptedException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
	}
	
	public static void automation_testing_registration(String url) {

	    System.setProperty("webdriver.chrome.driver", "C:\\chromedriver\\chromedriver.exe");

	    WebDriver driver = new ChromeDriver();

	    try {
	        Thread.sleep(2000);
	    } catch (Exception e) {}

	    driver.get(url);

	    // First Name
	    driver.findElement(By.xpath("//input[@placeholder='First Name']")).sendKeys("Parth");

	    // Last Name
	    driver.findElement(By.xpath("//input[@placeholder='Last Name']")).sendKeys("Vaghela");

	    // Address
	    driver.findElement(By.xpath("//textarea[@rows='3']")).sendKeys("Melbourne");

	    // Email
	    driver.findElement(By.xpath("//input[@type='email']")).sendKeys("test@gmail.com");

	    // Phone
	    driver.findElement(By.xpath("//input[@type='tel']")).sendKeys("0412345678");

	    // Gender (Male)
	    driver.findElement(By.xpath("//input[@value='Male']")).click();

	    try {
	        Thread.sleep(2000);
	    } catch (Exception e) {}

	    // Screenshot
	    try {
	        File screenshot = ((TakesScreenshot) driver).getScreenshotAs(OutputType.FILE);
	        screenshot.renameTo(new File("automation_testing.png"));
	        System.out.println("Screenshot saved!");
	    } catch (Exception e) {
	        e.printStackTrace();
	    }

	    driver.close();
	}
}
