package framework;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.firefox.FirefoxOptions;

import java.time.Duration;
import java.util.HashMap;
import java.util.logging.Logger;

public final class WebDriverFactory {
    private static final Logger log = Logger.getLogger(WebDriverFactory.class.getName());

    private WebDriverFactory() {
    }

    public static WebDriver createChrome() {
        log.info("Creating ChromeDriver (Selenium Manager resolves chromedriver)");
        ChromeOptions options = chromeOptions();
        WebDriver driver = new ChromeDriver(options);
        driver.manage().timeouts().implicitlyWait(Duration.ZERO);
        driver.manage().window().maximize();
        log.info("ChromeDriver created, window maximized");
        return driver;
    }

    public static ChromeOptions chromeOptions() {
        log.info("Building ChromeOptions: prefs + start-maximized + disable-dev-shm + lang=en");
        ChromeOptions options = new ChromeOptions();

        HashMap<String, Object> prefs = new HashMap<>();
        prefs.put("credentials_enable_service", false);
        prefs.put("profile.password_manager_enabled", false);
        options.setExperimentalOption("prefs", prefs);

        options.addArguments("--start-maximized");
        options.addArguments("--disable-dev-shm-usage");
        options.addArguments("--lang=en");

        if (Config.headless()) {
            options.addArguments("--headless=new");
            log.info("Headless mode enabled via --headless=new");
        } else {
            log.info("Headless mode disabled");
        }

        return options;
    }

    public static FirefoxOptions firefoxOptions() {
        log.info("Building FirefoxOptions: start-maximized");
        FirefoxOptions options = new FirefoxOptions();
        options.addArguments("--start-maximized");
        return options;
    }
}