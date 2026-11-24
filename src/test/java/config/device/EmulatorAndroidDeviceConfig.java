package config.device;

import org.aeonbits.owner.Config;

@Config.Sources({
        "classpath:Emulator-android.properties"
})

public interface EmulatorAndroidDeviceConfig extends Config{

    @Key("device.name")
    @DefaultValue("emulator-5554")
    String getDeviceName();

    @Key("platform.name")
    @DefaultValue("Android")
    String getPlatformName();

    @Key("platform.version")
    @DefaultValue("12.0")
    String getPlatformVersion();
}
