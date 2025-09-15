package nimesharajaguru.tests;

import org.testng.annotations.Test;
import org.testng.AssertJUnit;
import java.io.IOException;
import java.time.Duration;
import java.util.List;

//import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
//import org.openqa.selenium.interactions.Actions;
//import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;

import io.github.bonigarcia.wdm.WebDriverManager;
import nimesharajaguru.TestComponents.BaseTest;
import nimesharajaguru.TestComponents.Retry;
import nimesharajaguru.pageobjects.CartPage;
import nimesharajaguru.pageobjects.CheckoutPage;
import nimesharajaguru.pageobjects.ConfirmationPage;
import nimesharajaguru.pageobjects.ProductCatalog;

public class ErrorValidationTest extends BaseTest {

		
	@Test(groups = {"ErrorHandling"}, retryAnalyzer = Retry.class)
	public void LoginErrorValidatioin() throws IOException {

			
		
		
		String prodname = "ZARA COAT 3";
		
		ProductCatalog productcatalog = landingPage.loginApplication("uwayulidilu@gmail.comwww", "wwwnimz1234K$");
		
		AssertJUnit.assertEquals("Incorrect email or password",  landingPage.getErrorMessage()); 
		
		
		
		}
		
		@Test 
		public void ProductErrorValidatioin() throws IOException {
			
		
		
		String prodname = "ZARA COAT 3";
		
		ProductCatalog productcatalog = landingPage.loginApplication("dwayulidilu@gmail.com", "nimz1234K$");
		
		List<WebElement> prods = productcatalog.getProductCatalog();
		
		productcatalog.addProdToCart(prodname);
		
		CartPage cartpage = productcatalog.goToCartPage();
	
		Boolean match = cartpage.VerifyProductDisplay(prodname);
		Assert.assertFalse(match);
		
		
		}
	}


