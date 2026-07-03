package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class PaymentPage {

    private final WebDriver driver;
    private final WebDriverWait wait;

    public PaymentPage(WebDriver driver) {

        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
    }

    private final By orderAmount =
            By.cssSelector(".pay-description__cost span");

    private final By orderDescription =
            By.cssSelector(".pay-description__text");

    private final By cardNumber =
            By.id("cc-number");

    private final By cardHolder =
            By.cssSelector("input[formcontrolname='holder']");

    private final By expireDate =
            By.cssSelector("input[formcontrolname='expirationDate']");

    private final By cvc =
            By.cssSelector("input[formcontrolname='cvc']");

    private final By payButton =
            By.cssSelector("button[type='submit'] span");

    private final By visaLogo =
            By.cssSelector("img[src*='visa-system']");

    private final By masterCardLogo =
            By.cssSelector("img[src*='mastercard-system']");

    private final By belkartLogo =
            By.cssSelector("img[src*='belkart-system']");

    private WebElement element(By locator) {

        return wait.until(
                ExpectedConditions.visibilityOfElementLocated(locator));
    }

    public String getAmount() {

        return element(orderAmount)
                .getText()
                .trim();
    }

    public String getOrderDescription() {

        return element(orderDescription)
                .getText()
                .replace("\n", " ")
                .trim();
    }

    public String getPayButtonText() {

        return element(payButton)
                .getText()
                .replace("\n", " ")
                .trim();
    }

    public String getCardNumberPlaceholder() {

        return element(cardNumber)
                .findElement(By.xpath("./following-sibling::label"))
                .getText()
                .trim();
    }

    public String getCardHolderPlaceholder() {

        return element(cardHolder)
                .findElement(By.xpath("./following-sibling::label"))
                .getText()
                .trim();
    }

    public String getExpireDatePlaceholder() {

        return element(expireDate)
                .findElement(By.xpath("./following-sibling::label"))
                .getText()
                .trim();
    }

    public String getCvcPlaceholder() {

        return element(cvc)
                .findElement(By.xpath("./following-sibling::label"))
                .getText()
                .trim();
    }

    public boolean visaDisplayed() {

        return element(visaLogo).isDisplayed();
    }

    public boolean masterCardDisplayed() {

        return element(masterCardLogo).isDisplayed();
    }

    public boolean belkartDisplayed() {

        return element(belkartLogo).isDisplayed();
    }
}