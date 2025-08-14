package ingridbriscan.tests;

import java.io.IOException;
import java.util.List;

import org.openqa.selenium.WebElement;
import org.testng.Assert;
import org.testng.annotations.Test;
//Add this line
import ingridbriscan.TestComponents.Retry;

import ingridbriscan.TestComponents.BaseTest;
import ingridbriscan.pageObjects.CartPage;
import ingridbriscan.pageObjects.CheckoutPage;
import ingridbriscan.pageObjects.ConfirmationPage;
import ingridbriscan.pageObjects.ProductCatalogue;

public class ErrorValidationsTest extends BaseTest {

	String productName = "ZARA COAT 3";	
	
	@Test(groups= {"ErrorHandling"},retryAnalyzer=Retry.class)
	public void LoginErrorValidation() throws IOException, InterruptedException {

	
		landingPage.loginApplication("anshika@gmail.com", "Iamki000");
		Assert.assertEquals("Incorrect email or password.", landingPage.getErrorMessage());

	}
		
	@Test
	public void ProductErrorValidation() throws IOException, InterruptedException
	{

		ProductCatalogue productCatalogue = landingPage.loginApplication("ingridb@yahoo.com", "Ingridbriscan.90");
		List<WebElement> products = productCatalogue.getProductList();
		productCatalogue.addProductToCart(productName);
		CartPage cartPage = productCatalogue.goToCartPage();
		Boolean match = cartPage.VerifyProductDisplay("ZARA COAT 33");
		Assert.assertFalse(match);
		
	

	}
}		

