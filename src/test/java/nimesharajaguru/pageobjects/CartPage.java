package nimesharajaguru.pageobjects;

import java.util.List;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import nimeshrajaguru.AbstractConponents.AbstractComponents;

public class CartPage extends AbstractComponents{
		
	WebDriver driver;
	
	public CartPage(WebDriver driver) {
		super(driver);
		this.driver = driver;
		PageFactory.initElements(driver, this);
		
		// TODO Auto-generated constructor stub
	}
	
	@FindBy(css = ".totalRow button" )
	WebElement checkOutEle;
	
	@FindBy(css = ".cartSection h3")
	private List<WebElement> productTitles;

	
	public Boolean VerifyProductDisplay(String prodName) {
		Boolean match = productTitles.stream().anyMatch(cartproduct-> cartproduct.getText().equalsIgnoreCase(prodName));
		return match;
	}
	
	public CheckoutPage goToCheckout() {
		checkOutEle.click();
		return new CheckoutPage(driver);
	}
}
