package ingridbriscan.tests;

import java.io.File;
import java.io.IOException;
import java.util.HashMap;
import java.util.List;

import org.apache.commons.io.FileUtils;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.testng.Assert;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

import ingridbriscan.TestComponents.BaseTest;
import ingridbriscan.pageObjects.CartPage;
import ingridbriscan.pageObjects.CheckoutPage;
import ingridbriscan.pageObjects.ConfirmationPage;
import ingridbriscan.pageObjects.OrderPage;
import ingridbriscan.pageObjects.ProductCatalogue;

public class SubmitOrderTest extends BaseTest {
		
	String productName = "ZARA COAT 3";	
	
		@Test(dataProvider="getData", groups={"Purchase"})		
		public void submitOrder(HashMap<String, String> input) throws IOException, InterruptedException
		{
			ProductCatalogue productCatalogue = landingPage.loginApplication(input.get("email"), input.get("password"));
			
			List<WebElement> products = productCatalogue.getProductList();			
			productCatalogue.addProductToCart(input.get("product"));
			CartPage cartPage = productCatalogue.goToCartPage();
			
			Boolean match = cartPage.VerifyProductDisplay(input.get("product"));
			Assert.assertTrue(match);
			
			CheckoutPage checkoutpage = cartPage.goToCheckout();
			checkoutpage.selectCountry("india");
			ConfirmationPage confirmationpage = checkoutpage.submitOrder();
			
			String confirmMessage = confirmationpage.getConfirmationMessage();
			
			Assert.assertTrue(confirmMessage.equalsIgnoreCase("Thankyou for the order."));
			
		}
		
		//to verify if the zara coat 3 appears in the orders page
		@Test(dependsOnMethods= {"submitOrder"})
		public void OrderHistoryTest(HashMap<String, String> input)
		{
			ProductCatalogue productCatalogue = landingPage.loginApplication(input.get("email"), input.get("password"));
			OrderPage orderPage = productCatalogue.goToOrdersPage();
			Assert.assertTrue(orderPage.verifyOrderDisplay(productName));
		}
		
		@DataProvider
		public Object[][] getData() throws IOException
		{
		
			List<HashMap<String,String>> data = getJsonDataToMap(System.getProperty("user.dir")+"//src//test//java//ingridbriscan//data//PurchaseOrder.json");
			return new Object[][]  {{data.get(0)}, {data.get(1) } };
			
		}
		
		
}		

