package ingridbriscan.pageObjects;

import ingridbriscan.DTO.RegistrationDataProvider;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import ingridbriscan.AbstractComponents.AbstractComponents;

public class LandingPage extends AbstractComponents{

	WebDriver driver;
	
	public LandingPage(WebDriver driver)
	{
		//inherits driver from AbstractComponents parent class
		super(driver);
		//initialization
		this.driver=driver;
		PageFactory.initElements(driver, this);
		
	}
	
	@FindBy(id="userEmail")
	private WebElement userEmail;
	
	@FindBy(id="userPassword")
	private WebElement passwordEle;
	
	@FindBy(id="login")
	private WebElement submit;
	
	@FindBy(css="[class*='flyInOut']")
	private WebElement errorMessage;

    @FindBy(css=".forgot-password-link")
    private WebElement forgotPasswordLink;

    @FindBy(css=".login-wrapper-footer-text")
    private WebElement registerLink;

    @FindBy(css = "[class*='flyInOut']")
    private WebElement logoutMessage;



    //log into application and return product catalogue page
	public ProductCatalogue loginApplication(String email,String password)
	{
		userEmail.sendKeys(email);
		passwordEle.sendKeys(password);
		submit.click();
		ProductCatalogue productCatalogue = new ProductCatalogue(driver);
		return productCatalogue;
				
	}
	
	//get error message popup text
	public String getErrorMessage()
	{
		//waitForWebElementToAppear(errorMessage);
		//return errorMessage.getText();
        return getVisibleText(errorMessage);
	}

    public String getLogoutMessage()
    {
        //waitForWebElementToAppear(errorMessage);
        //return errorMessage.getText();
        return getVisibleText(logoutMessage);
    }
	
	//go to website
	public void goTo()
	{
		driver.get("https://rahulshettyacademy.com/client/");
	}

    public boolean isAtLandingPage() {
        waitForWebElementToAppear(userEmail);
        return userEmail.isDisplayed() && submit.isDisplayed();
    }

    // verify both email and password inputs are empty
    public boolean areCredentialsEmpty() {
        waitForWebElementToAppear(userEmail);
        waitForWebElementToAppear(passwordEle);
        String emailVal = userEmail.getAttribute("value");
        String passVal = passwordEle.getAttribute("value");
        return (emailVal == null || emailVal.isEmpty()) && (passVal == null || passVal.isEmpty());
    }

    public RegisterPage clickForgotPasswordLink() {
        waitForWebElementToAppear(forgotPasswordLink);
        forgotPasswordLink.click();
        return new RegisterPage(driver);
    }

    public RegisterPage clickRegisterLink() {
        waitForWebElementToAppear(registerLink);
        registerLink.click();
        return new RegisterPage(driver);
    }


    public RegisterPage clickRegisterLink(RegistrationDataProvider provider) {
        waitForWebElementToAppear(registerLink);
        registerLink.click();
        return new RegisterPage(driver).setDataProvider(provider);
    }


}