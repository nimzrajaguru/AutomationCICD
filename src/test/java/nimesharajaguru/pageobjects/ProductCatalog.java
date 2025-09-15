package nimesharajaguru.pageobjects;

import java.util.List;

import org.openqa.selenium.By;
//import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import nimeshrajaguru.AbstractConponents.AbstractComponents;

public class ProductCatalog  extends AbstractComponents{

	WebDriver driver;
	
	public ProductCatalog(WebDriver driver) {
		super(driver);
		//this.driver = driver;
		
		PageFactory.initElements(driver, this);
		
	}
	
	//List <WebElement> products =  driver.findElements(By.cssSelector(".mb-3"));
	
	@FindBy(css = ".mb-3")
	List <WebElement> products;
	
	@FindBy(css = ".ng-animating")
	WebElement spinner;
	
	
	By productsBy = By.cssSelector(".mb-3");
	By addToCart = By.cssSelector(".card-body button:last-of-type");
	By toastMessage = By.cssSelector("#tost-container");
	
	
	public List<WebElement> getProductCatalog() {
		
		waitForElementsToAppear(productsBy);
		
		return products;
		
	}
	
	public WebElement getProductByName(String prodname) {
		
		
		WebElement prod = getProductCatalog().stream().filter(product -> 
		product.findElement(By.cssSelector("b")).getText().equals(prodname)).findFirst().orElse(null);
		
		return prod;
		
	}

	public void addProdToCart(String prodname) {
		
		WebElement prod = getProductByName(prodname);
		prod.findElement(addToCart).click();
		waitForElementsToAppear(toastMessage);
		waitForElementsToDisappear(spinner);
		
		
	}
	
	
}
