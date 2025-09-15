package nimesharajaguru.tests;

import org.testng.annotations.Test;
import org.testng.AssertJUnit;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;
import org.testng.AssertJUnit;

import java.io.File;
import java.io.IOException;
import java.time.Duration;
import java.util.HashMap;
import java.util.List;

import org.apache.commons.io.FileUtils;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
//import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
//import org.openqa.selenium.interactions.Actions;
//import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.Test;

import io.github.bonigarcia.wdm.WebDriverManager;
import nimesharajaguru.TestComponents.BaseTest;
import nimesharajaguru.pageobjects.CartPage;
import nimesharajaguru.pageobjects.CheckoutPage;
import nimesharajaguru.pageobjects.ConfirmationPage;
import nimesharajaguru.pageobjects.ProductCatalog;
import nimeshrajaguru.AbstractConponents.OrderPage;

public class SubmitOrderTest extends BaseTest {

		
	String prodname = "ZARA COAT 3";
	
		@Test (dataProvider = "getData", groups = {"Purchase"})
		public void submitOrder(HashMap<String, String> input) throws IOException {
		
		ProductCatalog productcatalog = landingPage.loginApplication(input.get("email"), input.get("password"));
		
		List<WebElement> prods = productcatalog.getProductCatalog();
		
		productcatalog.addProdToCart(input.get("productName"));
		
		CartPage cartpage = productcatalog.goToCartPage();
	
		cartpage.VerifyProductDisplay("productName");
		CheckoutPage checkoutpage = cartpage.goToCheckout();
		checkoutpage.selectCountry("Sri Lanka");
		ConfirmationPage confirmationpage = checkoutpage.submitOrder();
		
		String confirmMessage = confirmationpage.getConfirmationMessage();
		
		Assert.assertTrue(confirmMessage.equalsIgnoreCase("THANKYOU FOR THE ORDER"));
		
		

		//new comments are added
		}
		
		
		@Test(dependsOnMethods = {"submitOrder"})
		public void OrderHistoryTest() {
			
			ProductCatalog productcatalog = landingPage.loginApplication("wayulidilu@gmail.com", "nimz1234K$");
			OrderPage orderpage = productcatalog.goToOrdersPage();
			Assert.assertTrue(orderpage.VerifyOrderDisplay(prodname));
		}
		
		//to verify zara coat 3 is displayed in orders page
		
	
		
		
		
		@DataProvider
		public Object[][] getData() throws IOException {
			
			/*HashMap <String, String> map1 = new HashMap<String, String>();
			map1.put("email", "wayulidilu@gmail.com");
			map1.put("password","nimz1234K$");
			map1.put("productName", "ZARA COAT 3");
			
			HashMap <String, String> map = new HashMap<String, String>();
			map.put("email", "wayulidilu@gmail.com");
			map.put("password","nimz1234K$");
			map.put("productName", "ZARA COAT 3");
			
			*/
			
			//return new Object[][] {{map}, {map1}};
			
			//return new Object[][] {{map}, {"nimzrajaguru@gmail.com", "nimz1234K$", "Adidas original "}};
			List<HashMap<String, String>> data = getJsonDataToMap(System.getProperty("user.dir") + "/src/test/java/nimesharajaguru/data/PurchaseOrder.json");
			return new Object[][] {{data.get(0), data.get(1), data.get(2)} };
			
		}
		
	}


