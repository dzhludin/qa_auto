package tests;

import base.BaseTest;
import org.junit.jupiter.api.Test;
import pages.MtsPage;
import pages.PaymentPage;

import static org.junit.jupiter.api.Assertions.*;

public class MtsTests extends BaseTest {

    @Test
    public void checkBlockTitle() {

        MtsPage page = new MtsPage(driver);

        assertEquals(
                "ОНЛАЙН ПОПОЛНЕНИЕ БЕЗ КОМИССИИ",
                page.getBlockTitle().toUpperCase()
        );
    }

    @Test
    public void checkPaymentLogos() {

        MtsPage page = new MtsPage(driver);

        assertTrue(page.visaDisplayed());
        assertTrue(page.verifiedVisaDisplayed());
        assertTrue(page.masterCardDisplayed());
        assertTrue(page.secureCodeDisplayed());
        assertTrue(page.belkartDisplayed());
    }

    @Test
    public void checkMoreInfoLink() {

        MtsPage page = new MtsPage(driver);

        page.clickMoreInfo();

        assertTrue(driver.getCurrentUrl().contains("poryadok-oplaty"));
    }

    @Test
    public void checkConnectionPlaceholders() {

        MtsPage page = new MtsPage(driver);

        assertEquals("Номер телефона", page.getConnectionPhonePlaceholder());
        assertEquals("Сумма", page.getConnectionSumPlaceholder());
        assertEquals("E-mail для отправки чека", page.getConnectionEmailPlaceholder());
    }

    @Test
    public void checkHomeInternetPlaceholders() {

        MtsPage page = new MtsPage(driver);

        page.openInternetTab();

        assertEquals("Номер абонента", page.getInternetPhonePlaceholder());
        assertEquals("Сумма", page.getInternetSumPlaceholder());
        assertEquals("E-mail для отправки чека", page.getInternetEmailPlaceholder());
    }

    @Test
    public void checkInstalmentPlaceholders() {

        MtsPage page = new MtsPage(driver);

        page.openInstalmentTab();

        assertEquals("Номер счета на 44", page.getInstalmentAccountPlaceholder());
        assertEquals("Сумма", page.getInstalmentSumPlaceholder());
        assertEquals("E-mail для отправки чека", page.getInstalmentEmailPlaceholder());
    }

    @Test
    public void checkArrearsPlaceholders() {

        MtsPage page = new MtsPage(driver);

        page.openArrearsTab();

        assertEquals("Номер счета на 2073", page.getArrearsAccountPlaceholder());
        assertEquals("Сумма", page.getArrearsSumPlaceholder());
        assertEquals("E-mail для отправки чека", page.getArrearsEmailPlaceholder());
    }

    @Test
    public void checkPaymentForm() {

        MtsPage page = new MtsPage(driver);

        page.fillConnectionForm(
                "297777777",
                "100",
                "test@test.com"
        );

        page.clickContinue();

        PaymentPage payment = page.openPaymentPage();

        assertEquals(
                "100.00 BYN",
                payment.getAmount()
        );

        assertTrue(
                payment.getOrderDescription().contains("375297777777")
        );

        assertTrue(
                payment.getPayButtonText().contains("100.00 BYN")
        );

        assertEquals(
                "Номер карты",
                payment.getCardNumberPlaceholder()
        );

        assertEquals(
                "Имя и фамилия на карте",
                payment.getCardHolderPlaceholder()
        );

        assertEquals(
                "Срок действия",
                payment.getExpireDatePlaceholder()
        );

        assertEquals(
                "CVC",
                payment.getCvcPlaceholder()
        );

        assertTrue(payment.visaDisplayed());
        assertTrue(payment.masterCardDisplayed());
        assertTrue(payment.belkartDisplayed());
    }
}