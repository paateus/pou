package com.unity3d.ads.core.data.repository;

import defpackage.mg1;
import defpackage.mh0;
import defpackage.r10;
import gatewayprotocol.v1.DynamicDeviceInfoOuterClass;
import gatewayprotocol.v1.PiiOuterClass;
import gatewayprotocol.v1.StaticDeviceInfoOuterClass;
import java.util.List;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes2.dex */
public interface DeviceInfoRepository {
    StaticDeviceInfoOuterClass.StaticDeviceInfo cachedStaticDeviceInfo();

    DynamicDeviceInfoOuterClass.DynamicDeviceInfo dynamicDeviceInfoWithAccelerometer();

    mg1 getAllowedPii();

    String getAnalyticsUserId();

    String getAppName();

    Object getAuidByteString(r10 r10Var);

    Object getAuidString(r10 r10Var);

    double getBatteryLevel();

    int getBatteryStatus();

    String getBundleVersion();

    DynamicDeviceInfoOuterClass.ConnectionType getConnectionType();

    String getConnectionTypeStr();

    int getCurrentUiTheme();

    DynamicDeviceInfoOuterClass.DynamicDeviceInfo getDynamicDeviceInfo();

    boolean getHasInternet();

    Object getIdfi(r10 r10Var);

    String getInstallSource();

    String getLanguage();

    boolean getLimitedTracking();

    List<String> getLocaleList();

    String getManufacturer();

    double getMaxVolume();

    String getModel();

    String getNetworkOperator();

    String getOrientation();

    String getOsVersion();

    PiiOuterClass.Pii getPiiData();

    int getRingerMode();

    int getScreenHeight();

    int getScreenWidth();

    long getSystemBootTime();

    long getTotalDiskSpace();

    long getTotalRamMemory();

    Object getUnityBuildGuid(r10 r10Var);

    double getVolume();

    mh0 getVolumeSettingsChange();

    Object staticDeviceInfo(r10 r10Var);
}
