package screens.browserstackAndroid;

import com.codeborne.selenide.SelenideElement;
import io.qameta.allure.Step;

import static com.codeborne.selenide.Selenide.$;
import static io.appium.java_client.AppiumBy.id;

public class MainScreenBrowserstack {

    // Elements
    private SelenideElement searchBar = $(id("org.wikipedia.alpha:id/search_container"));
    private SelenideElement inputField = $(id("org.wikipedia.alpha:id/search_src_text"));

    // Actions
    @Step ("Нажать на строку поиска")
    public void activateSearchBar() {
        searchBar.click();
    }

    @Step ("Ввод текста в строку поиска")
    public void fillingInputField(String text) {
        inputField.sendKeys(text);
    }
}
