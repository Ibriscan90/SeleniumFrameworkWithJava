package ingridbriscan.AbstractComponents;

import java.time.Duration;

import com.aventstack.extentreports.util.Assert;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.TimeoutException; // added
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import ingridbriscan.pageObjects.CartPage;
import ingridbriscan.pageObjects.OrderPage;

public class AbstractComponents {
	
	WebDriver driver;

	public AbstractComponents(WebDriver driver) {
		
		this.driver = driver;
		PageFactory.initElements(driver, this);
		
	}
	
	@FindBy(css = "[routerlink*='cart']")
	WebElement cartHeader;
	
	@FindBy(css = "[routerlink*='myorders']")
	WebElement orderHeader;

    @FindBy(xpath="//button[normalize-space()='Sign Out']")
    WebElement signOutButton;

    public boolean isSignOutVisible() {
        try {
            waitForWebElementToAppear(signOutButton);
            return signOutButton.isDisplayed();
        } catch (TimeoutException e) {
            return false;
        }
    }

    // convenience: click shared Sign Out button
    public void clickSignOut() {
        waitForWebElementToAppear(signOutButton);
        signOutButton.click();
    }

	public void waitForElementToAppear(By findBy) {

		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(8));
		wait.until(ExpectedConditions.visibilityOfElementLocated(findBy));

	}
	
	public void waitForWebElementToAppear(WebElement findBy) {

		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(8));
		wait.until(ExpectedConditions.visibilityOf(findBy));

	}
	
	public CartPage goToCartPage()
	{
		cartHeader.click();
		CartPage cartPage = new CartPage(driver);
		return cartPage;
	}
	
	public OrderPage goToOrdersPage()
	{
		orderHeader.click();
		OrderPage orderPage = new OrderPage(driver);
		return orderPage;
	}
	public void waitForElementToDisappear(WebElement ele) throws InterruptedException
	{
		Thread.sleep(1000);
//		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(2));
//		wait.until(ExpectedConditions.invisibilityOf(ele));

	}

    // Universal helper: wait for visibility and get text
    protected String getVisibleText(WebElement element) {
        waitForWebElementToAppear(element);
        return element.getText();
    }

    // Optional overload if you prefer passing a By
    protected String getVisibleText(By locator) {
        waitForElementToAppear(locator);
        return driver.findElement(locator).getText();
    }

    protected void clearFieldAndEnterData(WebElement element, String data)
    {
        element.clear();
        element.sendKeys(data);
    }

    protected void clickOnButton(WebElement element)
    {
        waitForWebElementToAppear(element);
        element.click();
    }




}
