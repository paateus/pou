package com.google.ads.mediation.common;

import com.google.android.gms.ads.MobileAds;
import com.google.android.gms.ads.VersionInfo;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class NativeAdHelper {
    public static final NativeAdHelper INSTANCE = new NativeAdHelper();

    private NativeAdHelper() {
    }

    public static final boolean runtimeGmaSdkListensToAdapterReportedImpressions() {
        VersionInfo version = MobileAds.getVersion();
        version.getClass();
        return VersionInfoCompareUtils.isVersionGreaterThanOrEqualTo(version, new VersionInfo(24, 4, 0));
    }
}
