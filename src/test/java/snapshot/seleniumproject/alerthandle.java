package snapshot.seleniumproject;
import org.openqa.selenium.*;
import org.openqa.selenium.chrome.ChromeDriver;

public class alerthandle {

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub
		WebDriver driver = new ChromeDriver();
		driver.get("https://demo.automationtesting.in/Alerts.html");
		driver.manage().window().maximize();
		WebElement nav_ok,ok_button,nav_confirm,confirm_button;
		nav_ok = driver.findElement(By.xpath("/html/body/div[1]/div/div/div/div[1]/ul/li[1]/a"));
		nav_ok.click();
		ok_button = driver.findElement(By.xpath("//*[@id=\"OKTab\"]/button"));
		ok_button.click();
		Thread.sleep(3000);
		driver.switchTo().alert().accept();
		driver.close();
	}	

}
