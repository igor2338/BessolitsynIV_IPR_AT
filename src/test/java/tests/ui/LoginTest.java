package tests.ui;

import flow.HomeFlow;
import flow.LoginFlow;
import framework.WebDriverFactory;
import io.qameta.allure.Description;
import io.qameta.allure.Owner;
import locators.iu.LoginLocators;
import org.openqa.selenium.WebDriver;
import org.testng.Assert;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;
import pages.HomePage;
import pages.LoginPage;

@Owner("Бессолицын Игорь")
public class LoginTest extends BaseTest {

    private WebDriver driver;
    private HomePage homePage;
    private LoginPage loginPage;
    private HomeFlow homeFlow;
    private LoginFlow loginFlow;

    @BeforeMethod
    public void setUp() {
        driver = WebDriverFactory.createChrome();
        homePage = new HomePage(driver);
        loginPage = new LoginPage(driver);
        homeFlow = new HomeFlow(homePage);
        loginFlow = new LoginFlow(homePage, loginPage);
    }

    @AfterMethod
    public void tearDown() {
        if (driver != null) {
            driver.quit();
        }
    }

    @Test(testName = "Проверка открытия страницы авторизации",
            description = "Проверка открытия страницы авторизации")
    @Description("Проверка открытия страницы авторизации")
    public void logInMessageIsDisplayedTest() {
        homeFlow.openLoginForm();
        Assert.assertTrue(loginPage.isLogInMessageVisible(),
                "после открытия страницы авторизации должно отобразиться сообщение ");
    }

    @Test(testName = "Проверка сообщения пустого email",
            description = "Проверка сообщения пустого email")
    @Description("Проверка сообщения пустого email")
    public void checkEmailEmptyTest() {
        homeFlow.openLoginForm();
        loginFlow.enterEmailAndClickContinue(LoginLocators.valueEmptyMail);
        Assert.assertTrue(loginPage.isErrorMessageEmptyEmailVisible(),
                "после открытия страницы авторизации должно отобразиться поле для ввода email ");
    }

    @Test(testName = "Проверка текста сообщения пустого email",
            description = "Проверка текста сообщения пустого email")
    @Description("Проверка текста сообщения пустого email")
    public void checkTextEmailEmptyTest() {
        homeFlow.openLoginForm();
        loginFlow.enterEmailAndClickContinue(LoginLocators.valueEmptyMail);
        Assert.assertEquals(loginPage.errorTextMessageEmptyEmail(), LoginLocators.errorEmptyMailText,
                "неверный текст сообщения об ошибке");
    }

    @Test(testName = "Проверка сообщения некорректного email",
            description = "Проверка сообщения некорректного email")
    @Description("Проверка сообщения некорректного email")
    public void checkEmailIncorrectTest() {
        homeFlow.openLoginForm();
        loginFlow.enterEmailAndClickContinue(LoginLocators.valueIncorrectMail);
        Assert.assertTrue(loginPage.isErrorMessageIncorrectEmailVisible(),
                "Страница авторазации. Не отобразилась сообщение о некорректном email ");
    }

    @Test(testName = "Проверка текста сообщения некорректного email",
            description = "Проверка текста сообщения некорректного email")
    @Description("Проверка текста сообщения некорректного email")
    public void checkTextEmailIncorrectTest() {
        homeFlow.openLoginForm();
        loginFlow.enterEmailAndClickContinue(LoginLocators.valueIncorrectMail);
        Assert.assertEquals(loginPage.errorTextMessageIncorrectEmail(), LoginLocators.errorIncorrectMailText,
                "неверный текст сообщения об ошибке");
    }

    @Test(testName = "Проверка чекбокса Запомнить меня",
            description = "Проверка чекбокса Запомнить меня")
    @Description("Проверка чекбокса Запомнить меня")
    public void checkCheckboxTest() {
        homeFlow.openLoginForm();
        Assert.assertTrue(loginPage.isNotCheckedElementCheckboxRemember(), "чекбокс «Remember» по умолчанию не должен быть отмечен");
        loginPage.clickElementCheckboxRemember();
        Assert.assertTrue(loginPage.isChecked(), "после клика чекбокс «Remember» должен быть отмечен");
    }

    @Test(testName = "Проверка наличия кнопки авторизации Passkey",
            description = "Проверка наличия кнопки авторизации Passkey")
    @Description("Проверка наличия кнопки авторизации Passkey")
    public void checkPasskeyButtonTest() {
        homeFlow.openLoginForm();
        Assert.assertTrue(loginPage.isPasskeyButtonSelectorVisible(),
                "Страница авторизации. Не отображается кнопка авторизации Passkey ");
    }

    @Test(testName = "Проверка наличия кнопки авторизации Google",
            description = "Проверка наличия кнопки авторизации Google")
    @Description("Проверка наличия кнопки авторизации Google")
    public void checkGoogleButtonTest() {
        homeFlow.openLoginForm();
        Assert.assertTrue(loginPage.isGoogleButtonSelectorVisible(),
                "Страница авторизации. Не отображается кнопка авторизации Google ");
    }

    @Test(testName = "Проверка наличия кнопки авторизации Microsoft",
            description = "Проверка наличия кнопки авторизации Microsoft")
    @Description("Проверка наличия кнопки авторизации Microsoft")
    public void checkMicrosoftButtonTest() {
        homeFlow.openLoginForm();
        Assert.assertTrue(loginPage.isMicrosoftButtonSelectorVisible(),
                "Страница авторизации. Не отображается кнопка авторизации Microsoft ");
    }

    @Test(testName = "Проверка наличия кнопки авторизации Apple",
            description = "Проверка наличия кнопки авторизации Apple")
    @Description("Проверка наличия кнопки авторизации Apple")
    public void checkAppleButtonTest() {
        homeFlow.openLoginForm();
        Assert.assertTrue(loginPage.isAppleButtonSelectorVisible(),
                "Страница авторизации. Не отображается кнопка авторизации Apple ");
    }

    @Test(testName = "Проверка наличия кнопки авторизации Slack",
            description = "Проверка наличия кнопки авторизации Slack")
    @Description("Проверка наличия кнопки авторизации Slack")
    public void checkSlackButtonTest() {
        homeFlow.openLoginForm();
        Assert.assertTrue(loginPage.isSlackButtonSelectorVisible(),
                "Страница авторизации. Не отображается кнопка авторизации Slack ");
    }

    @Test(testName = "Проверка функции Forgot Password",
            description = "Проверка функции Forgot Password")
    @Description("Проверка функции Forgot Password")
    public void checkForgotPassTest() {
        homeFlow.openLoginForm();
        Assert.assertTrue(loginPage.isResetPassVisible(),
                "Страница авторизации. Не отображается ссылка восставновления пароля");
        loginPage.clickResetPass();
        Assert.assertTrue(loginPage.isForgotPassVisible(),
                "Страница восстановления пароля. Не отображается кнопка Forgot Password ");
    }

    @Test(testName = "Проверка авторизации, позитивный сценарий",
            description = "Проверка авторизации, позитивный сценарий")
    @Description("Проверка авторизации, позитивный сценарий")
    public void checkAuthorizationPositiveTest() {
        homeFlow.openLoginForm();
        loginFlow.enterEmailAndClickContinue(trelloUser);
        Assert.assertTrue(loginPage.isPlaceholderPassVisible(),
                "Страница авторизации. Поле пароля не появилось после клика Continue (в пределах таймаута)");
        loginPage.clearFieldPlaceholderPass();
        loginPage.typeIntoPlaceholderPass(trelloPassword);
        Assert.assertTrue(loginPage.isButtonContinueLogInVisible(),
                "Страница авторазации. Не отобразилась кнопка Continue ");
        loginPage.clickContinueButtonLogIn();
        Assert.assertTrue(loginPage.isTwoFactorVisible(),
                "Страница авторазации. Не отобразилась сообщение Two factor  ");
    }
}
