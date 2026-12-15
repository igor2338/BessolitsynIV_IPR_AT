package tests.ui;

import com.codeborne.selenide.Configuration;
import expectations.LoginExpectations;
import io.qameta.allure.Description;
import io.qameta.allure.Owner;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;
import pages.HomePage;

@Owner("Бессолицын Игорь")
public class LoginTest extends BaseTest {

    private static HomePage homePage;

    @BeforeClass
    void setup() {
        Configuration.headless = true;
        homePage = new HomePage();
        homePage.openHomePage();
    }

    @Test(testName = "Проверка открытия страницы авторизации",
            description = "Проверка открытия страницы авторизации")
    @Description("Проверка открытия страницы авторизации")
    public void openLoginPageTest() {
        openLoginForm();
        loginPage.checkLoginToContinueElement();
    }

    @Test(testName = "Проверка сообщения пустого email",
            description = "Проверка сообщения пустого email")
    @Description("Проверка сообщения пустого email")
    public void checkEmailEmptyTest() {
        openLoginForm();
        loginPage.checkEmailEmptyEnter();
        loginPage.checkMessageEmailEmpty();
    }

    @Test(testName = "Проверка сообщения некорректного email",
            description = "Проверка сообщения некорректного email")
    @Description("Проверка сообщения некорректного email")
    public void checkEmailIncorrectTest() {
        openLoginForm();
        loginPage.checkEmailIncorrectEnter();
        loginPage.checkMessageEmailIncorrect();
    }

    @Test(testName = "Проверка чекбокса Запомнить меня",
            description = "Проверка чекбокса Запомнить меня")
    @Description("Проверка чекбокса Запомнить меня")
    public void checkCheckboxTest() {
        openLoginForm();
        loginPage.checkCheckbox();
    }

    @Test(testName = "Проверка наличия кнопки авторизации Passkey",
            description = "Проверка наличия кнопки авторизации Passkey")
    @Description("Проверка наличия кнопки авторизации Passkey")
    public void checkPasskeyButtonTest() {
        openLoginForm();
        new LoginExpectations().passkeyButtonVisible();
    }

    @Test(testName = "Проверка наличия кнопки авторизации Google",
            description = "Проверка наличия кнопки авторизации Google")
    @Description("Проверка наличия кнопки авторизации Google")
    public void checkGoogleButtonTest() {
        openLoginForm();
        new LoginExpectations().googleButtonVisible();
    }

    @Test(testName = "Проверка наличия кнопки авторизации Microsoft",
            description = "Проверка наличия кнопки авторизации Microsoft")
    @Description("Проверка наличия кнопки авторизации Microsoft")
    public void checkMicrosoftButtonTest() {
        openLoginForm();
        new LoginExpectations().microsoftButtonVisible();
    }

    @Test(testName = "Проверка наличия кнопки авторизации Apple",
            description = "Проверка наличия кнопки авторизации Apple")
    @Description("Проверка наличия кнопки авторизации Apple")
    public void checkAppleButtonTest() {
        openLoginForm();
        new LoginExpectations().appleButtonVisible();
    }

    @Test(testName = "Проверка наличия кнопки авторизации Slack",
            description = "Проверка наличия кнопки авторизации Slack")
    @Description("Проверка наличия кнопки авторизации Slack")
    public void checkSlackButtonTest() {
        openLoginForm();
        new LoginExpectations().slackButtonVisible();
    }

    @Test(testName = "Проверка функции Forgot Password",
            description = "Проверка функции Forgot Password")
    @Description("Проверка функции Forgot Password")
    public void checkForgotPassTest() {
        openLoginForm();
        loginPage.checkForgotPass();
        loginPage.checkMessageForgotPass();
    }

    @Test(testName = "Проверка авторизации, позитивный сценарий",
            description = "Проверка авторизации, позитивный сценарий")
    @Description("Проверка авторизации, позитивный сценарий")
    public void checkAuthorizationPositiveTest() {
        openLoginForm();
        loginPage.enterLoginPositive(trelloUser);
        loginPage.clickContinueButton();
        loginPage.enterPassPositive(trelloPassword);
        loginPage.clickContinueButton();
        loginPage.checkTwoFactorMessage();
    }

    private void openLoginForm() {
        homePage.openHomePage();
        homePage.clickLogIn();
    }
}
