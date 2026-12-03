package com.unity3d.ads.core.data.datasource;

import defpackage.mh0;
import gatewayprotocol.v1.DynamicDeviceInfoOuterClass;
import java.util.List;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes2.dex */
public interface DynamicDeviceInfoDataSource {
    DynamicDeviceInfoOuterClass.DynamicDeviceInfo fetch(boolean z);

    double getBatteryLevel();

    int getBatteryStatus();

    DynamicDeviceInfoOuterClass.ConnectionType getConnectionType();

    String getConnectionTypeStr();

    int getCurrentUiTheme();

    String getLanguage();

    List<String> getLocaleList();

    double getMaxVolume();

    String getNetworkOperator();

    String getOrientation();

    int getRingerMode();

    int getScreenHeight();

    int getScreenWidth();

    double getVolume();

    mh0 getVolumeSettingsChange();

    boolean hasInternet();

    boolean isLimitAdTrackingEnabled();
}
