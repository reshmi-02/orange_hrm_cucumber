package org.test;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.junit.Assert;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

public class Orangehrm_test {
	WebDriver driver ;
	@Given("user launches the orangehrm page in the browser")
	public void user_launches_the_orangehrm_page_in_the_browser() {
		driver = new ChromeDriver();
		driver.get("https://opensource-demo.orangehrmlive.com/web/index.php/auth/login");
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
	}

	@When("user enter the username in the orangehrm page username field")
	public void user_enter_the_username_in_the_orangehrm_page_username_field() {
		driver.findElement(By.name("username")).sendKeys("Admin");

	}

	@When("user enter the password in the orangehrm page password field")
	public void user_enter_the_password_in_the_orangehrm_page_password_field() {
		driver.findElement(By.name("password")).sendKeys("admin123");
	}

	@When("user click on the orangehrm page login button")
	public void user_click_on_the_orangehrm_page_login_button() {
		
		driver.findElement(By.xpath("//button[@type='submit']")).click();
	}

	@Then("user should see the orangehrm page dashboard")
	public void user_should_see_the_orangehrm_page_dashboard() throws InterruptedException {
		Thread.sleep(3000);
		Assert.assertTrue(driver.getCurrentUrl().contains("dashboard"));
	}
	
}
