package screens;

import com.codeborne.selenide.ElementsCollection;
import com.codeborne.selenide.SelenideElement;
import io.qameta.allure.Step;

import static com.codeborne.selenide.CollectionCondition.sizeGreaterThan;
import static com.codeborne.selenide.Condition.text;
import static com.codeborne.selenide.Condition.visible;
import static com.codeborne.selenide.Selenide.*;
import static io.appium.java_client.AppiumBy.id;
import static org.openqa.selenium.By.className;

public class SearchScreen {

    // Elements
    private SelenideElement popup = $(id("org.wikipedia.alpha:id/design_bottom_sheet"));
    private SelenideElement searchBar = $(id("org.wikipedia.alpha:id/search_card"));
    private SelenideElement searchInput = $(id("org.wikipedia.alpha:id/search_src_text"));
    private ElementsCollection searchResult = $$(id("org.wikipedia.alpha:id/fragment_search_results"));
    private ElementsCollection articleTitle = $$(className("android.widget.TextView"));

    // Actions
    @Step ("Закрываем Popup")
    public void closePopup () {
        popup.shouldBe(visible);
        back();
    }

    @Step ("Активируем поисковую строку")
    public void activationSearch () {
        searchBar.click();
    }

    @Step ("Вводим поисковый запрос")
    public void fieldSearchInput (String text) {
        searchInput.sendKeys(text);
    }

    @Step ("Проверка результат поиска")
    public void checkSearchResultThanZero () {
        searchResult.shouldHave(sizeGreaterThan(0));
    }

    @Step ("Открытие статьи по заголовку")
    public void openArticle () {
        articleTitle.findBy(text("Java")).click();
    }
}
