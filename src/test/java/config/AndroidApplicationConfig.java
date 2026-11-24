package config;

import org.aeonbits.owner.Config;

public interface AndroidApplicationConfig extends Config {

    @Key("app.version")
    @DefaultValue("bs://45f1f85db126bec2f285441699a785d0b96950fd")
    String getAppVersion();

    @Key("app.package")
    @DefaultValue("org.wikipedia.alpha")
    String getAppPackage();

    @Key("app.activity")
    @DefaultValue("org.wikipedia.main.MainActivity")
    String getAppActivity();
}
