package locators.iu;

import org.openqa.selenium.By;

public final class HomeLocators {

    public HomeLocators() {
    }

    public static By elementLogIn() {
        return By.cssSelector("a[data-testid = 'login']");
    }

    public static By elementFeatures() {
        return By.xpath("//button[@data-testid='bignav-tab'] [text() = 'Features']");
    }

    public static By elementSolutions() {
        return By.xpath("//button[@data-testid='bignav-tab'] [text() = 'Solutions']");
    }

    public static By elementPlans() {
        return By.xpath("//button[@data-testid='bignav-tab'] [text() = 'Plans']");
    }

    public static By elementResources() {
        return By.xpath("//button[@data-testid='bignav-tab'] [text() = 'Resources']");
    }

    public static By elementPricing() {
        return By.xpath("//a[text() = 'Pricing']");
    }

    public static By popUpElementFeatures() {
        return By.xpath("//h3[text()='Explore the features that help your team succeed']");
    }

    public static By popUpElementSolutions() {
        return By.xpath("//h3[text()='Take a page out of these pre-built Trello playbooks designed for all teams']");
    }

    public static By popUpElementPlans() {
        return By.xpath("//p[text()='For individuals or small teams looking to keep work organized.']");
    }

    public static By popUpElementResources() {
        return By.xpath("//h3[text()='Learn & connect']");
    }

    public static By elementPlaceholder() {
        return By.cssSelector("input[placeholder='Email']");
    }

    public static final String expected = "https://trello.com/pricing";
    public static final String trelloUrl = "https://trello.com";
}
