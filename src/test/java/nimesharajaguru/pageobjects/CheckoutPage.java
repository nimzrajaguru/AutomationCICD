package nimesharajaguru.pageobjects;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
//import org.openqa.selenium.support.ui.ExpectedConditions;
//import org.testng.Assert;

import nimeshrajaguru.AbstractConponents.AbstractComponents;

public class CheckoutPage extends AbstractComponents{

	WebDriver driver;
	public CheckoutPage(WebDriver driver) {
		super(driver);
		PageFactory.initElements(driver, this);
		// TODO Auto-generated constructor stub
	}

	@FindBy(css = ".btnn.action__submit.ng-star-inserted")
	private WebElement submit;
	
	@FindBy(css = "[placeholder ='Select Country']")
	private WebElement country;
	
	@FindBy(css = "//button[contains(@class,'ta-item')]")
	private WebElement selectCountry;
	
	By results = By.cssSelector(".ta-results");
	
	
	public void selectCountry(String countryName) {
		
		Actions action = new Actions(driver);
		
		action.sendKeys(country, countryName).build().perform();
		waitForElementsToAppear(results);
		
		
		selectCountry.click();
		
	}
	
	public ConfirmationPage submitOrder() {
		
		submit.click();

		return new ConfirmationPage(driver);
		
	}
	
	
	
}
