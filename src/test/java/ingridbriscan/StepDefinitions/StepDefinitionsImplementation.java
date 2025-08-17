package ingridbriscan.StepDefinitions;

import java.io.IOException;
import java.util.List;

import ingridbriscan.DTO.RegistrationData;
import ingridbriscan.Data.FakerRegistrationDataProvider;
import ingridbriscan.pageObjects.*;
import org.openqa.selenium.WebElement;
import org.testng.Assert;

import ingridbriscan.TestComponents.BaseTest;
import io.cucumber.java.en.And;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

public class StepDefinitionsImplementation extends BaseTest{

	private  LandingPage landingPage;
	private  ProductCatalogue productCatalogue;
	private  ConfirmationPage confirmationPage;
    private  RegisterPage registerPage;
    private  RegistrationData registrationData;
    private CheckoutPage checkoutPage;
	
	@Given("I landed on the Ecommerce page")
	public void ILandedOnTheEcommercepage() throws IOException
	{
		landingPage = launchApplication();
	}
	
	@Given("^Logged in with (.+) and (.+)$")
	public void LoggedInWithEmailAndPassword(String email, String password)
	{
		this.productCatalogue = this.landingPage.loginApplication(email, password);
	}
	
	@When("^I add the (.+) to cart$")
	public void IaddtheproductNametocart(String productName) throws InterruptedException
	{
		List<WebElement> products = this.productCatalogue.getProductList();
		this.productCatalogue.addProductToCart(productName);
	}

    @When("the product page is loaded the sign out button is visible")
    public void theproductpageisloadedthesignoutbuttonisvisible()
    {
        Assert.assertTrue(productCatalogue.isLoaded());
        Assert.assertTrue(productCatalogue.isSignOutVisible());
    }
	
	@And("^checkout (.+) and submit the order$")
	public void checkoutproductNameandsubmittheorder(String productName)
	{
		CartPage cartPage = productCatalogue.goToCartPage();
		
		Boolean match = cartPage.VerifyProductDisplay(productName);
		Assert.assertTrue(match);
		
		CheckoutPage checkoutpage = cartPage.goToCheckout();
		checkoutpage.selectCountry("india");
		confirmationPage = checkoutpage.submitOrder();
		
	}

    @And("I click on the sign out button")
    public void Iclickonthesignoutbutton()
    {
        productCatalogue.clickSignOut();
    }

    @And("^(.+) will be displayed$")
    public void logoutMessagewillbedisplayed(String logoutMessage)
    {
        String logoutPopup = landingPage.getLogoutMessage();

        Assert.assertTrue(logoutPopup.equalsIgnoreCase(logoutMessage));

        driver.close();
    }
	
	@Then("^(.+) is displayed on the confirmation page")
	public void confirmationMessageisdisplayedontheconfirmationpage(String confirmationMessage)
	{
		String confirmMessage = confirmationPage.getConfirmationMessage();
		Assert.assertTrue(confirmMessage.equalsIgnoreCase(confirmationMessage));
		
		driver.close();
	}
	
	@Then("^(.+) is displayed$")
	public void errorMessageisdisplayed(String errorMessage)
	{
		Assert.assertEquals(errorMessage, landingPage.getErrorMessage());
		driver.close();
	}

    @Then("I will be redirected to the login page where email and password fields are empty")
    public void Iwillberedirectedtotheloginpagewhereemailandpasswordfieldsareempty()
    {
        Assert.assertTrue(landingPage.isAtLandingPage());
        Assert.assertTrue(landingPage.areCredentialsEmpty());
        
    }

    @When("I click on the Register here link and fill out all fields with correct information")
    public void iClickOnTheRegisterHereLinkAndFillOutAllFieldsWithCorrectInformation() {
        this.registerPage = this.landingPage.clickRegisterLink(
                new FakerRegistrationDataProvider());
        this.registrationData = this.registerPage.fillFromInjectedPositive();
        this.registerPage.clickRegisterButton();
    }

    @Then("a new account will be created successfully")
    public void aNewAccountWillBeCreatedSuccessfully() {
        String expectedText = this.registerPage.accountCreatedSuccessfully();
        Assert.assertEquals(expectedText, "Account Created Successfully");
    }

    @And("I can successfully log into my account")
    public void iCanSuccessfullyLogIntoMyAccount() {
        this.landingPage = this.registerPage.clickLoginLinkAfterRegistration();
        this.productCatalogue = landingPage.loginApplication(registrationData.email, registrationData.password);
        Assert.assertTrue(productCatalogue.isLoaded());
        Assert.assertTrue(productCatalogue.isSignOutVisible());

    }
}
