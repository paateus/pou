package com.google.ads.mediation.common;

import com.google.android.gms.ads.VersionInfo;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class VersionInfoCompareUtils {
    public static final VersionInfoCompareUtils INSTANCE = new VersionInfoCompareUtils();

    private VersionInfoCompareUtils() {
    }

    public static final boolean isVersionGreaterThanOrEqualTo(VersionInfo versionInfo, VersionInfo versionInfo2) {
        versionInfo.getClass();
        versionInfo2.getClass();
        if (versionInfo.getMajorVersion() > versionInfo2.getMajorVersion()) {
            return true;
        }
        if (versionInfo.getMajorVersion() == versionInfo2.getMajorVersion()) {
            if (versionInfo.getMinorVersion() > versionInfo2.getMinorVersion()) {
                return true;
            }
            if (versionInfo.getMinorVersion() == versionInfo2.getMinorVersion() && versionInfo.getMicroVersion() >= versionInfo2.getMicroVersion()) {
                return true;
            }
        }
        return false;
    }
}
