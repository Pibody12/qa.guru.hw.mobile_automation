package tests;

import base.TestBase;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.condition.EnabledIfSystemProperty;

import static com.codeborne.selenide.CollectionCondition.sizeGreaterThan;
import static com.codeborne.selenide.Condition.*;
import static com.codeborne.selenide.Selenide.*;
import static io.appium.java_client.AppiumBy.id;
import static io.qameta.allure.Allure.step;

public class AndroidSearchTestsOLD extends TestBase {

    @Test
    @DisplayName ("Проверка поиска")
    @EnabledIfSystemProperty(named = "deviceHost", matches = "browserstack")
    void successfulSearchTest() {

        step("Ввод поискового запроса", () -> {
            $(id("org.wikipedia.alpha:id/search_container")).click();
            $(id("org.wikipedia.alpha:id/search_src_text")).sendKeys("Appium");
        });

        step("Проверка результата поиска", () -> {
            $$(id("org.wikipedia.alpha:id/page_list_item_title"))
                    .shouldHave(sizeGreaterThan(0));
        });
    }

    @Test
    @DisplayName ("Проверка открытия статьи")
    void successfulSecondSearchTest() {

        step("Ввод поискового запроса", () -> {
            $(id("org.wikipedia.alpha:id/search_container")).click();
            $(id("org.wikipedia.alpha:id/search_src_text")).sendKeys("Appium");
        });

        step("Открытие статьи", () -> {
            $(id("org.wikipedia.alpha:id/page_list_item_title")).shouldHave(text("Appium")).click();
        });

        step("Убедиться, что на странице отображается значок ошибки", () -> {
            $(id("org.wikipedia.alpha:id/view_wiki_error_icon")).should(exist);
        });
    }
}