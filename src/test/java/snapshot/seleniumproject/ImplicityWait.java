package snapshot.seleniumproject;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import java.time.Duration;

public class ImplicityWait {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		WebDriver driver = 	new ChromeDriver();
		driver.get("https://www.demoblaze.com");
		driver.manage().window().maximize();
		WebElement nav_login, username_field, password_field, login_button;
		nav_login = driver.findElement(By.id("login2"));
		nav_login.click();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		username_field = driver.findElement(By.id("loginusername"));
		username_field.sendKeys("testmorning");
		password_field = driver.findElement(By.id("loginpassword"));
		password_field.sendKeys("test123");
		login_button = driver.findElement(By.xpath("//*[@id=\"logInModal\"]/div/div/div[3]/button[2]"));
		login_button.click();
		driver.quit();
	}

}
