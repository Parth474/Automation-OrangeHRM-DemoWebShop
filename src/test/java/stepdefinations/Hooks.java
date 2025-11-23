package stepdefinations;

import OrangeHRM.BaseTest;
import io.cucumber.java.Before;
import io.cucumber.java.After;

public class Hooks extends BaseTest {

    @Before
    public void startBrowserSession() {
        startBrowser("https://opensource-demo.orangehrmlive.com/");
    }

    @After
    public void endBrowserSession() {
        stopBrowser();
    }
}
