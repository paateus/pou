package com.google.android.libraries.ads.mobile.sdk.common;

import com.fyber.inneractive.sdk.external.NativeAdContent;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class AdFormat {
    public static final AdFormat a;
    public static final AdFormat b;
    public static final AdFormat c;
    public static final AdFormat d;
    public static final AdFormat e;
    public static final AdFormat f;
    public static final AdFormat g;
    public static final AdFormat h;
    public static final /* synthetic */ AdFormat[] i;

    static {
        AdFormat adFormat = new AdFormat("BANNER", 0);
        a = adFormat;
        AdFormat adFormat2 = new AdFormat("INTERSTITIAL", 1);
        b = adFormat2;
        AdFormat adFormat3 = new AdFormat("REWARDED", 2);
        c = adFormat3;
        AdFormat adFormat4 = new AdFormat("REWARDED_INTERSTITIAL", 3);
        d = adFormat4;
        AdFormat adFormat5 = new AdFormat("NATIVE", 4);
        e = adFormat5;
        AdFormat adFormat6 = new AdFormat("APP_OPEN_AD", 5);
        f = adFormat6;
        AdFormat adFormat7 = new AdFormat(NativeAdContent.ViewTag.AD_ICON, 6);
        g = adFormat7;
        AdFormat adFormat8 = new AdFormat("SWIPEABLE_INTERSTITIAL", 7);
        h = adFormat8;
        AdFormat[] adFormatArr = {adFormat, adFormat2, adFormat3, adFormat4, adFormat5, adFormat6, adFormat7, adFormat8};
        i = adFormatArr;
        jc0.a(adFormatArr);
    }

    public AdFormat(String str, int i2) {
    }

    public static AdFormat[] values() {
        return (AdFormat[]) i.clone();
    }
}
