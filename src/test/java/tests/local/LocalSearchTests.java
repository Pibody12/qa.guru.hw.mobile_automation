package tests.local;


import base.TestBaseLocal;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static com.codeborne.selenide.Condition.text;
import static com.codeborne.selenide.Condition.visible;
import static com.codeborne.selenide.Selenide.*;
import static io.appium.java_client.AppiumBy.androidUIAutomator;
import static io.appium.java_client.AppiumBy.id;
import static io.qameta.allure.Allure.step;
import static org.openqa.selenium.By.className;

public class LocalSearchTests extends TestBaseLocal {

    @Test
    @DisplayName("Проверка поиска на эмуляторе/локальном устройстве")
    void successfulSearchForNewVersionWikiTest() {

        step("Переход на страницу поиска", () -> {
            back();
            $(id("org.wikipedia.alpha:id/nav_tab_search")).click();
            back();
        });

        step("Ввод поискового запроса", () -> {
            $(id("org.wikipedia.alpha:id/search_card")).click();
            $(id("org.wikipedia.alpha:id/search_src_text")).sendKeys("Appium");
        });
    }

    @Test
    @DisplayName ("Проверка перехода на статью эмулятор/локальное устройство")
    void successfulSecondSearchForNewVersionWikiTest() {

        step("Переход на страницу поиска", () -> {
            back();
            $(id("org.wikipedia.alpha:id/nav_tab_search")).click();
            back();
        });

        step("Ввод поискового запроса", () -> {
            $(id("org.wikipedia.alpha:id/search_card")).click();
            $(id("org.wikipedia.alpha:id/search_src_text")).sendKeys("quality assurance");
        });

        step("Открытие статьи", () -> {
            $(androidUIAutomator(
                    "new UiSelector().className(\"android.view.View\").childSelector(new UiSelector().text(\"Quality assurance\"))"
            )).click();
        });

        step("Проверка результата поиска", () -> {
            $$(className("android.webkit.WebView"))
                    .findBy(text("Quality assurance"))
                    .shouldBe(visible);
        });
    }
}