package tests;

import base.BaseTest;
import org.junit.jupiter.api.Test;
import pages.MtsPage;

import static org.junit.jupiter.api.Assertions.*;

public class MtsTests extends BaseTest {

    @Test
    public void checkBlockTitle() {
        MtsPage page = new MtsPage(driver);

        assertEquals(
                "ОНЛАЙН ПОПОЛНЕНИЕ БЕЗ КОМИССИИ",
                page.getTitleText().toUpperCase(),
                "Заголовок блока не совпадает"
        );
    }

    @Test
    public void checkPaymentLogos() {
        MtsPage page = new MtsPage(driver);

        assertTrue(page.isVisaDisplayed(), "Логотип Visa не отображается");
        assertTrue(page.isVerifiedByVisaDisplayed(), "Логотип Verified By Visa не отображается");
        assertTrue(page.isMasterCardDisplayed(), "Логотип MasterCard не отображается");
        assertTrue(page.isMasterCardSecureDisplayed(), "Логотип MasterCard Secure Code не отображается");
        assertTrue(page.isBelkartDisplayed(), "Логотип Белкарт не отображается");
    }

    @Test
    public void checkMoreInfoLink() {
        MtsPage page = new MtsPage(driver);

        page.clickMoreInfo();

        assertTrue(driver.getCurrentUrl()
                .contains("poryadok-oplaty-i-bezopasnost-internet-platezhey"));
    }

    @Test
    public void checkContinueButton() {

        MtsPage page = new MtsPage(driver);

        page.fillPhone("297777777");
        page.fillAmount("100");
        page.fillEmail("test@test.com");

        page.clickContinue();

        assertTrue(
                page.isContinueTriggered(),
                "После нажатия кнопки окно оплаты не открылось"
        );
    }
}