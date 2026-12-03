package com.google.ads.mediation.common;

import com.google.android.gms.ads.MobileAds;
import com.google.android.gms.ads.VersionInfo;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class AgeRestrictedTreatmentUtils {
    public static final AgeRestrictedTreatmentUtils INSTANCE = new AgeRestrictedTreatmentUtils();

    private AgeRestrictedTreatmentUtils() {
    }

    public static final boolean runtimeGmaSdkSupportsChildAgeRestrictedTreatment(VersionInfo versionInfo) {
        versionInfo.getClass();
        return VersionInfoCompareUtils.isVersionGreaterThanOrEqualTo(versionInfo, new VersionInfo(1, 2, 0));
    }

    public static /* synthetic */ boolean runtimeGmaSdkSupportsChildAgeRestrictedTreatment$default(VersionInfo versionInfo, int i, Object obj) {
        if ((i & 1) != 0) {
            versionInfo = MobileAds.getVersion();
            versionInfo.getClass();
        }
        return runtimeGmaSdkSupportsChildAgeRestrictedTreatment(versionInfo);
    }

    public static final boolean runtimeGmaSdkSupportsChildAgeRestrictedTreatment() {
        return runtimeGmaSdkSupportsChildAgeRestrictedTreatment$default(null, 1, null);
    }
}
