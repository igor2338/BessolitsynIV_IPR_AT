package pages;

import locators.iu.HomeLocators;
import org.openqa.selenium.By;
import org.openqa.selenium.NoSuchElementException;
import org.openqa.selenium.TimeoutException;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class HomePage {

    private final WebDriver driver;
    private final WebDriverWait wait;

    public HomePage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(8));
        PageFactory.initElements(driver, this);
    }

    public void open() {
        driver.get("https://trello.com");
    }

    public boolean isButtonLogInVisible() {
        try {
            return wait.until(ExpectedConditions.visibilityOfElementLocated(HomeLocators.elementLogIn())).isDisplayed();
        } catch (NoSuchElementException e) {
            return false;
        }
    }

    public boolean isFeaturesTabVisible() {
        try {
            return wait.until(ExpectedConditions.visibilityOfElementLocated(HomeLocators.elementFeatures())).isDisplayed();
        } catch (NoSuchElementException e) {
            return false;
        }
    }

    public boolean isSolutionsTabVisible() {
        try {
            return wait.until(ExpectedConditions.visibilityOfElementLocated(HomeLocators.elementSolutions())).isDisplayed();
        } catch (NoSuchElementException e) {
            return false;
        }
    }

    public boolean isPlansTabVisible() {
        try {
            return wait.until(ExpectedConditions.visibilityOfElementLocated(HomeLocators.elementPlans())).isDisplayed();
        } catch (NoSuchElementException e) {
            return false;
        }
    }

    public boolean isResourcesTabVisible() {
        try {
            return wait.until(ExpectedConditions.visibilityOfElementLocated(HomeLocators.elementResources())).isDisplayed();
        } catch (NoSuchElementException e) {
            return false;
        }
    }

    public boolean isPricingTabVisible() {
        try {
            return wait.until(ExpectedConditions.visibilityOfElementLocated(HomeLocators.elementPricing())).isDisplayed();
        } catch (NoSuchElementException e) {
            return false;
        }
    }

    public boolean isPopUpFeaturesTabVisible() {
        try {
            return wait.until(ExpectedConditions.visibilityOfElementLocated(HomeLocators.popUpElementFeatures())).isDisplayed();
        } catch (NoSuchElementException e) {
            return false;
        }
    }

    public boolean isPopUpSolutionsTabVisible() {
        try {
            return wait.until(ExpectedConditions.visibilityOfElementLocated(HomeLocators.popUpElementSolutions())).isDisplayed();
        } catch (NoSuchElementException e) {
            return false;
        }
    }

    public boolean isPopUpPlansTabVisible() {
        try {
            return wait.until(ExpectedConditions.visibilityOfElementLocated(HomeLocators.popUpElementPlans())).isDisplayed();
        } catch (NoSuchElementException e) {
            return false;
        }
    }

    public boolean isPopUpResourcesTabVisible() {
        try {
            return wait.until(ExpectedConditions.visibilityOfElementLocated(HomeLocators.popUpElementResources())).isDisplayed();
        } catch (NoSuchElementException e) {
            return false;
        }
    }

    public boolean isPlaceholderVisible() {
        try {
            return wait.until(ExpectedConditions.visibilityOfElementLocated(HomeLocators.elementPlaceholder())).isDisplayed();
        } catch (NoSuchElementException e) {
            return false;
        }
    }

    public void clickButtonLogIn() {
        driver.findElement(HomeLocators.elementLogIn()).click();
    }

    public void clickFeaturesTab() {
        driver.findElement(HomeLocators.elementFeatures()).click();
    }

    public void clickSolutionsTab() {
        driver.findElement(HomeLocators.elementSolutions()).click();
    }

    public void clickPlansTab() {
        driver.findElement(HomeLocators.elementPlans()).click();
    }

    public void clickResourcesTab() {
        driver.findElement(HomeLocators.elementResources()).click();
    }

    public void clickPricingTab() {
        driver.findElement(HomeLocators.elementPricing()).click();
    }

    public boolean isVisible(By locator) {
        try {
            return driver.findElement(locator).isDisplayed();
        } catch (NoSuchElementException e) {
            return false;
        }
    }

    public boolean waitUntilVisible(By locator) {
        try {
            wait.until(ExpectedConditions.visibilityOfElementLocated(locator));
            return true;
        } catch (TimeoutException e) {
            return false;
        }
    }

    public void click(By locator) {
        driver.findElement(locator).click();
    }

    public String currentUrl() {
        return driver.getCurrentUrl();
    }
}