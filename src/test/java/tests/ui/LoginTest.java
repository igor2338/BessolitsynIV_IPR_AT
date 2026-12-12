package tests.ui;

import com.codeborne.selenide.Configuration;
import io.qameta.allure.Description;
import io.qameta.allure.Owner;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;
import pages.HomePage;

import static pages.LoginPage.*;

@Owner("Бессолицын Игорь")
public class LoginTest extends BaseTest {

    private static HomePage homePage;

    @BeforeClass
    void setup() {
        Configuration.headless = true;
        homePage = new HomePage();
        homePage.openHomePage();
    }

    @Test(testName = "Проверка открытия страницы авторизации", priority = 1,
            description = "Проверка открытия страницы авторизации")
    @Description("Проверка открытия страницы авторизации")
    public void openLoginPageTest() {
        openLoginForm();
        loginPage.checkLoginToContinueElement();
    }

    @Test(testName = "Проверка сообщения пустого email", priority = 2,
            description = "Проверка сообщения пустого email")
    @Description("Проверка сообщения пустого email")
    public void checkEmailEmptyTest() {
        openLoginForm();
        loginPage.checkEmailEmptyEnter();
        loginPage.checkMessageEmailEmpty();
    }

    @Test(testName = "Проверка сообщения некорректного email", priority = 3,
            description = "Проверка сообщения некорректного email")
    @Description("Проверка сообщения некорректного email")
    public void checkEmailIncorrectTest() {
        openLoginForm();
        loginPage.checkEmailIncorrectEnter();
        loginPage.checkMessageEmailIncorrect();
    }

    @Test(testName = "Проверка чекбокса Запомнить меня", priority = 4,
            description = "Проверка чекбокса Запомнить меня")
    @Description("Проверка чекбокса Запомнить меня")
    public void checkCheckboxTest() {
        openLoginForm();
        loginPage.checkCheckbox();
    }

    @Test(testName = "Проверка наличия кнопки авторизации Passkey", priority = 5,
            description = "Проверка наличия кнопки авторизации Passkey")
    @Description("Проверка наличия кнопки авторизации Passkey")
    public void checkPasskeyButtonTest() {
        openLoginForm();
        loginPage.checkAuthorizationButton(BUTTON_PASSKEY, "Passkey");
    }

    @Test(testName = "Проверка наличия кнопки авторизации Google", priority = 6,
            description = "Проверка наличия кнопки авторизации Google")
    @Description("Проверка наличия кнопки авторизации Google")
    public void checkGoogleButtonTest() {
        openLoginForm();
        loginPage.checkAuthorizationButton(BUTTON_GOOGLE, "Google");
    }

    @Test(testName = "Проверка наличия кнопки авторизации Microsoft", priority = 7,
            description = "Проверка наличия кнопки авторизации Microsoft")
    @Description("Проверка наличия кнопки авторизации Microsoft")
    public void checkMicrosoftButtonTest() {
        openLoginForm();
        loginPage.checkAuthorizationButton(BUTTON_MS, "Microsoft");
    }

    @Test(testName = "Проверка наличия кнопки авторизации Apple", priority = 8,
            description = "Проверка наличия кнопки авторизации Apple")
    @Description("Проверка наличия кнопки авторизации Apple")
    public void checkAppleButtonTest() {
        openLoginForm();
        loginPage.checkAuthorizationButton(BUTTON_APPLE, "Apple");
    }

    @Test(testName = "Проверка наличия кнопки авторизации Slack", priority = 9,
            description = "Проверка наличия кнопки авторизации Slack")
    @Description("Проверка наличия кнопки авторизации Slack")
    public void checkSlackButtonTest() {
        openLoginForm();
        loginPage.checkAuthorizationButton(BUTTON_SLACK, "Slack");
    }


    @Test(testName = "Проверка функции Forgot Password", priority = 10,
            description = "Проверка функции Forgot Password")
    @Description("Проверка функции Forgot Password")
    public void checkForgotPassTest() {
        openLoginForm();
        loginPage.checkForgotPass();
        loginPage.checkMessageForgotPass();
    }

    @Test(testName = "Проверка авторизации, позитивный сценарий", priority = 11,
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
