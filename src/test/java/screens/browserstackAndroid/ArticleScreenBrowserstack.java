package screens.browserstackAndroid;

import com.codeborne.selenide.SelenideElement;
import io.qameta.allure.Step;

import static com.codeborne.selenide.Condition.exist;
import static com.codeborne.selenide.Selenide.$;
import static io.appium.java_client.AppiumBy.id;

public class ArticleScreenBrowserstack {

    // Elements
    private SelenideElement errorIcon = $(id("org.wikipedia.alpha:id/view_wiki_error_icon"));

    // Actions
    @Step("Проверка открытия статьи c ошибкой")
    public void checkErrorIcon() {
        errorIcon.should(exist);
    }
}
