package tests.ui;

import com.codeborne.selenide.Configuration;
import com.codeborne.selenide.WebDriverRunner;
import io.qameta.allure.Description;
import io.qameta.allure.Owner;
import org.testng.Assert;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;
import pages.HomePage;

@Owner("Бессолицын Игорь")
public class HomeTest extends BaseTest {

    private static HomePage homePage;

    @BeforeClass
    void setup() {
        Configuration.headless = true;
        homePage = new HomePage();
        homePage.openHomePage();
    }

    @DataProvider
    public Object[][] popupData() {
        return new Object[][]{{"Features"}, {"Solutions"}, {"Plans"}, {"Resources"}
        };
    }

    @Test(testName = "Проверка открытия главной страницы", priority = 1,
            description = "Проверка открытия главной страницы")
    @Description("Проверка открытия главной страницы")
    public void openLoginPageTest() {
        homePage.isHomePageOpened();
    }

    @Test(testName = "Проверка наличия вкладок главной страницы", priority = 2,
            description = "Проверка наличия вкладок главной страницы")
    @Description("Проверка наличия вкладок главной страницы")
    public void checkTabElementsTest() {
        homePage.checkMainMenuTabs();
    }

    @Test(testName = "Проверка наличия вкладки Pricing главной страницы", priority = 3,
            description = "Проверка наличия вкладки Pricing главной страницы")
    @Description("Проверка наличия вкладки Pricing главной страницы")
    public void checkTabElementPricingTest() {
        homePage.checkMainMenuTabsPricing();
    }

    @Test(testName = "Проверка всплывающего окна вкладок главной страницы", priority = 4,
            description = "Проверка всплывающего окна вкладок главной страницы")
    @Description("Проверка всплывающего окна вкладок главной страницы")
    public void openPopUpWindowTest() {
        homePage.openPopUpForTab();
    }

    @Test(dataProvider = "popupData", testName = "Проверка вкладок всплывающего окна главной страницы", priority = 5,
            description = "Проверка вкладок всплывающего окна главной страницы")
    @Description("Проверка всплывающего окна вкладок главной страницы")
    public void checkPopUpWindowTest(String tabName) {
        homePage.checkPopUpElementForTab(tabName);
    }

    @Test(testName = "Проверка кликабельности элемента Pricing", priority = 2,
            description = "Проверка кликабельности элемента Pricing")
    @Description("Проверка кликабельности элемента Pricing")
    public void clickPricingTest() {
        homePage.clickPricing();
        String expected = "https://trello.com/pricing";
        String actual = WebDriverRunner.getWebDriver().getCurrentUrl();
        Assert.assertTrue(actual.startsWith(expected), "Ожидали URL " + expected + ", а открыт " + actual);
    }

    @Test(testName = "Проверка подложки в поле для email (первое)", priority = 9,
            description = "Проверка подложки в поле для email(первое)")
    @Description("Проверка подложки в поле для email (первое)")
    public void checkFirstPlaceholderTest() {
        homePage.checkFirstEmailPlaceholder();
    }

    @Test(testName = "Проверка подложки в поле для email (второе)", priority = 10,
            description = "Проверка подложки в поле для email (второе)")
    @Description("Проверка подложки в поле для email (второе)")
    public void checkSecondPlaceholderTest() {
        homePage.checkSecondEmailPlaceholder();
    }
}
