package ingridbriscan.pageObjects;

import java.util.List;

import org.openqa.selenium.TimeoutException;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import ingridbriscan.AbstractComponents.AbstractComponents;

public class ProductCatalogue extends AbstractComponents {

	WebDriver driver;

	public ProductCatalogue(WebDriver driver) {
		// initialization
		super(driver);
		this.driver = driver;
		PageFactory.initElements(driver, this);

	}
	
	//list pf products on product catalogue page
	@FindBy(css = ".mb-3")
	private List<WebElement> products;
	
	//spinner element
	@FindBy(css = ".ng-animating")
	private WebElement spinner;

    @FindBy(xpath = "//section[@id='sidebar']/form/div")
    private List<WebElement> sidebarElements;


    private By sidebarElementsBy = By.xpath("//section[@id='sidebar']/form/div");
	private By productsBy = By.cssSelector(".mb-3");
	private By addToCart = By.cssSelector(".card-body button:last-of-type");
	private By toastMessage = By.cssSelector("#toast-container");

	public List<WebElement> getProductList() {
		waitForElementToAppear(productsBy);
		return products;
	}

    public List<WebElement> getSidebarElements() {
        waitForElementToAppear(sidebarElementsBy);
        return sidebarElements;
    }


    public WebElement getProductByName(String productName)
	{
		WebElement prod = getProductList().stream().filter(product->
		product.findElement(By.cssSelector("b")).getText().equals(productName)).findFirst().orElse(null);
		return prod;
	}
	
	
	public void addProductToCart(String productName) throws InterruptedException
	{
		WebElement prod = getProductByName(productName);
		prod.findElement(addToCart).click();
		waitForElementToAppear(toastMessage);
		waitForElementToDisappear(spinner);

	}

    public boolean isLoaded() {
        try {
            waitForElementToAppear(productsBy);
        } catch (TimeoutException e) {
            return false;
        }
        boolean hasProducts = products != null && !products.isEmpty();
        boolean hasSidebar;
        try {
            waitForElementToAppear(sidebarElementsBy);
            List<WebElement> items = driver.findElements(sidebarElementsBy);
            hasSidebar = items.stream().anyMatch(WebElement::isDisplayed);
            //hasSidebar =  sidebarElements!= null && !sidebarElements.isEmpty();
        } catch (TimeoutException e) {
            hasSidebar = false;
        }

        boolean hasSignOut = isSignOutVisible();
        return hasProducts && hasSidebar && hasSignOut;

    }


    }
