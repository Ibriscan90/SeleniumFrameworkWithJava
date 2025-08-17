package ingridbriscan.pageObjects;

import org.openqa.selenium.*;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.interactions.MoveTargetOutOfBoundsException;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import ingridbriscan.AbstractComponents.AbstractComponents;

import java.time.Duration;
import java.util.Arrays;
import java.util.List;

public class CheckoutPage extends AbstractComponents {

    private final WebDriver driver;
    private final WebDriverWait wait;

    public CheckoutPage(WebDriver driver) {
        super(driver);
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        PageFactory.initElements(driver, this);
    }

    // submit button
    @FindBy(css = ".action__submit")
    private WebElement submit;

    // select country dropdown
    @FindBy(css = "[placeholder='Select Country']")
    private WebElement country;

    // select country WebElement
    @FindBy(xpath = "(//button[contains(@class,'ta-item')])[2]")
    private WebElement selectCountry;

    // results dropdown from selectCountry interaction
    private final By results = By.cssSelector(".ta-results");

    // common overlays/spinners that can block clicks — adjust to your app
    private final List<By> overlays = Arrays.asList(
        By.cssSelector(".ng-animating"),
        By.cssSelector(".toast-container"),
        By.cssSelector(".cdk-overlay-backdrop"),
        By.cssSelector(".ngx-spinner-overlay"),
        By.cssSelector(".loading, [aria-busy='true']")
    );

    public void selectCountry(String countryName) {
        Actions a = new Actions(driver);
        a.sendKeys(country, countryName).build().perform();
        waitForElementToAppear(results);        // from AbstractComponents
        wait.until(ExpectedConditions.elementToBeClickable(selectCountry));
        selectCountry.click();
        waitForAnyOverlayToDisappear();         // settle UI after selection
    }

    // submit order and go to confirmation page
    public ConfirmationPage submitOrder() {
        waitForAnyOverlayToDisappear();
        WebElement clickable = wait.until(ExpectedConditions.elementToBeClickable(submit));
        //scrollIntoViewCenter(clickable);
        clickWithRetry(clickable, 3);
        return new ConfirmationPage(driver);
    }

    /* ------------------------- helpers ------------------------- */

    private void waitForAnyOverlayToDisappear() {
        for (By by : overlays) {
            try {
                wait.until(ExpectedConditions.invisibilityOfElementLocated(by));
            } catch (TimeoutException ignored) {
                // overlay not present or already gone
            }
        }
    }

    private void scrollIntoViewCenter(WebElement el) {
        try {
            ((JavascriptExecutor) driver)
                .executeScript("arguments[0].scrollIntoView({block:'center'});", el);
        } catch (JavascriptException ignored) { }
        sleep(100); // tiny pause lets layout settle, helps on CI
    }

    private void clickWithRetry(WebElement el, int attempts) {
        for (int i = 0; i < attempts; i++) {
            try {
                el.click();
                return;
            } catch (ElementClickInterceptedException | MoveTargetOutOfBoundsException e) {
                waitForAnyOverlayToDisappear();
                scrollIntoViewCenter(el);
                if (i == attempts - 1) {
                    // final attempt: JS click as last resort
                    ((JavascriptExecutor) driver).executeScript("arguments[0].click();", el);
                    return;
                }
                sleep(250);
            }
        }
    }

    private static void sleep(long ms) {
        try { Thread.sleep(ms); } catch (InterruptedException ignored) { }
    }
}
