package com.google.android.gms.ads;

import java.util.List;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class MobileAds {
    public static final MobileAds INSTANCE = new MobileAds();

    private MobileAds() {
    }

    public static final RequestConfiguration getRequestConfiguration() {
        com.google.android.libraries.ads.mobile.sdk.common.RequestConfiguration requestConfigurationC = com.google.android.libraries.ads.mobile.sdk.MobileAds.a.c();
        int iD = requestConfigurationC.g().d();
        int iD2 = requestConfigurationC.h().d();
        String strE = requestConfigurationC.e().e();
        List listI = requestConfigurationC.i();
        String strName = requestConfigurationC.c().name();
        AgeRestrictedTreatment ageRestrictedTreatment = AgeRestrictedTreatment.UNSPECIFIED;
        return new RequestConfiguration(iD, iD2, strE, (List<String>) listI, (AgeRestrictedTreatment) Enum.valueOf(AgeRestrictedTreatment.class, strName));
    }

    public static final VersionInfo getVersion() {
        com.google.android.libraries.ads.mobile.sdk.common.VersionInfo versionInfoD = com.google.android.libraries.ads.mobile.sdk.MobileAds.a.d();
        return new VersionInfo(versionInfoD.a(), versionInfoD.c(), versionInfoD.b());
    }
}
