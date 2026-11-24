package tests.local;


import base.TestBase;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.condition.EnabledIfSystemProperty;

import static com.codeborne.selenide.CollectionCondition.sizeGreaterThan;
import static com.codeborne.selenide.Condition.text;
import static com.codeborne.selenide.Condition.visible;
import static com.codeborne.selenide.Selenide.*;
import static io.appium.java_client.AppiumBy.id;
import static io.qameta.allure.Allure.step;
import static org.openqa.selenium.By.className;

public class AndroidSearchTests extends TestBase {

    @Test
    @DisplayName("Проверка поиска")
    void successfulSearchForNewVersionWikiTest() {

        step("Переход на страницу поиска", () -> {
            back();
            $(id("org.wikipedia.alpha:id/nav_tab_search")).click();
            $(id("org.wikipedia.alpha:id/design_bottom_sheet"))
                    .shouldBe(visible);
            back();
        });

        step("Ввод поискового запроса", () -> {
            $(id("org.wikipedia.alpha:id/search_card")).click();
            $(id("org.wikipedia.alpha:id/search_src_text")).sendKeys("Java");
        });

        step("Проверка результата поиска", () -> {
            $$(id("org.wikipedia.alpha:id/fragment_search_results"))
                    .shouldHave(sizeGreaterThan(0));
        });
    }

    @Test
    @DisplayName ("Проверка перехода на статью")
    void successfulSecondSearchForNewVersionWikiTest() {

        step("Переход на страницу поиска", () -> {
            back();
            $(id("org.wikipedia.alpha:id/nav_tab_search")).click();
            $(id("org.wikipedia.alpha:id/design_bottom_sheet"))
                    .shouldBe(visible);
            back();
        });

        step("Ввод поискового запроса", () -> {
            $(id("org.wikipedia.alpha:id/search_card")).click();
            $(id("org.wikipedia.alpha:id/search_src_text")).sendKeys("Java");
        });

        step("Открытие статьи", () -> {
            $$(className("android.widget.TextView")).findBy(text("Java")).click();
        });

        step("Проверка открытия статьи", () -> {
            $$(className("android.webkit.WebView"))
                    .findBy(text("Java"))
                    .shouldBe(visible);
        });
    }
}