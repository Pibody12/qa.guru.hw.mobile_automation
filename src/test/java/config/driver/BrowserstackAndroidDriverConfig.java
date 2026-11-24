package config.driver;

import org.aeonbits.owner.Config;

@Config.Sources({
        "classpath:Browserstack-Android.properties"
})

public interface BrowserstackAndroidDriverConfig extends Config {

    @Key("automation.name")
    @DefaultValue("UiAutomator2")
    String getAutomationName();

    @Key("app.version")
    @DefaultValue("bs://45f1f85db126bec2f285441699a785d0b96950fd")
    String getAppVersion();

    @Key("appium.version")
    @DefaultValue("2.12.1")
    String getAppiumVersion();

    @Key("project.name")
    @DefaultValue("First Java Project")
    String getProjectName();

    @Key("build.name")
    @DefaultValue("browserstack-build-1")
    String getBuildName();

    @Key("session.name")
    @DefaultValue("android test")
    String getSessionName();

    @Key("browserstack.hub")
    @DefaultValue("https://hub.browserstack.com/wd/hub")
    String getBrowserstackHub();
}
