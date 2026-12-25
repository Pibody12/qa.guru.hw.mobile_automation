package screens.browserstackAndroid;

import com.codeborne.selenide.ElementsCollection;
import com.codeborne.selenide.SelenideElement;
import io.qameta.allure.Step;

import static com.codeborne.selenide.CollectionCondition.sizeGreaterThan;
import static com.codeborne.selenide.Selenide.$;
import static com.codeborne.selenide.Selenide.$$;
import static io.appium.java_client.AppiumBy.id;

public class SearchScreenBrowserstack {

    // Elements
    private ElementsCollection searchTitle = $$(id("org.wikipedia.alpha:id/page_list_item_title"));
    private SelenideElement title = $(id("org.wikipedia.alpha:id/page_list_item_title"));
    private SelenideElement errorIcon = $(id("org.wikipedia.alpha:id/view_wiki_error_icon"));

    // Actions
    @Step("Проверка результатов поиска")
    public void checkSearchResults() {
        searchTitle.shouldHave(sizeGreaterThan(0));
    }

    @Step("Открытие статьи")
    public void openSearchResults(String text) {
        searchTitle.shouldHave(sizeGreaterThan(0));
    }
}
