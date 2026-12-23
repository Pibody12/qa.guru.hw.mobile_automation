package screens.ios;

import com.codeborne.selenide.SelenideElement;
import io.qameta.allure.Step;

import static com.codeborne.selenide.Condition.text;
import static com.codeborne.selenide.Condition.visible;
import static com.codeborne.selenide.Selenide.$;
import static io.appium.java_client.AppiumBy.accessibilityId;

public class IosTextScreen {

    // Elements
    private SelenideElement textOnScreen = $(accessibilityId("Text Output"));

    // Actions
    @Step("Проверка текста на экране Text")
    public void checkText(String text) {
        textOnScreen.shouldBe(visible)
                .shouldHave(text(text));
    }
}
