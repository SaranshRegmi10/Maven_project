package snapshot.seleniumproject;
import java.time.Duration;

import org.openqa.selenium.*;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;

public class Formvalidation {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		WebDriver driver = new ChromeDriver();
		WebDriverWait wait = new WebDriverWait(driver,Duration.ofSeconds(10));
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		
		driver.get("https://demo.automationtesting.in/Register.html");
		
		driver.findElement(By.xpath("//*[@id=\"basicBootstrapForm\"]/div[1]/div[1]/input")).sendKeys("Saransh");
		
		driver.findElement(By.xpath("//*[@id=\"basicBootstrapForm\"]/div[1]/div[2]/input")).sendKeys("Regmi");
		
		driver.findElement(By.xpath("//*[@id=\"basicBootstrapForm\"]/div[2]/div/textarea")).sendKeys("Kapan,Kathmandu");
		
		driver.findElement(By.xpath("//*[@id=\"eid\"]/input")).sendKeys("test.demo@example.com");
		driver.findElement(By.xpath("//*[@id=\"basicBootstrapForm\"]/div[4]/div/input")).sendKeys("98004537911");
		
		driver.findElement(By.xpath("//*[@id=\"basicBootstrapForm\"]/div[5]/div/label[1]/input")).click();		
		driver.findElement(By.id("checkbox1")).click();
		
		driver.findElement(By.xpath("//*[@id=\"msdd\"]")).click();
		wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//a[contains(@class,'ui-corner-all') and text()='English']"))).click();
		driver.findElement(By.xpath("//label[normalize-space()='Languages']")).click();		new Select(driver.findElement(By.xpath("//*[@id=\"Skills\"]"))).selectByVisibleText("Design");
		new Select(driver.findElement(By.xpath("//*[@id=\"country\"]"))).selectByVisibleText("Japan");
		new Select(driver.findElement(By.xpath("//*[@id=\"yearbox\"]"))).selectByVisibleText("2002");
		new Select(driver.findElement(By.xpath("//*[@id=\"basicBootstrapForm\"]/div[11]/div[2]/select"))).selectByVisibleText("April");
		new Select(driver.findElement(By.xpath("//*[@id=\"daybox\"]"))).selectByVisibleText("15");
		
		driver.findElement(By.id("firstpassword")).sendKeys("Demo@1234");
        driver.findElement(By.id("secondpassword")).sendKeys("Demo@1234");
        driver.findElement(By.id("submitbtn")).click();
        
        driver.quit();
		
	}

}
