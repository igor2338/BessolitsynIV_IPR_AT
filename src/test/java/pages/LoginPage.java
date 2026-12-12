package pages;

import com.codeborne.selenide.Condition;
import io.qameta.allure.Step;
import lombok.extern.log4j.Log4j2;

import java.time.Duration;

import static com.codeborne.selenide.Condition.checked;
import static com.codeborne.selenide.Condition.visible;
import static com.codeborne.selenide.Selenide.$;
import static com.codeborne.selenide.Selenide.$x;

@Log4j2
public class LoginPage {

    private static final String
            ELEMENT_LOG_IN_MESSAGE = "div[data-testid='header-suffix'][id='ProductHeadingSuffix']";
    private static final String ELEMENT_PLACEHOLDER_MAIL = "input[data-testid='username']";
    private static final String ELEMENT_PLACEHOLDER_PASS = "#password";
    private static final String BUTTON_CONTINUE_LOGIN = "#login-submit";
    private static final String ELEMENT_RESET_PASS = "#resetPassword";
    private static final String ERROR_MESSAGE_EMPTY_EMAIL = "div[data-testid='form-text-field--input-invalid-error-message-field--idf-testid']";
    private static final String ERROR_MESSAGE_INCORRECT_EMAIL = "//div//div//div//div[contains(text(),'@')]";
    private static final String ELEMENT_CHECKBOX_REMEMBER = "//input[@type='checkbox'] [@name='remember']";
    public static final String BUTTON_PASSKEY = "//span[text()='Passkey']";
    public static final String BUTTON_GOOGLE = "//span[text()='Google']";
    public static final String BUTTON_MS = "//span[text()='Microsoft']";
    public static final String BUTTON_APPLE = "//span[text()='Apple']";
    public static final String BUTTON_SLACK = "//span[text()='Slack']";
    private static final String FORGOT_PASS_CHECK_ELEMENT = "#reset-password-email-submit";
    private static final String AUTHORIZATION_CHECK_TWO_FACTOR = "div[data-testid='otp-input-index-0-container']";

    @Step("Проверка отображения элемента 'Войдите, чтобы продолжить'")
    public void checkLoginToContinueElement() {
        log.info("Check Login to continue element");
        $(ELEMENT_LOG_IN_MESSAGE).shouldBe(Condition.exist, Duration.ofSeconds(8));
    }

    @Step("Проверка пустой email, ввод")
    public void checkEmailEmptyEnter() {
        log.info("Check email empty, enter");
        $(ELEMENT_PLACEHOLDER_MAIL).shouldBe(visible).setValue("").pressEnter();
    }

    @Step("Проверка отображения ошибки при пустом email")
    public void checkMessageEmailEmpty() {
        log.info("Check error message email empty");
        $(ERROR_MESSAGE_EMPTY_EMAIL).shouldBe(Condition.exist);
    }

    @Step("Проверка некоректного email, ввод")
    public void checkEmailIncorrectEnter() {
        log.info("Check email incorrect, enter");
        $(ELEMENT_PLACEHOLDER_MAIL).shouldBe(visible).setValue("qwqw").pressEnter();

    }

    @Step("Проверка отображения ошибки некоректного email")
    public void checkMessageEmailIncorrect() {
        log.info("Check error message email incorrect");
        $x(ERROR_MESSAGE_INCORRECT_EMAIL).shouldBe(Condition.exist);
    }

    @Step("Проверка отображения чекбокса 'Запонить меня'")
    public void checkCheckbox() {
        log.info("Check checkbox");
        $x(ELEMENT_CHECKBOX_REMEMBER).shouldNotBe(checked);
    }

    @Step("Проверка отображения кнопки авторизации")
    public void checkAuthorizationButton(String selector, String name) {
        log.info("Check authorization button {}", name);
        $x(selector).shouldBe(visible);
    }

    @Step("Проверка функции Forgot Password")
    public void checkForgotPass() {
        log.info("Check Forgot Password element, click");
        $(ELEMENT_RESET_PASS).shouldBe(visible).click();
    }

    @Step("Проверка функции Forgot Password")
    public void checkMessageForgotPass() {
        log.info("Check Forgot Password message");
        $(FORGOT_PASS_CHECK_ELEMENT).should(Condition.exist);
    }

    @Step("Проверка авторизции позитивный сценарий. Ввод логина")
    public void enterLoginPositive(String trelloUser) {
        log.info("Check authorization positive. Login entry");
        $(ELEMENT_PLACEHOLDER_MAIL).shouldBe(visible).setValue(trelloUser);
    }

    @Step("Проверка авторизции позитивный сценарий. Клик по кнопке Продолжить / Log In")
    public void clickContinueButton() {
        log.info("Click button continue");
        $(BUTTON_CONTINUE_LOGIN).shouldBe().click();
    }

    @Step("Проверка авторизции позитивный сценарий. Ввод пароля")
    public void enterPassPositive(String trelloPassword) {
        log.info("Password entry");
        $(ELEMENT_PLACEHOLDER_PASS).shouldBe(visible).setValue(trelloPassword);
    }

    @Step("Проверка авторизции позитивный сценарий. Сообщение two-factor")
    public void checkTwoFactorMessage() {
        log.info("Check two-factor message");
        $(AUTHORIZATION_CHECK_TWO_FACTOR).shouldBe(visible);
    }
}
