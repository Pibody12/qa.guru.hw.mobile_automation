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

        step("Проверяем первый экран онбординга", () -> {
            screens.checkScreen(screens.titleFirstScreen);
        });

        step("Переходим на следующий экран онбординка", () -> {
            screens.nextScreen();
        });

        step("Проверяем второй экран онбординга", () -> {
            screens.checkScreen(screens.titleSecondScreen);
        });

        step("Переходим на следующий экран онбординка", () -> {
            screens.nextScreen();
        });

        step("Проверяем первый экран онбординга", () -> {
            screens.checkScreen(screens.titleThirdScreen);
        });

        step("Переходим на следующий экран онбординка", () -> {
            screens.nextScreen();
        });

        step("Проверяем первый экран онбординга", () -> {
            screens.checkScreen(screens.titleFourthScreen);
        });
    }
}
