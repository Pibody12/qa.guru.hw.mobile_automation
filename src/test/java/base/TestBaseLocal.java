package base;

import com.codeborne.selenide.Configuration;
import com.codeborne.selenide.Selenide;
import com.codeborne.selenide.logevents.SelenideLogger;
import config.AndroidDeviceConfig;
import drivers.BrowserstackAndroidDriver;
import drivers.EmulatorAndroidDriver;
import drivers.LocalAndroidDriver;
import helpers.Attach;
import io.qameta.allure.selenide.AllureSelenide;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.BeforeEach;

import static com.codeborne.selenide.Selenide.closeWebDriver;
import static com.codeborne.selenide.Selenide.open;

public class TestBaseLocal {

    private static String deviceHost;

    @BeforeAll
    static void configuration() {
        deviceHost = System.getProperty("deviceHost", "browserstack");
        Configuration.browser = getDriverName(deviceHost);
        Configuration.browserSize = null;
        Configuration.timeout = 30000;
    }

    @BeforeEach
    void addLogger() {
        SelenideLogger.addListener("AllureSelenide", new AllureSelenide());
        open();
    }

    @AfterEach
    void addAttachments() {
        boolean env = "browserstack".equalsIgnoreCase(deviceHost);

        String sessionId = env ? Selenide.sessionId().toString() : null;
        System.out.println("Session Id: " + sessionId);
        Attach.screenshotAs("Last screenshot");
        Attach.pageSource();
        closeWebDriver();

        if (env) Attach.addVideo(sessionId);
    }

    private static String getDriverName(String deviceHost) {
        return switch (deviceHost.toLowerCase()) {
            case "browserstack" -> BrowserstackAndroidDriver.class.getName();
            case "local" -> LocalAndroidDriver.class.getName();
            case "emulator" -> EmulatorAndroidDriver.class.getName();
            default -> throw new IllegalArgumentException("Unknown device host: " + deviceHost);
        };
    }
}
