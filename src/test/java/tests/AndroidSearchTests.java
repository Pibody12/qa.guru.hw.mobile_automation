package tests;


import base.TestBase;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import screens.ArticleScreen;
import screens.MainScreen;
import screens.OnboardScreens;
import screens.SearchScreen;

import static com.codeborne.selenide.CollectionCondition.sizeGreaterThan;
import static com.codeborne.selenide.Condition.*;
import static com.codeborne.selenide.Selenide.*;
import static io.appium.java_client.AppiumBy.id;
import static io.qameta.allure.Allure.step;
import static org.openqa.selenium.By.className;

public class AndroidSearchTests extends TestBase {

    MainScreen mainScreen = new MainScreen();
    SearchScreen searchScreen = new SearchScreen();
    ArticleScreen articleScreen = new ArticleScreen();

    @Test
    @DisplayName("Проверка поиска")
    void successfulSearchForNewVersionWikiTest() {

        step("Переход на страницу поиска", () -> {
            back();
            mainScreen.openSearchScreen();
            searchScreen.checkPopup();
            back();
        });

        step("Ввод поискового запроса", () -> {
            searchScreen.activationSearch();
            searchScreen.fieldSearchInput("Java");
        });

        step("Проверка результат поиска", () -> {
            searchScreen.checkSearchResultThanZero();
        });
    }

    @Test
    @DisplayName ("Проверка перехода на статью")
    void successfulSecondSearchForNewVersionWikiTest() {

        step("Переход на страницу поиска", () -> {
            back();
            mainScreen.openSearchScreen();
            searchScreen.checkPopup();
            back();
        });

        step("Ввод поискового запроса", () -> {
            searchScreen.activationSearch();
            searchScreen.fieldSearchInput("Java");
        });

        step("Открытие статьи по заголовку", () -> {
            searchScreen.openArticle();
        });

        step("Проверка открытия статьи", () -> {
            articleScreen.checkOpenArticle();
        });
    }
}