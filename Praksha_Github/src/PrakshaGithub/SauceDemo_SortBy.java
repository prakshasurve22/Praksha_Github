package PrakshaGithub;

import org.testng.annotations.Test;
import org.testng.annotations.BeforeTest;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;
import org.testng.Assert;
import org.testng.annotations.AfterTest;

public class SauceDemo_SortBy {
	public WebDriver driver;
  @BeforeTest
  public void beforeTest() {
	  driver = new ChromeDriver();

		driver.manage().window().maximize();

		driver.get("https://www.saucedemo.com/");
		//Login
		driver.findElement(By.id("user-name")).sendKeys("standard_user");
		driver.findElement(By.id("password")).sendKeys("secret_sauce");
		driver.findElement(By.id("login-button")).click();
  }
  
  @Test (priority=0)
  public void SortZtoA() {
	  
	  Select sortDropdown = new Select(driver.findElement(By.className("product_sort_container")));
      sortDropdown.selectByVisibleText("Name (Z to A)");
		
		 String actual_message=driver.findElement(By.xpath("//*[@id=\"item_3_title_link\"]/div")).getText();
	 	 String expect_message="Test.allTheThings() T-Shirt (Red)";
	     Assert.assertEquals(actual_message, expect_message);
  }
  
  @Test (priority=1)
  public void LowToHigh() {
	  
	  Select sortDropdown = new Select(driver.findElement(By.className("product_sort_container")));
      sortDropdown.selectByVisibleText("Price (low to high)");
		
		 String actual_message=driver.findElement(By.xpath("//*[@id=\"item_2_title_link\"]/div")).getText();
	 	 String expect_message="Sauce Labs Onesie";
	     Assert.assertEquals(actual_message, expect_message);
  }
  
  @Test (priority=2)
  public void HighToLow() {
	  
	  Select sortDropdown = new Select(driver.findElement(By.className("product_sort_container")));
      sortDropdown.selectByVisibleText("Price (high to low)");
		
		 String actual_message=driver.findElement(By.xpath("//*[@id=\"item_5_title_link\"]/div")).getText();
	 	 String expect_message="Sauce Labs Fleece Jacket";
	     Assert.assertEquals(actual_message, expect_message);
  }
  
  @Test (priority=3)
  public void AtoZ() {
	  
	  Select sortDropdown = new Select(driver.findElement(By.className("product_sort_container")));
      sortDropdown.selectByVisibleText("Name (A to Z)");
		
		 String actual_message=driver.findElement(By.xpath("//*[@id=\"item_4_title_link\"]/div")).getText();
	 	 String expect_message="Sauce Labs Backpack";
	     Assert.assertEquals(actual_message, expect_message);
  }

  @AfterTest
  public void afterTest() {
  }

}
