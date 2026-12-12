package pages;

import com.codeborne.selenide.CollectionCondition;
import com.codeborne.selenide.Condition;
import com.codeborne.selenide.SelenideElement;
import io.qameta.allure.Step;
import lombok.extern.log4j.Log4j2;

import java.time.Duration;
import java.util.Map;

import static com.codeborne.selenide.CollectionCondition.size;
import static com.codeborne.selenide.Selenide.*;

@Log4j2
public class HomePage {

    private static final String
            ELEMENT_LOG_IN = "a[data-testid = 'login']",
            ELEMENT_LOGIN = "//a[@data-testid = 'login']",
            MAIN_MENU_TAB = "button[data-testid='bignav-tab']",
            MAIN_MENU_TAB_PRICING = "//a[text() = 'Pricing']",
            PLACEHOLDER_ELEMENT = "input[placeholder='Email']",
            MAIN_MENU_TAB_FEATURES_CHECK = "//h3[text()='Explore the features that help your team succeed']",
            MAIN_MENU_TAB_SOLUTIONS_CHECK = "//h3[text()='Take a page out of these pre-built Trello playbooks designed for all teams']",
            MAIN_MENU_TAB_PLANS_CHECK = "//p[text()='For individuals or small teams looking to keep work organized.']",
            MAIN_MENU_TAB_RESOURCES_CHECK = "//h3[text()='Learn & connect']";

    SelenideElement firstEmail = $$(PLACEHOLDER_ELEMENT).get(0);
    SelenideElement secondEmail = $$(PLACEHOLDER_ELEMENT).get(1);

    private static final Map<String, String> POPUP_TAB_SELECTORS = Map.of(
            "Features", MAIN_MENU_TAB_FEATURES_CHECK,
            "Solutions", MAIN_MENU_TAB_SOLUTIONS_CHECK,
            "Plans", MAIN_MENU_TAB_PLANS_CHECK,
            "Resources", MAIN_MENU_TAB_RESOURCES_CHECK);

    @Step("Открытие главной страницы")
    public void openHomePage() {
        log.info("Open home page");
        open();
    }

    @Step("Проверка отображения элементов Log In")
    public void isHomePageOpened() {
        log.info("Check elements Log In");
        $$(ELEMENT_LOG_IN).shouldBe(size(1));
    }

    @Step("Проверка отображения вкладок Features, Solutions, Plans, Resources")
    public void checkMainMenuTabs() {
        log.info("Check main menu tabs");
        $$(MAIN_MENU_TAB).shouldHave(CollectionCondition.texts("Features", "Solutions", "Plans", "Resources"));
    }

    @Step("Проверка отображения вкладки Pricing")
    public void checkMainMenuTabsPricing() {
        log.info("Check main menu tab Pricing");
        $x(MAIN_MENU_TAB_PRICING).shouldHave();
    }

    @Step("Проверка открытия вкладки {tabName}")
    public void openPopUpForTab() {
        log.info("Open pop-up for tab");
        $(MAIN_MENU_TAB).click();
    }

    @Step("Проверка отображения элемента попапа вкладки {tabName}")
    public void checkPopUpElementForTab(String tabName) {
        log.info("Check pop-up element for tab: {}", tabName);
        $x(POPUP_TAB_SELECTORS.get(tabName))
                .shouldBe(Condition.exist, Duration.ofSeconds(8));
    }

    @Step("Проверка элемента Pricing - клик")
    public void clickPricing() {
        log.info("Click Pricing");
        $x(MAIN_MENU_TAB_PRICING).shouldBe().click();
        sleep(2000);
    }

    @Step("Проверка placeholder поля email (первое)")
    public void checkFirstEmailPlaceholder() {
        log.info("Check Placeholder 1");
        firstEmail.shouldHave(Condition.attribute("placeholder", "Email"));
    }

    @Step("Проверка placeholder поля email (второе)")
    public void checkSecondEmailPlaceholder() {
        log.info("Check Placeholder 2");
        secondEmail.shouldHave(Condition.attribute("placeholder", "Email"));
    }

    @Step("Проверка элемента Log In")
    public void clickLogIn() {
        log.info("Click Log In");
        $x(ELEMENT_LOGIN).shouldBe().click();
    }
}
