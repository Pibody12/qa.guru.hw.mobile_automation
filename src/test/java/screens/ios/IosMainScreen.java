package screens.ios;

import com.codeborne.selenide.SelenideElement;
import io.qameta.allure.Step;

import static com.codeborne.selenide.Condition.text;
import static com.codeborne.selenide.Condition.visible;
import static com.codeborne.selenide.Selenide.$;
import static io.appium.java_client.AppiumBy.accessibilityId;

public class IosMainScreen {

    // Elements
    private SelenideElement buttonText = $(accessibilityId("Text"));
    private SelenideElement buttonAlert = $(accessibilityId("Alert"));
    private SelenideElement textAlert = $(accessibilityId("This is a native alert."));
    private SelenideElement buttonOk = $(accessibilityId("OK"));

    // Actions
    @Step ("Нажать кнопку Text")
    public void clickButtonText() {
        buttonText.click();
    }

    @Step ("Нажать кнопку Alert")
    public void clickButtonAlert() {
        buttonAlert.click();
    }

    @Step ("Проверка текста всплывающего уведомления")
    public void checkAlertText(String text) {
        textAlert.shouldBe(visible)
                .shouldHave(text(text));
    }

    @Step ("Нажать кнопку ОК")
    public void closeAlert() {
        buttonOk.click();
    }
}
