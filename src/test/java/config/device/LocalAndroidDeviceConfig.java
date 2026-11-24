package config.device;

import org.aeonbits.owner.Config;
@Config.Sources({
        "classpath:Local-android.properties"
})

public interface LocalAndroidDeviceConfig  extends Config{

    @Key("device.name")
    @DefaultValue("M2012K11AG")
    String getDeviceName();

    @Key("platform.name")
    @DefaultValue("Android")
    String getPlatformName();

    @Key("platform.version")
    @DefaultValue("13.0")
    String getPlatformVersion();
}
