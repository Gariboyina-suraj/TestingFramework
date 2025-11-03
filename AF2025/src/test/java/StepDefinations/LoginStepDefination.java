package StepDefinations;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.testng.Assert;

import Util.Config;
import Util.DriverFactory;
import io.cucumber.java.en.*;

public class LoginStepDefination {
	WebDriver driver=DriverFactory.getDriver();
	
	@Given("User is at login page")
	public void UserIsAtLoginPage() {
		driver.get(Config.prop("URL"));
		driver.findElement(By.xpath("//a[@class='login']")).click();
	}
	@And("user having valid email and password")
	public void UserEntersCredentials() {
		driver.findElement(By.id("email")).sendKeys("testsuraj@gmail.com");
		driver.findElement(By.id("passwd")).sendKeys("Shabari@123");
	}
	@When("user clicked on signin button")
	public void UserClickedOnSignInBtn() {
		driver.findElement(By.id("SubmitLogin")).click();
	}
	@Then("Validate user is at my account page")
	public void userAtLoginPage() throws InterruptedException {
		String curURL=driver.getCurrentUrl();
		String ActualURL="http://www.automationpractice.pl/index.php?controller=my-account";
		Thread.sleep(2000);
		Assert.assertEquals(curURL, ActualURL);
	}
}
