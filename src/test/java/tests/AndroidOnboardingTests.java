package tests;

import base.TestBase;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import screens.OnboardScreens;

import static io.qameta.allure.Allure.step;

public class AndroidOnboardingTests extends TestBase {

    OnboardScreens screens = new OnboardScreens();

    @Test
    @DisplayName("Проверка экранов онбординга")
    void  onboardingTest() {
        screens.checkScreen(screens.titleFirstScreen);
        screens.nextScreen();
        screens.checkScreen(screens.titleSecondScreen);
        screens.nextScreen();
        screens.checkScreen(screens.titleThirdScreen);
        screens.nextScreen();
        screens.checkScreen(screens.titleFourthScreen);
    }
}
