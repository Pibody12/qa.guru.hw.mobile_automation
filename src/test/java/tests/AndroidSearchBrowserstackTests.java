package tests;

import base.TestBase;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.condition.EnabledIfSystemProperty;
import screens.browserstackAndroid.ArticleScreenBrowserstack;
import screens.browserstackAndroid.MainScreenBrowserstack;
import screens.browserstackAndroid.SearchScreenBrowserstack;

public class AndroidSearchBrowserstackTests extends TestBase {

    MainScreenBrowserstack mainScreen = new MainScreenBrowserstack();
    SearchScreenBrowserstack searchScreen = new SearchScreenBrowserstack();
    ArticleScreenBrowserstack articleScreen = new ArticleScreenBrowserstack();

    @Test
    @DisplayName ("Проверка поиска")
    @EnabledIfSystemProperty(named = "deviceHost", matches = "browserstack")
    void successfulSearchTest() {

        mainScreen.activateSearchBar();
        mainScreen.fillingInputField("Appium");
        searchScreen.checkSearchResults();
    }

    @Test
    @DisplayName ("Проверка открытия статьи с ошибкой")
    @EnabledIfSystemProperty(named = "deviceHost", matches = "browserstack")
    void successfulSecondSearchTest() {

        mainScreen.activateSearchBar();
        mainScreen.fillingInputField("Appium");
        searchScreen.openSearchResults("Appium");
        articleScreen.checkErrorIcon();
    }
}