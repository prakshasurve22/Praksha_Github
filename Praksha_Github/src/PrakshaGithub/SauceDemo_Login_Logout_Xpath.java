package PrakshaGithub;

import org.testng.annotations.Test;
import org.testng.annotations.BeforeTest;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.AfterTest;

public class SauceDemo_Login_Logout_Xpath {
	public WebDriver driver;
	
  @BeforeTest
  public void beforeTest() {
	  driver = new ChromeDriver();
		
		driver.manage().window().maximize();
		
		driver.get("https://www.saucedemo.com/");
  }
  
 @Test (priority=0)
  public void Login() {
	driver.findElement(By.xpath("//*[@id='user-name']")).sendKeys("standard_user");
	driver.findElement(By.xpath("//*[@id='password']")).sendKeys("secret_sauce");
	driver.findElement(By.xpath("//*[@id='login-button']")).click();
  }
 
 @Test (priority=1)
 public void Logout() throws InterruptedException {
	driver.findElement(By.xpath("//*[@id='react-burger-menu-btn']")).click();
	Thread.sleep(5000);
    driver.findElement(By.xpath("//*[@id='logout_sidebar_link']")).click();
 }

  @AfterTest
  public void afterTest() {
  }

}
