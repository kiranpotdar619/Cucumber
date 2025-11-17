package stepDefinitions;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

import cucumber.api.java.en.And;
import cucumber.api.java.en.Given;
import cucumber.api.java.en.Then;
import cucumber.api.java.en.When;
import io.github.bonigarcia.wdm.WebDriverManager;

public class LoginFunction {


		
	WebDriver driver = new ChromeDriver();

	
//	   # Given I am on login page
	    @Given ("I am on the instagram login page")
	    public void I_am_on_the_instagram_login_page(){
	    	
	    	WebDriverManager.chromedriver().setup();
	    	driver.get("https://www.saucedemo.com/");
	    	driver.manage().window().maximize();
	    	
	    	
	    	}
	    
	    
	//  #  When I enter username "standard_user" and password "secret_sauce"
	    @When ("I enter username {string} and password {string}")
	    public void login(String username, String password){
	    
	    	username = "_kiranpotdar";
			driver.findElement(By.id("user-name")).sendKeys(username);
		
			
			password = "secret_sauce";
			driver.findElement(By.id("password")).sendKeys(password);
			
	    	
	    }
	    
	//  #  And I click on Login button
	    @And ("I click on Login button")
	    public void i_click_on_Login_button(){
	    	
	    	driver.findElement(By.name("login-button")).click();
		
	    } 
	    
	//  #  Then It will be directed to the home page
	    @Then ("I should be redirected to instagram homepage")
	    public void i_should_be_redirected_to_instagram_homepage(){
	    	String url = driver.getCurrentUrl();
	    	
	    	if(url.contains("instagram.com")){
	    		System.out.println("Login successful");
	    		}
	    	else
	    		System.out.println("Login failed");
	    	
	    	driver.quit();
	    	}

	 
	    


}
