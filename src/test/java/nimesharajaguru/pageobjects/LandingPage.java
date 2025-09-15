package nimesharajaguru.pageobjects;

//import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import nimeshrajaguru.AbstractConponents.AbstractComponents;

public class LandingPage extends AbstractComponents{

	WebDriver driver;
	
	
	public LandingPage(WebDriver driver) {
		super(driver);
		//this.driver = driver;
		
		PageFactory.initElements(driver, this);
		
	}
	
	//WebElement userEmail = driver.findElement(By.id("userEmail")).sendKeys("wayulidilu@gmail.com");
	//WebElement userPassword = driver.findElement(By.id("userPassword")).sendKeys("nimz1234K$");
	//WebElement login = driver.findElement(By.id("login")).click();
	
	@FindBy(id="userEmail")
	WebElement userEmail;
	
	@FindBy(id="userPassword")
	WebElement userPassword;
	
	@FindBy(id="login")
	WebElement login;
	
	@FindBy(css="[class*='flyInOut']")
	WebElement errorMessage;
	
	public ProductCatalog loginApplication(String email, String password) {
		
		userEmail.sendKeys(email);
		userPassword.sendKeys(password);
		login.click();
		ProductCatalog productcatalog = new ProductCatalog(driver);
		return productcatalog;
	}
	
	
	public String getErrorMessage() {
		
		waitForWebElementsToAppear(errorMessage);
		return errorMessage.getText();
	}
	
	
	public void goTo() {
		driver.get("https://rahulshettyacademy.com/client");
	}
	
	
}
