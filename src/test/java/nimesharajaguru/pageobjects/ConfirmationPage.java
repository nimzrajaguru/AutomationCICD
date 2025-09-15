package nimesharajaguru.pageobjects;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.testng.Assert;

public class ConfirmationPage extends CheckoutPage {

	WebDriver driver;
	
	public ConfirmationPage(WebDriver driver) {
		super(driver);
		this.driver = driver;
		PageFactory.initElements(driver, this);
	}
	
	
	@FindBy(css = ".hero_primary")
	WebElement confirmationMessage;
	
	public String getConfirmationMessage() {
		
		return confirmationMessage.getText();
		
		
		
	}
	
	
	
	
	
}
