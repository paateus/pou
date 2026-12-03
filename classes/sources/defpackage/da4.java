package defpackage;

import com.google.android.libraries.ads.mobile.sdk.common.AdChoicesPlacement;
import com.google.android.libraries.ads.mobile.sdk.nativead.NativeAd;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public abstract /* synthetic */ class da4 {
    public static final /* synthetic */ int[] a;
    public static final /* synthetic */ int[] b;
    public static final /* synthetic */ int[] c;

    static {
        int[] iArr = new int[NativeAd.SwipeGestureDirection.values().length];
        try {
            iArr[NativeAd.SwipeGestureDirection.b.ordinal()] = 1;
        } catch (NoSuchFieldError unused) {
        }
        try {
            iArr[NativeAd.SwipeGestureDirection.c.ordinal()] = 2;
        } catch (NoSuchFieldError unused2) {
        }
        try {
            iArr[NativeAd.SwipeGestureDirection.d.ordinal()] = 3;
        } catch (NoSuchFieldError unused3) {
        }
        try {
            iArr[NativeAd.SwipeGestureDirection.e.ordinal()] = 4;
        } catch (NoSuchFieldError unused4) {
        }
        a = iArr;
        int[] iArr2 = new int[AdChoicesPlacement.values().length];
        try {
            iArr2[AdChoicesPlacement.b.ordinal()] = 1;
        } catch (NoSuchFieldError unused5) {
        }
        try {
            iArr2[AdChoicesPlacement.c.ordinal()] = 2;
        } catch (NoSuchFieldError unused6) {
        }
        try {
            iArr2[AdChoicesPlacement.d.ordinal()] = 3;
        } catch (NoSuchFieldError unused7) {
        }
        try {
            iArr2[AdChoicesPlacement.e.ordinal()] = 4;
        } catch (NoSuchFieldError unused8) {
        }
        b = iArr2;
        int[] iArr3 = new int[NativeAd.NativeMediaAspectRatio.values().length];
        try {
            iArr3[NativeAd.NativeMediaAspectRatio.a.ordinal()] = 1;
        } catch (NoSuchFieldError unused9) {
        }
        try {
            iArr3[NativeAd.NativeMediaAspectRatio.b.ordinal()] = 2;
        } catch (NoSuchFieldError unused10) {
        }
        try {
            iArr3[NativeAd.NativeMediaAspectRatio.c.ordinal()] = 3;
        } catch (NoSuchFieldError unused11) {
        }
        try {
            iArr3[NativeAd.NativeMediaAspectRatio.d.ordinal()] = 4;
        } catch (NoSuchFieldError unused12) {
        }
        try {
            iArr3[NativeAd.NativeMediaAspectRatio.e.ordinal()] = 5;
        } catch (NoSuchFieldError unused13) {
        }
        c = iArr3;
    }
}
