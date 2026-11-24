package config.device;

import org.aeonbits.owner.Config;

@Config.Sources({
        "classpath:${device}.properties"
})

public interface BrowserstackAndroidDeviceConfig extends Config{

    @Key("platform.name")
    @DefaultValue("android")
    String getPlatformName();

    @Key("device.name")
    @DefaultValue("Samsung Galaxy S22 Ultra")
    String getDeviceName();

    @Key("platform.version")
    @DefaultValue("12.0")
    String getPlatformVersion();
}
