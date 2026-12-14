package pages;

import expectations.LoginExpectations;
import io.qameta.allure.Step;
import lombok.extern.log4j.Log4j2;

import static com.codeborne.selenide.Condition.visible;
import static com.codeborne.selenide.Selenide.$x;

@Log4j2
public class LoginPage {

    public static final String BUTTON_PASSKEY = "//span[text()='Passkey']";
    public static final String BUTTON_GOOGLE = "//span[text()='Google']";
    public static final String BUTTON_MS = "//span[text()='Microsoft']";
    public static final String BUTTON_APPLE = "//span[text()='Apple']";
    public static final String BUTTON_SLACK = "//span[text()='Slack']";

    @Step("Проверка отображения элемента 'Войдите, чтобы продолжить'")
    public void checkLoginToContinueElement() {
        new LoginExpectations().loginToContinueElementVisible();
    }

    @Step("Проверка пустой email, ввод")
    public void checkEmailEmptyEnter() {
        new LoginExpectations().enterEmptyEmail();
    }

    @Step("Проверка отображения ошибки при пустом email")
    public void checkMessageEmailEmpty() {
        new LoginExpectations().emailEmptyMessageVisible();
    }

    @Step("Проверка некоректного email, ввод")
    public void checkEmailIncorrectEnter() {
        new LoginExpectations().enterIncorrectEmail();
    }

    @Step("Проверка отображения ошибки некоректного email")
    public void checkMessageEmailIncorrect() {
        new LoginExpectations().incorrectEmailMessageVisible();
    }

    @Step("Проверка отображения чекбокса 'Запонить меня'")
    public void checkCheckbox() {
        new LoginExpectations().rememberCheckboxNotChecked();
    }

    @Step("Проверка отображения кнопки авторизации")
    public void checkAuthorizationButton(String selector, String name) {
        log.info("Check authorization button {}", name);
        $x(selector).shouldBe(visible);
    }

    @Step("Проверка функции Forgot Password")
    public void checkForgotPass() {
        new LoginExpectations().resetPasswordButtonVisible().clickResetPassword();
    }

    @Step("Проверка функции Forgot Password")
    public void checkMessageForgotPass() {
        new LoginExpectations().forgotPasswordMessageVisible();
    }

    @Step("Проверка авторизции позитивный сценарий. Ввод логина")
    public void enterLoginPositive(String trelloUser) {
        new LoginExpectations().enterEmail(trelloUser);
    }

    @Step("Проверка авторизции позитивный сценарий. Клик по кнопке Продолжить / Log In")
    public void clickContinueButton() {
        new LoginExpectations().clickContinueLogIn();
    }

    @Step("Проверка авторизции позитивный сценарий. Ввод пароля")
    public void enterPassPositive(String trelloPassword) {
        new LoginExpectations().enterPassword(trelloPassword);
    }

    @Step("Проверка авторизции позитивный сценарий. Сообщение two-factor")
    public void checkTwoFactorMessage() {
        new LoginExpectations().twoFactorMessageVisible();
    }
}
