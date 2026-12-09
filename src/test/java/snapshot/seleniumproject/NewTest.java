package snapshot.seleniumproject;

import org.testng.annotations.Test;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.AfterMethod;

public class NewTest {
  @Test
  public void f() {
	  System.out.println("This is method for test");
  }
  @BeforeMethod
  public void beforeMethod() {
	  System.out.println("This is before method for test");
  }

  @AfterMethod
  public void afterMethod() {
	  System.out.println("This is after method for test");
  }

}
