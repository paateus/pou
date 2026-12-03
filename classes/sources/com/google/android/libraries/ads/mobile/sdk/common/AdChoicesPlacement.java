package com.google.android.libraries.ads.mobile.sdk.common;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class AdChoicesPlacement {
    public static final AdChoicesPlacement b;
    public static final AdChoicesPlacement c;
    public static final AdChoicesPlacement d;
    public static final AdChoicesPlacement e;
    public static final /* synthetic */ AdChoicesPlacement[] f;
    public final int a;

    static {
        AdChoicesPlacement adChoicesPlacement = new AdChoicesPlacement("TOP_LEFT", 0, 0);
        b = adChoicesPlacement;
        AdChoicesPlacement adChoicesPlacement2 = new AdChoicesPlacement("TOP_RIGHT", 1, 1);
        c = adChoicesPlacement2;
        AdChoicesPlacement adChoicesPlacement3 = new AdChoicesPlacement("BOTTOM_RIGHT", 2, 2);
        d = adChoicesPlacement3;
        AdChoicesPlacement adChoicesPlacement4 = new AdChoicesPlacement("BOTTOM_LEFT", 3, 3);
        e = adChoicesPlacement4;
        AdChoicesPlacement[] adChoicesPlacementArr = {adChoicesPlacement, adChoicesPlacement2, adChoicesPlacement3, adChoicesPlacement4};
        f = adChoicesPlacementArr;
        jc0.a(adChoicesPlacementArr);
    }

    public AdChoicesPlacement(String str, int i, int i2) {
        this.a = i2;
    }

    public static AdChoicesPlacement[] values() {
        return (AdChoicesPlacement[]) f.clone();
    }

    public final int d() {
        return this.a;
    }
}
