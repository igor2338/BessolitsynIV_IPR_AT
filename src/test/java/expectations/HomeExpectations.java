package expectations;

import com.codeborne.selenide.*;
import lombok.extern.slf4j.Slf4j;

import java.time.Duration;
import java.util.Map;

import static com.codeborne.selenide.Selenide.*;
import static org.assertj.core.api.AssertionsForClassTypes.assertThat;

@Slf4j
public class HomeExpectations {

    private static final String ELEMENT_LOG_IN = "a[data-testid = 'login']",
            MAIN_MENU_TAB = "button[data-testid='bignav-tab']",
            MAIN_MENU_TAB_PRICING = "//a[text() = 'Pricing']",
            MAIN_MENU_TAB_FEATURES_CHECK = "//h3[text()='Explore the features that help your team succeed']",
            MAIN_MENU_TAB_SOLUTIONS_CHECK = "//h3[text()='Take a page out of these pre-built Trello playbooks designed for all teams']",
            MAIN_MENU_TAB_PLANS_CHECK = "//p[text()='For individuals or small teams looking to keep work organized.']",
            MAIN_MENU_TAB_RESOURCES_CHECK = "//h3[text()='Learn & connect']";

    private static final Map<String, String> POPUP_TAB_SELECTORS = Map.of(
            "Features", MAIN_MENU_TAB_FEATURES_CHECK,
            "Solutions", MAIN_MENU_TAB_SOLUTIONS_CHECK,
            "Plans", MAIN_MENU_TAB_PLANS_CHECK,
            "Resources", MAIN_MENU_TAB_RESOURCES_CHECK);

    private static final String PLACEHOLDER_ELEMENT = "input[placeholder='Email']";

    private final SelenideElement parent;
    private final SelenideElement firstEmail;
    private final SelenideElement secondEmail;

    public HomeExpectations() {
        this(null, null, null);
    }

    public HomeExpectations(SelenideElement parent) {
        this(parent, null, null);
    }

    public HomeExpectations(SelenideElement parent, SelenideElement firstEmail, SelenideElement secondEmail) {
        this.parent = parent;
        this.firstEmail = firstEmail;
        this.secondEmail = secondEmail;
    }

    private SelenideElement firstEmail() {
        return firstEmail != null ? firstEmail : $$(PLACEHOLDER_ELEMENT).get(0);
    }

    private SelenideElement secondEmail() {
        return secondEmail != null ? secondEmail : $$(PLACEHOLDER_ELEMENT).get(1);
    }

    private ElementsCollection elements(String selector) {
        return parent == null ? $$(selector) : parent.$$(selector);
    }

    // --- ожидания (read-only) ---
    public HomeExpectations logInElementVisible() {
        log.info("Check elements Log In");
        elements(ELEMENT_LOG_IN).shouldBe(CollectionCondition.size(1));
        return this;
    }

    public HomeExpectations mainMenuTabsVisible() {
        log.info("Check main menu tabs");
        elements(MAIN_MENU_TAB).shouldHave(
                CollectionCondition.texts("Features", "Solutions", "Plans", "Resources"));
        return this;
    }

    public HomeExpectations mainMenuTabPricingVisible() {
        log.info("Check main menu tab Pricing");
        $x(MAIN_MENU_TAB_PRICING).shouldHave();
        return this;
    }

    public HomeExpectations checkFirstEmailPlaceholder() {
        log.info("Check Placeholder 1");
        firstEmail().shouldHave(Condition.attribute("placeholder", "Email"));
        return this;
    }

    public HomeExpectations checkSecondEmailPlaceholder() {
        log.info("Check Placeholder 2");
        secondEmail().shouldHave(Condition.attribute("placeholder", "Email"));
        return this;
    }


    // --- действия (меняют состояние страницы) ---
    public HomeExpectations openPopUpForTab() {
        log.info("Open pop-up for tab");
        $(MAIN_MENU_TAB).click();
        return this;
    }

    public HomeExpectations checkPopUpElementForTab(String tabName) {
        log.info("Check pop-up element for tab: {}", tabName);
        $x(POPUP_TAB_SELECTORS.get(tabName)).shouldBe(Condition.exist, Duration.ofSeconds(8));
        return this;
    }

    public HomeExpectations clickPricing() {
        log.info("Click Pricing");
        $x(MAIN_MENU_TAB_PRICING).shouldBe().click();
        return this;
    }

    public HomeExpectations pricingPageOpened() {
        assertThat(WebDriverRunner.url()).startsWith("https://trello.com/pricing");
        return this;
    }

    public HomeExpectations clickLogIn() {
        log.info("Click Log In");
        $(ELEMENT_LOG_IN).shouldBe().click();
        return this;
    }
}
