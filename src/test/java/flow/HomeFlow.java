package flow;

import pages.HomePage;


public class HomeFlow {

    private final HomePage HomePage;

    public HomeFlow(HomePage HomePage) {
        this.HomePage = HomePage;
    }

    public void openLoginForm() {
        HomePage.open();
        HomePage.isButtonLogInVisible();
        HomePage.clickButtonLogIn();
    }
}
