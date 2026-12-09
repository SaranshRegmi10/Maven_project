package snapshot.seleniumproject;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class exception_handling {

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub
		WebDriver driver = 	new ChromeDriver();
		driver.get("https://www.demoblaze.com");
		driver.manage().window().maximize();
		WebElement nav_login, username_field, password_field, login_button;
		try {
			nav_login = driver.findElement(By.id("login2"));
			nav_login.click();
			Thread.sleep(200);
			username_field = driver.findElement(By.id("loginusername"));
			username_field.sendKeys("testmorning");
			password_field = driver.findElement(By.id("loginpassword"));
			password_field.sendKeys("test123");
			login_button = driver.findElement(By.xpath("//*[@id=\"logInModal\"]/div/div/div[3]/button[2]"));
			login_button.click();
			Thread.sleep(Duration.ofSeconds(3));
			driver.quit();
		}
		catch(Exception e) {
			System.out.println(e);
		}
	
	}

}
