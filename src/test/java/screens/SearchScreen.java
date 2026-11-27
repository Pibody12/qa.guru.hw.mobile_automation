package screens;

import com.codeborne.selenide.ElementsCollection;
import com.codeborne.selenide.SelenideElement;

import static com.codeborne.selenide.CollectionCondition.sizeGreaterThan;
import static com.codeborne.selenide.Condition.text;
import static com.codeborne.selenide.Condition.visible;
import static com.codeborne.selenide.Selenide.$;
import static com.codeborne.selenide.Selenide.$$;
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
    public void checkPopup () {
        popup.shouldBe(visible);
    }

    public void activationSearch () {
        searchBar.click();
    }

    public void fieldSearchInput (String text) {
        searchInput.sendKeys(text);
    }

    public void checkSearchResultThanZero () {
        searchResult.shouldHave(sizeGreaterThan(0));
    }

    public void openArticle () {
        articleTitle.findBy(text("Java")).click();
    }
}
