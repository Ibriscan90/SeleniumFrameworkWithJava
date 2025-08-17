package ingridbriscan.pageObjects;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import ingridbriscan.AbstractComponents.AbstractComponents;

public class ConfirmationPage extends AbstractComponents {
	
    CheckoutPage cp;
	WebDriver driver;

	public ConfirmationPage(WebDriver driver) {
		super(driver);
		this.driver = driver;
		PageFactory.initElements(driver, this);

	}
	
	//order confirmation message popup
	@FindBy(css = ".hero-primary")
	private WebElement confirmationMessage;
	
	//extract confirmation message from popup
	public String getConfirmationMessage()
	{
		cp = new CheckoutPage(driver);
		//return confirmationMessage.getText();
        return getVisibleText(confirmationMessage);
    }

}
