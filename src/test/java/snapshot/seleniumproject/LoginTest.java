package snapshot.seleniumproject;

import org.testng.annotations.Test;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.AfterMethod;

public class LoginTest {
	WebDriver driver = new ChromeDriver();
	WebElement nav_login, username_field, password_field, login_button; 
  @Test
  public void testlogin() {
	  nav_login = driver.findElement(By.id("login2"));
		nav_login.click();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		username_field = driver.findElement(By.id("loginusername"));
		username_field.sendKeys("testmorning");
		password_field = driver.findElement(By.id("loginpassword"));
		password_field.sendKeys("test123");
		System.out.println("Login Test");
		login_button = driver.findElement(By.xpath("//*[@id=\"logInModal\"]/div/div/div[3]/button[2]"));
		login_button.click();
		
		
//		
//		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
//		WebDriverWait wait = new WebDriverWait(driver,Duration.ofSeconds(10));
//		WebElement welcome_message = wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("nameofuser")));
//		String welcome_text = welcome_message.getText();
//		Assert.assertEquals(welcome_text, "Welcome TestMorning");
  }
  @BeforeMethod
  public void beforeMethod() {
	  driver.get("https://demoblaze.com");
	  driver.manage().window().maximize();
  }

  @AfterMethod
  public void afterMethod() {
	  driver.quit();
  }

}
