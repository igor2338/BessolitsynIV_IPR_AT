package expectations;

import lombok.extern.slf4j.Slf4j;

import java.time.Duration;

import static com.codeborne.selenide.Condition.*;
import static com.codeborne.selenide.Selenide.$;
import static com.codeborne.selenide.Selenide.$x;

@Slf4j

public class LoginExpectations {

    private static final String
            ELEMENT_LOG_IN_MESSAGE = "div[data-testid='header-suffix'][id='ProductHeadingSuffix']";
    private static final String ELEMENT_PLACEHOLDER_MAIL = "input[data-testid='username']";
    private static final String ELEMENT_PLACEHOLDER_PASS = "#password";
    private static final String BUTTON_CONTINUE_LOGIN = "#login-submit";
    private static final String ELEMENT_RESET_PASS = "#resetPassword";
    private static final String ERROR_MESSAGE_EMPTY_EMAIL = "div[data-testid='form-text-field--input-invalid-error-message-field--idf-testid']";
    private static final String ERROR_MESSAGE_INCORRECT_EMAIL = "//div//div//div//div[contains(text(),'@')]";
    private static final String ELEMENT_CHECKBOX_REMEMBER = "//input[@type='checkbox'] [@name='remember']";
    private static final String FORGOT_PASS_CHECK_ELEMENT = "#reset-password-email-submit";
    private static final String AUTHORIZATION_CHECK_TWO_FACTOR = "div[data-testid='otp-input-index-0-container']";

    private static final String PASSKEY_BUTTON_SELECTOR = "//span[text()='Passkey']";
    private static final String GOOGLE_BUTTON_SELECTOR = "//span[text()='Google']";
    private static final String MICROSOFT_BUTTON_SELECTOR = "//span[text()='Microsoft']";
    private static final String APPLE_BUTTON_SELECTOR = "//span[text()='Apple']";
    private static final String SLACK_BUTTON_SELECTOR = "//span[text()='Slack']";

    public LoginExpectations loginToContinueElementVisible() {
        log.info("Check Login to continue element");
        $(ELEMENT_LOG_IN_MESSAGE).shouldBe(exist, Duration.ofSeconds(8));
        return this;
    }

    public LoginExpectations enterEmptyEmail() {
        log.info("Check email empty, enter");
        $(ELEMENT_PLACEHOLDER_MAIL).shouldBe(visible).setValue("").pressEnter();
        return this;
    }

    public LoginExpectations emailEmptyMessageVisible() {
        log.info("Check error message email empty");
        $(ERROR_MESSAGE_EMPTY_EMAIL).shouldBe(exist);
        return this;
    }

    public LoginExpectations enterIncorrectEmail() {
        log.info("Check email incorrect, enter");
        $(ELEMENT_PLACEHOLDER_MAIL).shouldBe(visible).setValue("qwqw").pressEnter();
        return this;
    }

    public LoginExpectations incorrectEmailMessageVisible() {
        log.info("Check error message email incorrect");
        $x(ERROR_MESSAGE_INCORRECT_EMAIL).shouldBe(exist);
        return this;
    }

    public LoginExpectations rememberCheckboxNotChecked() {
        log.info("Check checkbox");
        $x(ELEMENT_CHECKBOX_REMEMBER).shouldNotBe(checked);
        return this;
    }

    public LoginExpectations passkeyButtonVisible() {
        log.info("Check authorization button Passkey");
        $x(PASSKEY_BUTTON_SELECTOR).shouldBe(visible);
        return this;
    }

    public LoginExpectations googleButtonVisible() {
        log.info("Check authorization button Google");
        $x(GOOGLE_BUTTON_SELECTOR).shouldBe(visible);
        return this;
    }

    public LoginExpectations microsoftButtonVisible() {
        log.info("Check authorization button Microsoft");
        $x(MICROSOFT_BUTTON_SELECTOR).shouldBe(visible);
        return this;
    }

    public LoginExpectations appleButtonVisible() {
        log.info("Check authorization button Apple");
        $x(APPLE_BUTTON_SELECTOR).shouldBe(visible);
        return this;
    }

    public LoginExpectations slackButtonVisible() {
        log.info("Check authorization button Slack");
        $x(SLACK_BUTTON_SELECTOR).shouldBe(visible);
        return this;
    }

    public LoginExpectations resetPasswordButtonVisible() {
        log.info("Check Forgot Password element visible");
        $(ELEMENT_RESET_PASS).shouldBe(visible);
        return this;
    }

    public LoginExpectations clickResetPassword() {
        log.info("Click Forgot Password");
        $(ELEMENT_RESET_PASS).click();
        return this;
    }

    public LoginExpectations forgotPasswordMessageVisible() {
        log.info("Check Forgot Password message");
        $(FORGOT_PASS_CHECK_ELEMENT).should(exist);
        return this;
    }

    public LoginExpectations enterEmail(String value) {
        log.info("Enter email: {}", value);
        $(ELEMENT_PLACEHOLDER_MAIL).shouldBe(visible).setValue(value);
        return this;
    }

    public LoginExpectations clickContinueLogIn() {
        log.info("Click button continue");
        $(BUTTON_CONTINUE_LOGIN).shouldBe().click();
        return this;
    }

    public LoginExpectations enterPassword(String value) {
        log.info("Password entry");
        $(ELEMENT_PLACEHOLDER_PASS).shouldBe(visible).setValue(value);
        return this;
    }

    public LoginExpectations twoFactorMessageVisible() {
        log.info("Check two-factor message");
        $(AUTHORIZATION_CHECK_TWO_FACTOR).shouldBe(visible);
        return this;
    }
}
