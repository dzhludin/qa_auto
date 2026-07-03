package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class MtsPage {

    private final WebDriver driver;
    private final WebDriverWait wait;

    public MtsPage(WebDriver driver) {

        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));

        acceptCookies();
    }

    private final By cookieButton =
            By.id("cookie-agree");

    private final By blockTitle =
            By.cssSelector(".pay__wrapper h2");

    private final By paymentDropdown =
            By.cssSelector("button.select__header");

    private final By selectedPaymentType =
            By.cssSelector("button.select__header span.select__now");

    private final By moreInfoLink =
            By.cssSelector("a[href*='poryadok-oplaty']");

    private final By visaLogo =
            By.cssSelector("img[alt='Visa']");

    private final By verifiedVisaLogo =
            By.cssSelector("img[alt='Verified By Visa']");

    private final By masterCardLogo =
            By.cssSelector("img[alt='MasterCard']");

    private final By masterCardSecureLogo =
            By.cssSelector("img[alt='MasterCard Secure Code']");

    private final By belkartLogo =
            By.cssSelector("img[alt='Белкарт']");

    private final By connectionPhone =
            By.id("connection-phone");

    private final By connectionSum =
            By.id("connection-sum");

    private final By connectionEmail =
            By.id("connection-email");

    private final By connectionButton =
            By.cssSelector("#pay-connection button");

    private final By internetPhone =
            By.id("internet-phone");

    private final By internetSum =
            By.id("internet-sum");

    private final By internetEmail =
            By.id("internet-email");

    private final By instalmentAccount =
            By.id("score-instalment");

    private final By instalmentSum =
            By.id("instalment-sum");

    private final By instalmentEmail =
            By.id("instalment-email");

    private final By arrearsAccount =
            By.id("score-arrears");

    private final By arrearsSum =
            By.id("arrears-sum");

    private final By arrearsEmail =
            By.id("arrears-email");

    private final By paymentFrame =
            By.cssSelector("iframe.payment-widget-iframe");

    private WebElement element(By locator) {

        return wait.until(
                ExpectedConditions.visibilityOfElementLocated(locator));
    }

    private void click(By locator) {

        wait.until(
                        ExpectedConditions.elementToBeClickable(locator))
                .click();
    }

    private void type(By locator, String value) {

        WebElement field = element(locator);

        field.clear();
        field.sendKeys(value);
    }

    private String placeholder(By locator) {

        return element(locator)
                .getAttribute("placeholder");
    }

    private void acceptCookies() {

        try {

            click(cookieButton);

        } catch (Exception ignored) {

        }
    }

    public String getBlockTitle() {

        return element(blockTitle)
                .getText()
                .replace("\n", " ")
                .trim();
    }

    public boolean visaDisplayed() {
        return element(visaLogo).isDisplayed();
    }

    public boolean verifiedVisaDisplayed() {
        return element(verifiedVisaLogo).isDisplayed();
    }

    public boolean masterCardDisplayed() {
        return element(masterCardLogo).isDisplayed();
    }

    public boolean secureCodeDisplayed() {
        return element(masterCardSecureLogo).isDisplayed();
    }

    public boolean belkartDisplayed() {
        return element(belkartLogo).isDisplayed();
    }

    public void clickMoreInfo() {

        click(moreInfoLink);
    }

    private void selectPaymentType(String paymentType) {

        click(paymentDropdown);

        By option = By.xpath(
                "//p[@class='select__option' and normalize-space()='" + paymentType + "']"
        );

        click(option);

        wait.until(
                ExpectedConditions.textToBe(
                        selectedPaymentType,
                        paymentType
                )
        );
    }

    public void openConnectionTab() {

        selectPaymentType("Услуги связи");
    }

    public void openInternetTab() {

        selectPaymentType("Домашний интернет");
    }

    public void openInstalmentTab() {

        selectPaymentType("Рассрочка");
    }

    public void openArrearsTab() {

        selectPaymentType("Задолженность");
    }

    public String getConnectionPhonePlaceholder() {
        return placeholder(connectionPhone);
    }

    public String getConnectionSumPlaceholder() {
        return placeholder(connectionSum);
    }

    public String getConnectionEmailPlaceholder() {
        return placeholder(connectionEmail);
    }

    public String getInternetPhonePlaceholder() {
        return placeholder(internetPhone);
    }

    public String getInternetSumPlaceholder() {
        return placeholder(internetSum);
    }

    public String getInternetEmailPlaceholder() {
        return placeholder(internetEmail);
    }

    public String getInstalmentAccountPlaceholder() {
        return placeholder(instalmentAccount);
    }

    public String getInstalmentSumPlaceholder() {
        return placeholder(instalmentSum);
    }

    public String getInstalmentEmailPlaceholder() {
        return placeholder(instalmentEmail);
    }

    public String getArrearsAccountPlaceholder() {
        return placeholder(arrearsAccount);
    }

    public String getArrearsSumPlaceholder() {
        return placeholder(arrearsSum);
    }

    public String getArrearsEmailPlaceholder() {
        return placeholder(arrearsEmail);
    }

    public void enterPhone(String phone) {
        type(connectionPhone, phone);
    }

    public void enterSum(String sum) {
        type(connectionSum, sum);
    }

    public void enterEmail(String email) {
        type(connectionEmail, email);
    }

    public void fillConnectionForm(String phone,
                                   String sum,
                                   String email) {

        enterPhone(phone);
        enterSum(sum);
        enterEmail(email);
    }

    public void clickContinue() {

        click(connectionButton);
    }

    public PaymentPage openPaymentPage() {

        wait.until(
                ExpectedConditions.frameToBeAvailableAndSwitchToIt(paymentFrame)
        );

        return new PaymentPage(driver);
    }
}