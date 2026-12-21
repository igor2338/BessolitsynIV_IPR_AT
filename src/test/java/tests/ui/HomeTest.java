package tests.ui;

import com.codeborne.selenide.Configuration;
import io.qameta.allure.Description;
import io.qameta.allure.Owner;
import locators.iu.HomeLocators;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;
import pages.HomePage;

import java.time.Duration;

@Owner("Бессолицын Игорь")
public class HomeTest extends BaseTest {

    private WebDriver driver;
    private HomePage homePage;

    @BeforeMethod
    public void setUp() {
        driver = new ChromeDriver();
        Configuration.headless = true;
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));
        homePage = new HomePage(driver);
    }

    @AfterMethod
    public void tearDown() {
        if (driver != null) {
            driver.quit();
        }
    }

    @Test(testName = "Проверка открытия главной страницы",
            description = "Проверка открытия главной страницы")
    @Description("Проверка открытия главной страницы")
    public void logInButtonIsDisplayedTest() {
        homePage.open();
        Assert.assertTrue(homePage.isButtonLogInVisible(),
                "после открытия главной страницы должна отобразиться кнопка LogIn ");
    }

    @Test(testName = "Проверка наличия вкладки Features",
            description = "Проверка наличия вкладки Features")
    @Description("Проверка наличия вкладки Features")
    public void featuresTabIsDisplayedTest() {
        homePage.open();
        Assert.assertTrue(homePage.isFeaturesTabVisible(),
                "после открытия главной страницы должна отобразиться кнопка Features ");
    }

    @Test(testName = "Проверка наличия вкладки Solutions",
            description = "Проверка наличия вкладки Solutions")
    @Description("Проверка наличия вкладки Solutions")
    public void solutionsTabIsDisplayedTest() {
        homePage.open();
        Assert.assertTrue(homePage.isSolutionsTabVisible(),
                "после открытия главной страницы должна отобразиться кнопка Solutions ");
    }

    @Test(testName = "Проверка наличия вкладки Plans",
            description = "Проверка наличия вкладки Plans")
    @Description("Проверка наличия вкладки Plans")
    public void plansTabIsDisplayedTest() {
        homePage.open();
        Assert.assertTrue(homePage.isPlansTabVisible(),
                "после открытия главной страницы должна отобразиться кнопка Plans ");
    }

    @Test(testName = "Проверка наличия вкладки Resources",
            description = "Проверка наличия вкладки Resources")
    @Description("Проверка наличия вкладки Resources")
    public void resourcesTabIsDisplayedTest() {
        homePage.open();
        Assert.assertTrue(homePage.isResourcesTabVisible(),
                "после открытия главной страницы должна отобразиться кнопка Resources ");
    }

    @Test(testName = "Проверка наличия вкладки Pricing",
            description = "Проверка наличия вкладки Pricing")
    @Description("Проверка наличия вкладки Pricing")
    public void pricingTabIsDisplayedTest() {
        homePage.open();
        Assert.assertTrue(homePage.isPricingTabVisible(),
                "после открытия главной страницы должна отобразиться кнопка Pricing ");
    }

    @Test(testName = "Проверка всплывающего окна вкладки Features",
            description = "Проверка всплывающего окна вкладки Features")
    @Description("Проверка всплывающего окна вкладки Features")
    public void featuresTabsClickTest() {
        homePage.open();
        homePage.clickFeaturesTab();
        Assert.assertTrue(homePage.isPopUpFeaturesTabVisible(),
                "после клика по вкладке Features должно отобразиться окно");
    }

    @Test(testName = "Проверка всплывающего окна вкладки Solutions",
            description = "Проверка всплывающего окна вкладки Solutions")
    @Description("Проверка всплывающего окна вкладки Solutions")
    public void solutionsTabsClickTest() {
        homePage.open();
        homePage.clickSolutionsTab();
        Assert.assertTrue(homePage.isPopUpSolutionsTabVisible(),
                "после клика по вкладке Solutions должно отобразиться окно ");
    }

    @Test(testName = "Проверка всплывающего окна вкладки Plans",
            description = "Проверка всплывающего окна вкладки Plans")
    @Description("Проверка всплывающего окна вкладки Plans")
    public void plansTabsClickTest() {
        homePage.open();
        homePage.clickPlansTab();
        Assert.assertTrue(homePage.isPopUpPlansTabVisible(),
                "после клика по вкладке Plans должно отобразиться окно ");
    }

    @Test(testName = "Проверка всплывающего окна вкладки Resources",
            description = "Проверка всплывающего окна вкладки Resources")
    @Description("Проверка всплывающего окна вкладки Resources")
    public void resourcesTabsClickTest() {
        homePage.open();
        homePage.clickResourcesTab();
        Assert.assertTrue(homePage.isPopUpResourcesTabVisible(),
                "после клика по вкладке Resources должно отобразиться окно ");
    }

    @Test(testName = "Проверка всплывающего окна вкладки Pricing",
            description = "Проверка всплывающего окна вкладки Pricing")
    @Description("Проверка всплывающего окна вкладки Pricing")
    public void pricingTabsClickTest() {
        homePage.open();
        homePage.clickPricingTab();
        String expected = HomeLocators.expected;
        Assert.assertEquals(homePage.currentUrl(), expected, "после клика по Pricing URL должен быть /pricing");
    }

    @Test(testName = "Проверка подложки в поле для email",
            description = "Проверка подложки в поле для email")
    @Description("Проверка подложки в поле для email")
    public void placeholderCheckTest() {
        homePage.open();
        Assert.assertTrue(homePage.isPlaceholderVisible(),
                "после открытия главной страницы в поле email должен отобразиться плейсхолдер ");
    }
}