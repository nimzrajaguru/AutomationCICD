package nimesharajaguru.stepDefinitions;

import java.io.IOException;
import java.util.List;

import org.openqa.selenium.WebElement;
import org.testng.Assert;

import io.cucumber.java.en.And;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import nimesharajaguru.TestComponents.BaseTest;
import nimesharajaguru.pageobjects.CartPage;
import nimesharajaguru.pageobjects.CheckoutPage;
import nimesharajaguru.pageobjects.ConfirmationPage;
import nimesharajaguru.pageobjects.LandingPage;
import nimesharajaguru.pageobjects.ProductCatalog;

public class StepDefinitionImp extends BaseTest{

	
	public LandingPage landingPage;
	public ProductCatalog productcatalog;
	
	public ConfirmationPage confirmationPage;
	@Given("I landed on Ecommerce Page")
	public void I_landed_on_Ecommerce_Page() throws IOException {
		
		//code
		landingPage = launchApp();
	}
	
	@Given( "^Logged in with username (.+) and password (.+)$" )
	public void logged_in_username_and_password(String username, String password) {
		
		 productcatalog = landingPage.loginApplication(username, password);
		
	}
	
	@When ("^I add product (.+) from Cart$")
	public void i_add_product_to_cart(String productName) {
		
		List<WebElement> products = productcatalog.getProductCatalog();
		productcatalog.addProdToCart(productName);
		
	}
	
	
	@And ("^Checkout productName (.+) and submit the order$")
	public void checkout_submit_order(String productName) {
		

		CartPage cartpage = productcatalog.goToCartPage();
	
		cartpage.VerifyProductDisplay(productName);
		CheckoutPage checkoutpage = cartpage.goToCheckout();
		checkoutpage.selectCountry("Sri Lanka");
		confirmationPage = checkoutpage.submitOrder();
		
	}
	
	
	@Then (" {string} message is displayed on ConfirmationPage")
	public void message_displayed_confirmationpage(String string) {
		
		
		String confirmMessage = confirmationPage.getConfirmationMessage();

		Assert.assertTrue(confirmMessage.equalsIgnoreCase("THANKYOU FOR THE ORDER"));
		
		driver.close();
		
	}
	
    @Then("{string} message is displayed")
    public void message_is_displayed(String expectedMessage) throws Throwable{
        // TODO: code to verify error message
    	
    	Assert.assertEquals("Incorrect email or password", landingPage.getErrorMessage());
    }
}
