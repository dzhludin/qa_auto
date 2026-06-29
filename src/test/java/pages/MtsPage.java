package pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class MtsPage {

    private WebDriver driver;

    public MtsPage(WebDriver driver) {
        this.driver = driver;
        PageFactory.initElements(driver, this);
    }

    @FindBy(css = ".pay__wrapper > h2")
    private WebElement blockTitle;

    @FindBy(css = ".pay__partners img[alt='Visa']")
    private WebElement visaLogo;

    @FindBy(css = ".pay__partners img[alt='Verified By Visa']")
    private WebElement verifiedByVisaLogo;

    @FindBy(css = ".pay__partners img[alt='MasterCard']")
    private WebElement masterCardLogo;

    @FindBy(css = ".pay__partners img[alt='MasterCard Secure Code']")
    private WebElement masterCardSecureLogo;

    @FindBy(css = ".pay__partners img[alt='Белкарт']")
    private WebElement belkartLogo;

    @FindBy(css = ".pay__wrapper > a[href='/help/poryadok-oplaty-i-bezopasnost-internet-platezhey/']")
    private WebElement moreInfoLink;

    @FindBy(id = "connection-phone")
    private WebElement phoneInput;

    @FindBy(id = "connection-sum")
    private WebElement amountInput;

    @FindBy(id = "connection-email")
    private WebElement emailInput;

    @FindBy(css = "#pay-connection button[type='submit']")
    private WebElement continueButton;

    @FindBy(css = "iframe[src*='bepaid']")
    private WebElement bePaidIframe;

    public String getTitleText() {
        return blockTitle.getText()
                .replace("\n", " ")
                .trim();
    }

    public boolean isVisaDisplayed() {
        return visaLogo.isDisplayed();
    }

    public boolean isVerifiedByVisaDisplayed() {
        return verifiedByVisaLogo.isDisplayed();
    }

    public boolean isMasterCardDisplayed() {
        return masterCardLogo.isDisplayed();
    }

    public boolean isMasterCardSecureDisplayed() {
        return masterCardSecureLogo.isDisplayed();
    }

    public boolean isBelkartDisplayed() {
        return belkartLogo.isDisplayed();
    }

    public void clickMoreInfo() {
        moreInfoLink.click();
    }

    public void fillPhone(String phone) {
        phoneInput.clear();
        phoneInput.sendKeys(phone);
    }

    public void fillAmount(String amount) {
        amountInput.clear();
        amountInput.sendKeys(amount);
    }

    public void fillEmail(String email) {
        emailInput.clear();
        emailInput.sendKeys(email);
    }

    public void clickContinue() {

        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));

        WebElement button = wait.until(
                ExpectedConditions.elementToBeClickable(continueButton)
        );

        button.click();
    }

    public boolean isContinueTriggered() {

        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));

        return wait.until(driver ->
                bePaidIframe.isDisplayed()
        );
    }
}