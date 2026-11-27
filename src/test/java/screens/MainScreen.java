package screens;

import com.codeborne.selenide.SelenideElement;

import static com.codeborne.selenide.Selenide.$;
import static io.appium.java_client.AppiumBy.id;

public class MainScreen {

    // Elements
    private SelenideElement buttonSerch = $(id("org.wikipedia.alpha:id/nav_tab_search"));

    // Actions
    public void openSearchScreen() {
        buttonSerch.click();
    }
}
