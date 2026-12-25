package tests.ui;

import com.codeborne.selenide.Configuration;
import com.codeborne.selenide.logevents.SelenideLogger;
import framework.Config;
import framework.WebDriverFactory;
import io.qameta.allure.selenide.AllureSelenide;
import listeners.TestListener;
import org.testng.ITestResult;
import org.testng.annotations.*;
import pages.HomePage;
import pages.LoginPage;
import utils.AllureUtils;
import utils.PropertyReader;

import java.util.logging.Logger;

import static com.codeborne.selenide.Selenide.closeWebDriver;
import static com.codeborne.selenide.Selenide.open;
import static com.codeborne.selenide.WebDriverRunner.getWebDriver;

@Listeners(TestListener.class)
public class BaseTest {
    private static final Logger log = Logger.getLogger(BaseTest.class.getName());
    protected final String trelloUser = System.getProperty("trelloUser", PropertyReader.getProperty("trelloUser"));
    protected final String trelloPassword = System.getProperty("trelloPassword", PropertyReader.getProperty("trelloPassword"));

    protected HomePage homePage;
    protected LoginPage loginPage;

    @Parameters({"browser"})
    @BeforeMethod
    public void setup(@Optional("chrome") String browser) {
        Configuration.timeout = Config.timeout();
        Configuration.clickViaJs = Config.clickViaJs();
        Configuration.headless = Config.headless();
        Configuration.pageLoadStrategy = Config.pageLoadStrategy();

        if (browser.equalsIgnoreCase("chrome")) {
            Configuration.browserCapabilities = WebDriverFactory.chromeOptions();
            Configuration.browser = "chrome";
            log.info("Chrome configured via WebDriverFactory.chromeOptions()");
        } else if (browser.equalsIgnoreCase("firefox")) {
            Configuration.browserCapabilities = WebDriverFactory.firefoxOptions();
            Configuration.browser = "firefox";
            log.info("Firefox configured via WebDriverFactory.firefoxOptions()");
        } else {
            log.warning("Unknown browser '" + browser + "', falling back to chrome");
            Configuration.browser = "chrome";
        }

        setupAllure();
        log.info("Opening " + Config.baseUrl());
        open(Config.baseUrl());
        initializePages();
        log.info("Pages initialized: HomePage, LoginPage");
    }

    private void initializePages() {
        homePage = new HomePage(getWebDriver());
        loginPage = new LoginPage(getWebDriver());
    }

    private void setupAllure() {
        SelenideLogger.addListener("AllureSelenide", new AllureSelenide()
                .screenshots(true)
                .savePageSource(true)
        );
    }

    @AfterMethod
    public void tearDown(ITestResult result) {

        if (result.getStatus() == ITestResult.FAILURE) {
            log.warning("Test failed: " + result.getName());
            AllureUtils.takeScreenshot();
        }

        if (getWebDriver() != null) {
            closeWebDriver();
            log.info("WebDriver closed");
        }
    }
}
