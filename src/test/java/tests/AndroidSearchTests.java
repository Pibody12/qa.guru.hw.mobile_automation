package tests;


import base.TestBase;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import screens.ArticleScreen;
import screens.MainScreen;
import screens.SearchScreen;

import static com.codeborne.selenide.Selenide.back;

public class AndroidSearchTests extends TestBase {

    MainScreen mainScreen = new MainScreen();
    SearchScreen searchScreen = new SearchScreen();
    ArticleScreen articleScreen = new ArticleScreen();

    @Test
    @DisplayName("Проверка поиска")
    void successfulSearchForNewVersionWikiTest() {

        back();
        mainScreen.openSearchScreen();
        searchScreen.closePopup();
        searchScreen.activationSearch();
        searchScreen.fieldSearchInput("Java");
        searchScreen.checkSearchResultThanZero();
    }

    @Test
    @DisplayName ("Проверка перехода на статью")
    void successfulSecondSearchForNewVersionWikiTest() {

        back();
        mainScreen.openSearchScreen();
        searchScreen.closePopup();
        searchScreen.activationSearch();
        searchScreen.fieldSearchInput("Java");
        searchScreen.openArticle();
        articleScreen.checkOpenArticle();
    }
}