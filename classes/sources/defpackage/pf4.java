package defpackage;

import com.google.android.libraries.ads.mobile.sdk.nativead.NativeAd;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public abstract /* synthetic */ class pf4 {
    public static final /* synthetic */ int[] a;

    static {
        int[] iArr = new int[NativeAd.NativeAdType.values().length];
        try {
            iArr[NativeAd.NativeAdType.b.ordinal()] = 1;
        } catch (NoSuchFieldError unused) {
        }
        try {
            iArr[NativeAd.NativeAdType.a.ordinal()] = 2;
        } catch (NoSuchFieldError unused2) {
        }
        a = iArr;
    }
}
