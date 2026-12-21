package pages;

import locators.iu.LoginLocators;
import org.openqa.selenium.NoSuchElementException;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class LoginPage {

    private final WebDriver driver;
    private final WebDriverWait wait;

    public LoginPage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(8));
        PageFactory.initElements(driver, this);
    }


    public boolean isLogInMessageVisible() {
        try {
            return wait.until(ExpectedConditions.visibilityOfElementLocated(LoginLocators.elementLogInMessage())).isDisplayed();
        } catch (NoSuchElementException e) {
            return false;
        }
    }

    public boolean isPlaceholderMailVisible() {
        try {
            return wait.until(ExpectedConditions.visibilityOfElementLocated(LoginLocators.elementPlaceholderMail())).isDisplayed();
        } catch (NoSuchElementException e) {
            return false;
        }
    }

    public void clearFieldPlaceholderMail() {
        //log.info("Clear field: {}", locator);
        driver.findElement(LoginLocators.elementPlaceholderMail()).clear();
    }

    public void typeIntoPlaceholderMail(String text) {
        //log.info("Enter value: {}", text);
        driver.findElement(LoginLocators.elementPlaceholderMail()).sendKeys(text);
    }

    public boolean isButtonContinueLogInVisible() {
        try {
            return wait.until(ExpectedConditions.visibilityOfElementLocated(LoginLocators.buttonContinueLogIn())).isDisplayed();
        } catch (NoSuchElementException e) {
            return false;
        }
    }

    public void clickContinueButtonLogIn() {
        driver.findElement(LoginLocators.buttonContinueLogIn()).click();
    }

    public boolean isErrorMessageEmptyEmailVisible() {
        try {
            return wait.until(ExpectedConditions.visibilityOfElementLocated(LoginLocators.errorMessageEmptyEmail())).isDisplayed();
        } catch (NoSuchElementException e) {
            return false;
        }
    }

    public boolean isErrorMessageIncorrectEmailVisible() {
        try {
            return wait.until(ExpectedConditions.visibilityOfElementLocated(LoginLocators.errorMessageIncorrectEmail())).isDisplayed();
        } catch (NoSuchElementException e) {
            return false;
        }
    }

    public boolean isPasskeyButtonSelectorVisible() {
        try {
            return wait.until(ExpectedConditions.visibilityOfElementLocated(LoginLocators.passkeyButtonSelector())).isDisplayed();
        } catch (NoSuchElementException e) {
            return false;
        }
    }

    public boolean isGoogleButtonSelectorVisible() {
        try {
            return wait.until(ExpectedConditions.visibilityOfElementLocated(LoginLocators.googleButtonSelector())).isDisplayed();
        } catch (NoSuchElementException e) {
            return false;
        }
    }

    public boolean isMicrosoftButtonSelectorVisible() {
        try {
            return wait.until(ExpectedConditions.visibilityOfElementLocated(LoginLocators.microsoftButtonSelector())).isDisplayed();
        } catch (NoSuchElementException e) {
            return false;
        }
    }

    public boolean isAppleButtonSelectorVisible() {
        try {
            return wait.until(ExpectedConditions.visibilityOfElementLocated(LoginLocators.appleButtonSelector())).isDisplayed();
        } catch (NoSuchElementException e) {
            return false;
        }
    }

    public boolean isSlackButtonSelectorVisible() {
        try {
            return wait.until(ExpectedConditions.visibilityOfElementLocated(LoginLocators.slackButtonSelector())).isDisplayed();
        } catch (NoSuchElementException e) {
            return false;
        }
    }

    public boolean isResetPassVisible() {
        try {
            return wait.until(ExpectedConditions.visibilityOfElementLocated(LoginLocators.elementResetPass())).isDisplayed();
        } catch (NoSuchElementException e) {
            return false;
        }
    }

    public void clickResetPass() {
        driver.findElement(LoginLocators.elementResetPass()).click();
    }

    public boolean isForgotPassVisible() {
        try {
            return wait.until(ExpectedConditions.visibilityOfElementLocated(LoginLocators.forgotPassCheckElement())).isDisplayed();
        } catch (NoSuchElementException e) {
            return false;
        }
    }

    public boolean isPlaceholderPassVisible() {
        try {
            return wait.until(ExpectedConditions.visibilityOfElementLocated(LoginLocators.elementPlaceholderPass())).isDisplayed();
        } catch (NoSuchElementException e) {
            return false;
        }
    }

    public void clearFieldPlaceholderPass() {
        //log.info("Clear field: {}", locator);
        driver.findElement(LoginLocators.elementPlaceholderPass()).clear();
    }

    public void typeIntoPlaceholderPass(String text) {
        //log.info("Enter value: {}", text);
        driver.findElement(LoginLocators.elementPlaceholderPass()).sendKeys(text);
    }

    public boolean isTwoFactorVisible() {
        try {
            return wait.until(ExpectedConditions.visibilityOfElementLocated(LoginLocators.authorizationCheckTwoFactor())).isDisplayed();
        } catch (NoSuchElementException e) {
            return false;
        }
    }

    public boolean isNotCheckedElementCheckboxRemember() {
        return !isChecked();
    }

    public void clickElementCheckboxRemember() {
        driver.findElement(LoginLocators.elementCheckboxRemember()).click();
    }

    public boolean isChecked() {
        try {
            return driver.findElement(LoginLocators.elementCheckboxRemember()).isSelected();
        } catch (NoSuchElementException e) {
            return false;
        }
    }
}