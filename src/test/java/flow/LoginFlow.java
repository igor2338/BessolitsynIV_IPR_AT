package flow;

import org.testng.Assert;
import pages.HomePage;
import pages.LoginPage;


public class LoginFlow {

    private final HomePage HomePage;
    private final LoginPage LoginPage;

    public LoginFlow(HomePage HomePage, LoginPage LoginPage) {
        this.HomePage = HomePage;
        this.LoginPage = LoginPage;
    }

    public void enterEmailAndClickContinue(String email) {
        Assert.assertTrue(LoginPage.isPlaceholderMailVisible(),
                "Страница авторизации. Не отобразилось поле для ввода email ");
        LoginPage.clearFieldPlaceholderMail();
        LoginPage.typeIntoPlaceholderMail(email);
        Assert.assertTrue(LoginPage.isButtonContinueLogInVisible(),
                "Страница авторизации. Не отобразилась кнопка Continue ");
        LoginPage.clickContinueButtonLogIn();
    }
}
