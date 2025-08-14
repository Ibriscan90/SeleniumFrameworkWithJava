package ingridbriscan.StepDefinitions;

import java.io.IOException;
import java.util.List;

import org.openqa.selenium.WebElement;
import org.testng.Assert;

import ingridbriscan.TestComponents.BaseTest;
import ingridbriscan.pageObjects.CartPage;
import ingridbriscan.pageObjects.CheckoutPage;
import ingridbriscan.pageObjects.ConfirmationPage;
import ingridbriscan.pageObjects.LandingPage;
import ingridbriscan.pageObjects.ProductCatalogue;
import io.cucumber.java.en.And;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

public class StepDefinitionsImplementation extends BaseTest{
	
	//declare objects globally to be able to pass them between steps
	public LandingPage landingPage;
	public ProductCatalogue productCatalogue;
	public ConfirmationPage confirmationpage;
	
	@Given("I landed on the Ecommerce page")
	public void I_landed_on_the_Ecommerce_page() throws IOException
	{
		landingPage = launchApplication();
	}
	
	@Given("^Logged in with (.+) and (.+)$")
	public void Logged_in_with_email_and_password(String email, String password)
	{
		productCatalogue = landingPage.loginApplication(email, password);
	}
	
	@When("^I add the (.+) to cart$")
	public void I_add_the_productName_to_cart(String productName) throws InterruptedException
	{
		List<WebElement> products = productCatalogue.getProductList();			
		productCatalogue.addProductToCart(productName);
	}
	
	@And("^checkout (.+) and submit the order$")
	public void checkout_productName_and_submit_the_order(String productName)
	{
		CartPage cartPage = productCatalogue.goToCartPage();
		
		Boolean match = cartPage.VerifyProductDisplay(productName);
		Assert.assertTrue(match);
		
		CheckoutPage checkoutpage = cartPage.goToCheckout();
		checkoutpage.selectCountry("india");
		confirmationpage = checkoutpage.submitOrder();
		
	}
	
	@Then("^(.+) is displayed on the confirmation page")
	public void confirmationMessage_is_displayed_on_the_confirmation_page(String confirmationMessage)
	{
		String confirmMessage = confirmationpage.getConfirmationMessage();
		
		Assert.assertTrue(confirmMessage.equalsIgnoreCase(confirmationMessage));
		
		driver.close();
	}
	
	@Then("^(.+) is displayed$")
	public void errorMessage_is_displayed(String errorMessage)
	{
		Assert.assertEquals(errorMessage, landingPage.getErrorMessage());
		driver.close();
	}

}
