package com.unity3d.ads.core.data.datasource;

import defpackage.r10;
import gatewayprotocol.v1.StaticDeviceInfoOuterClass;
import java.util.List;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes2.dex */
public interface StaticDeviceInfoDataSource {
    Object fetch(List<String> list, r10 r10Var);

    StaticDeviceInfoOuterClass.StaticDeviceInfo fetchCached();

    String getAnalyticsUserId();

    String getAppName();

    Object getAuid(r10 r10Var);

    String getBundleVersion();

    Object getIdfi(r10 r10Var);

    String getInstallSource();

    String getManufacturer();

    String getModel();

    String getOsVersion();

    long getSystemBootTime();

    long getTotalDiskSpace();

    long getTotalRamMemory();

    Object getUnityBuildGuid(r10 r10Var);
}
