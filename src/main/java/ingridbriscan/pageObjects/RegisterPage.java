package ingridbriscan.pageObjects;

import ingridbriscan.AbstractComponents.AbstractComponents;
import ingridbriscan.DTO.RegistrationData;
import ingridbriscan.DTO.RegistrationDataProvider;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.Select;

import java.util.List;


public class RegisterPage extends AbstractComponents {

    WebDriver driver;
    private RegistrationDataProvider dataProvider;
    LandingPage landingPage;


    public RegisterPage(WebDriver driver) {
        super(driver);
        this.driver = driver;
        PageFactory.initElements(driver, this);

    }

    @FindBy(id = "firstName")
    private WebElement firstName;

    @FindBy(id = "lastName")
    private WebElement lastName;

    @FindBy(id = "userEmail")
    private WebElement userEmail;

    @FindBy(id = "userMobile")
    private WebElement phoneNumber;

    // dropdown control (single element)
    @FindBy(css = "[formcontrolname='occupation']")
    private WebElement occupationControl;

    @FindBy(css = "input[type='radio'][value$='Male']")
    private WebElement radioMale;

    @FindBy(css = "input[type='radio'][value$='Female']")
    private WebElement radioFemale;

    @FindBy(id = "userPassword")
    private WebElement userPassword;

    @FindBy(id = "confirmPassword")
    private WebElement confirmPassword;

    @FindBy(xpath = "//div[contains(text(),'I am 18 year or Older')]/preceding-sibling::div//input[@type='checkbox']")
    private WebElement checkbox18;

    @FindBy(id = "login")
    private WebElement registerButton;

    @FindBy(xpath = "//h1[text()='Account Created Successfully']")
    private WebElement successMessage;

    @FindBy(css="[routerlink='/auth']")
    private WebElement loginLink;

    private By optionsPanel = By.cssSelector("[formcontrolname='occupation']");
    private By optionItems  = By.xpath("//select[@formcontrolname='occupation']/option[@class='ng-star-inserted']");

    public boolean isAtRegistrationPage() {
        waitForWebElementToAppear(userEmail);
        return userEmail.isDisplayed() && registerButton.isDisplayed();
    }

    public RegisterPage setDataProvider(RegistrationDataProvider provider) {
        this.dataProvider = provider;
        return this;
    }

    public RegistrationData fillFromInjectedPositive() {
        ensureProvider();
        RegistrationData d = dataProvider.randomPositive();
        fillFromData(d);
        return d;
    }

    public RegistrationData fillFromInjectedNegative() {
        ensureProvider();
        RegistrationData d = dataProvider.randomNegative();
        fillFromData(d);
        return d;
    }

    private void ensureProvider() {
        if (this.dataProvider == null) {
            throw new IllegalStateException("RegistrationDataProvider not set. Call setDataProvider(...) first.");
        }
    }

    public void fillFromData(RegistrationData d) {
        clearFieldAndEnterData(firstName,d.first);
        clearFieldAndEnterData(lastName,d.last);
        clearFieldAndEnterData(userEmail,d.email);
        clearFieldAndEnterData(phoneNumber,d.phone);
        clearFieldAndEnterData(userPassword,d.password);
        clearFieldAndEnterData(confirmPassword,d.confirmPw);
        selectRandomOccupation();

        if (d.is18) {
            try { if (!checkbox18.isSelected()) checkbox18.click(); } catch (Exception ignored) {}
        } else {
            try { if (checkbox18.isSelected()) checkbox18.click(); } catch (Exception ignored) {}
        }

        if ("male".equalsIgnoreCase(d.gender)) {
            radioMale.click();
        } else if ("female".equalsIgnoreCase(d.gender)) {
            radioFemale.click();
        }
    }

    public String selectRandomOccupation() {
        waitForWebElementToAppear(occupationControl);
        String tag = occupationControl.getTagName();

        // Always click to ensure any custom dropdown panel opens.
        try { occupationControl.click(); } catch (Exception ignored) {}

        if ("select".equalsIgnoreCase(tag)) {
            // Native <select>: pick a random valid non-empty, non-disabled option
            Select sel = new Select(occupationControl);
            List<WebElement> options = sel.getOptions();
            List<WebElement> valid = options.stream()
                    .filter(o -> {
                        String val = o.getAttribute("value");
                        boolean disabled = Boolean.parseBoolean(o.getAttribute("disabled"));
                        String txt = o.getText() == null ? "" : o.getText().trim();
                        return !disabled && txt.length() > 0 && val != null && !val.trim().isEmpty();
                    })
                    .collect(java.util.stream.Collectors.toList());

            if (valid.isEmpty()) {
                throw new IllegalStateException("No selectable occupations found in <select>.");
            }
            WebElement choice = valid.get(java.util.concurrent.ThreadLocalRandom.current().nextInt(valid.size()));
            String chosenText = choice.getText().trim();
            sel.selectByVisibleText(chosenText);
            return chosenText;
        }

        // Custom dropdown: read visible items from the rendered panel
        // If your UI renders options in a specific container, adjust optionItems/optionsPanel accordingly.
        try { waitForElementToAppear(optionsPanel); } catch (Exception ignored) {}
        List<WebElement> items = driver.findElements(optionItems);
        List<WebElement> valid = items.stream()
                .filter(e -> {
                    String txt = e.getText() == null ? "" : e.getText().trim();
                    boolean visible = false;
                    try { visible = e.isDisplayed(); } catch (Exception ignored2) {}
                    return visible && !txt.isEmpty();
                })
                .collect(java.util.stream.Collectors.toList());

        if (valid.isEmpty()) {
            throw new IllegalStateException("No selectable occupations found in custom dropdown. Check optionItems locator.");
        }

        WebElement choice = valid.get(java.util.concurrent.ThreadLocalRandom.current().nextInt(valid.size()));
        String chosenText = choice.getText().trim();
        choice.click();
        return chosenText;
    }


    public String accountCreatedSuccessfully() {
        return getVisibleText(successMessage);

    }
    public LandingPage clickLoginLinkAfterRegistration() {
        waitForWebElementToAppear(loginLink);
        loginLink.click();
        return new LandingPage(driver);
    }

    public void clickRegisterButton() {
        clickOnButton(registerButton);
    }

}
