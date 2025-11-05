package PrakshaGithub;

import org.testng.annotations.Test;
import org.testng.annotations.BeforeTest;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.testng.Assert;
import org.testng.annotations.AfterTest;

public class SauceDemo_AddCart_Checkout {
	public WebDriver driver;
  @BeforeTest
  public void beforeTest() {
	  driver = new ChromeDriver();
		
		driver.manage().window().maximize();
		
		driver.get("https://www.saucedemo.com/");
		ChromeOptions options = new ChromeOptions();
		options.addArguments("disable-infobars");
  }
		
		@Test (priority=0)
		  public void Login() {
			
			driver.findElement(By.id("user-name")).sendKeys("standard_user");
			driver.findElement(By.id("password")).sendKeys("secret_sauce");
			driver.findElement(By.id("login-button")).click();
			
			 String actual_message=driver.findElement(By.xpath("//*[@id=\"header_container\"]/div[2]/span")).getText();
		 	 String expect_message="Products";
		     Assert.assertEquals(actual_message, expect_message);
		}
		     
		@Test (priority=1)
		   public void Add2Cart() throws InterruptedException {
			
			driver.findElement(By.id("add-to-cart-sauce-labs-backpack")).click();
			driver.findElement(By.xpath("//*[@id=\"shopping_cart_container\"]/a/span")).click();
			 String actual_message=driver.findElement(By.xpath("//*[@id=\"header_container\"]/div[2]/span")).getText();
		 	 String expect_message="Your Cart";
		     Assert.assertEquals(actual_message, expect_message);
		     
		     String actual_message1=driver.findElement(By.xpath("//*[@id=\"item_4_title_link\"]/div")).getText();
		 	 String expect_message1="Sauce Labs Backpack";
		     Assert.assertEquals(actual_message1, expect_message1);
		     
		     driver.findElement(By.id("checkout")).click();
		     Thread.sleep(5000);
		}
		
		@Test (priority=2)
		   public void Checkout() throws InterruptedException {
			
			
			 String actual_message=driver.findElement(By.xpath("//*[@id=\"header_container\"]/div[2]/span")).getText();
		 	 String expect_message="Checkout: Your Information";
		     Assert.assertEquals(actual_message, expect_message);
		     
		     Thread.sleep(5000);
		     
		    driver.findElement(By.id("first-name")).sendKeys("Praksha");
			driver.findElement(By.id("last-name")).sendKeys("Surve");
			driver.findElement(By.id("postal-code")).sendKeys("42002");
			driver.findElement(By.id("continue")).click();
			
			Thread.sleep(5000);
			 String actual_message1=driver.findElement(By.xpath("//*[@id=\"header_container\"]/div[2]/span")).getText();
		 	 String expect_message1="Checkout: Overview";
		     Assert.assertEquals(actual_message1, expect_message1);
		     
		     String actual_message2=driver.findElement(By.xpath("//*[@id=\"item_4_title_link\"]/div")).getText();
		 	 String expect_message2="Sauce Labs Backpack";
		     Assert.assertEquals(actual_message2, expect_message2);
			
			driver.findElement(By.id("finish")).click();
			Thread.sleep(5000);
			 String actual_message3=driver.findElement(By.xpath("//*[@id=\"header_container\"]/div[2]/span")).getText();
		 	 String expect_message3="Checkout: Complete!";
		     Assert.assertEquals(actual_message3, expect_message3); 
			
			 String actual_message4=driver.findElement(By.xpath("//*[@id=\"checkout_complete_container\"]/h2")).getText();
		 	 String expect_message4="Thank you for your order!";
		     Assert.assertEquals(actual_message4, expect_message4);
  }
		
		@Test (priority=3)
		   public void Logout () throws InterruptedException {
			
			driver.findElement(By.id("back-to-products")).click();
			Thread.sleep(5000);
			 String actual_message=driver.findElement(By.xpath("//*[@id=\"header_container\"]/div[2]/span")).getText();
		 	 String expect_message="Products";
		     Assert.assertEquals(actual_message, expect_message);
		     
		    driver.findElement(By.id("react-burger-menu-btn")).click();
			Thread.sleep(5000);
			driver.findElement(By.id("logout_sidebar_link")).click();
		       
}

  @AfterTest
  public void afterTest() {
  }

}
