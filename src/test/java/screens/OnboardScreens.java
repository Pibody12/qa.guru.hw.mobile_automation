package screens;

import com.codeborne.selenide.ElementsCollection;
import com.codeborne.selenide.SelenideElement;

import static com.codeborne.selenide.Condition.text;
import static com.codeborne.selenide.Condition.visible;
import static com.codeborne.selenide.Selenide.*;
import static org.openqa.selenium.By.className;

public class OnboardScreens {

    // Title
    public String titleFirstScreen = "All the world's knowledge";
    public String titleSecondScreen = "Data & Privacy";
    public String titleThirdScreen = "Read in more than 300 languages";
    public String titleFourthScreen = "Follow your curiosity";

    // Elements
    private ElementsCollection title = $$(className("android.widget.TextView"));
    private SelenideElement nextButton = $(className("android.widget.Button"));

    // Actions
    public void nextScreen () {
        nextButton.click();
    }

    public void checkScreen (String titleText) {
            title
                .findBy(text(titleText))
                .shouldBe(visible);
    }
}
