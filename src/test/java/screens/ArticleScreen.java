package screens;

import com.codeborne.selenide.ElementsCollection;
import com.codeborne.selenide.SelenideElement;
import io.qameta.allure.Step;

import static com.codeborne.selenide.Condition.text;
import static com.codeborne.selenide.Condition.visible;
import static com.codeborne.selenide.Selenide.$$;
import static org.openqa.selenium.By.className;

public class ArticleScreen {

    // Elements
    private ElementsCollection titleArticle = $$(className("android.webkit.WebView"));

    //Actions
    @Step ("Проверка открытия статьи")
    public void checkOpenArticle () {
        titleArticle.findBy(text("Java")).shouldBe(visible);
    }
}
