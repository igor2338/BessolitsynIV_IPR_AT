package locators.iu;

import org.openqa.selenium.By;

public class LoginLocators {

    public LoginLocators() {
    }

    public static final String errorEmptyMailText = "Enter an email address";
    public static final String errorIncorrectMailText = "Email address must contain text before and after an '@' symbol";
    public static final String valueEmptyMail = "";
    public static final String valueIncorrectMail = "#3e";

    public static By elementLogIn() {
        return By.cssSelector("a[data-testid = 'login']");
    }

    public static By elementLogInMessage() {
        return By.cssSelector("div[data-testid='header-suffix'][id='ProductHeadingSuffix']");
    }

    public static By elementPlaceholderMail() {
        return By.cssSelector("input[data-testid='username']");
    }

    public static By elementPlaceholderPass() {
        return By.cssSelector("input[data-testid='password']");
    }

    public static By buttonContinueLogIn() {
        return By.id("login-submit");
    }

    public static By elementResetPass() {
        return By.id("resetPassword");
    }

    public static By errorMessageEmptyEmail() {
        return By.cssSelector("div[data-testid='form-text-field--input-invalid-error-message-field--idf-testid']");
    }

    public static By errorMessageIncorrectEmail() {
        return By.xpath("//div//div//div//div[contains(text(),'@')]");
    }

    public static By elementCheckboxRemember() {
        return By.xpath("//input[@type='checkbox'] [@name='remember']");
    }

    public static By forgotPassCheckElement() {
        return By.id("reset-password-email-submit");
    }

    public static By authorizationCheckTwoFactor() {
        return By.cssSelector("div[data-testid='otp-input-index-0-container']");
    }

    public static By passkeyButtonSelector() {
        return By.xpath("//span[text()='Passkey']");
    }

    public static By googleButtonSelector() {
        return By.xpath("//span[text()='Google']");
    }

    public static By microsoftButtonSelector() {
        return By.xpath("//span[text()='Microsoft']");
    }

    public static By appleButtonSelector() {
        return By.xpath("//span[text()='Apple']");
    }

    public static By slackButtonSelector() {
        return By.xpath("//span[text()='Slack']");
    }
}
