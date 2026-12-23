package tests;

import base.TestBaseIos;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.condition.EnabledIfSystemProperty;
import screens.ios.IosMainScreen;
import screens.ios.IosTextScreen;

public class IosSearchTests extends TestBaseIos {

    IosMainScreen mainScreen = new IosMainScreen();
    IosTextScreen textScreen = new IosTextScreen();

    @Test
    @DisplayName("Проверка перехода по кнопке Text")
    @EnabledIfSystemProperty(named = "deviceHost", matches = "browserstack")
    void successButtonTextTest() {

        mainScreen.clickButtonText();
        textScreen.checkText("Waiting for text input.");

    }

    @Test
    @DisplayName("Проверка перехода по кнопке Alert")
    @EnabledIfSystemProperty(named = "deviceHost", matches = "browserstack")
    void successButtonAlertTest() {

        mainScreen.clickButtonAlert();
        mainScreen.checkAlertText("This is a native alert.");

    }

    @Test
    @DisplayName("Проверка закрытия Alert")
    @EnabledIfSystemProperty(named = "deviceHost", matches = "browserstack")
    void successButtonAlertTest2() {

        mainScreen.clickButtonAlert();
        mainScreen.closeAlert();
    }
}