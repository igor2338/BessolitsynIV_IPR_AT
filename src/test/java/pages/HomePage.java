package pages;

import expectations.HomeExpectations;
import io.qameta.allure.Step;
import lombok.extern.log4j.Log4j2;

import static com.codeborne.selenide.Selenide.open;

@Log4j2
public class HomePage {

    @Step("Открытие главной страницы")
    public void openHomePage() {
        log.info("Open home page");
        open();
    }

    @Step("Проверка отображения элементов Log In")
    public void isHomePageOpened() {
        new HomeExpectations().logInElementVisible();
    }

    @Step("Проверка отображения вкладок Features, Solutions, Plans, Resources")
    public void checkMainMenuTabs() {
        new HomeExpectations().mainMenuTabsVisible();
    }

    @Step("Проверка отображения вкладки Pricing")
    public void checkMainMenuTabsPricing() {
        new HomeExpectations().mainMenuTabPricingVisible();
    }

    @Step("Проверка открытия вкладки {tabName}")
    public void openPopUpForTab() {
        new HomeExpectations().openPopUpForTab();
    }

    @Step("Проверка отображения элемента попапа вкладки {tabName}")
    public void checkPopUpElementForTab(String tabName) {
        new HomeExpectations().checkPopUpElementForTab(tabName);
    }

    @Step("Проверка элемента Pricing - клик")
    public void clickPricing() {
        new HomeExpectations().clickPricing();
    }

    @Step("Проверка placeholder поля email (первое)")
    public void checkFirstEmailPlaceholder() {
        new HomeExpectations().checkFirstEmailPlaceholder();
    }


    @Step("Проверка placeholder поля email (второе)")
    public void checkSecondEmailPlaceholder() {
        new HomeExpectations().checkSecondEmailPlaceholder();
    }

    @Step("Проверка элемента Log In")
    public void clickLogIn() {
        new HomeExpectations().clickLogIn();
    }
}
