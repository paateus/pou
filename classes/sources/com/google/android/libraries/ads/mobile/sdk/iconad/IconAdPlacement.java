package com.google.android.libraries.ads.mobile.sdk.iconad;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class IconAdPlacement {
    public static final IconAdPlacement b;
    public static final IconAdPlacement c;
    public static final IconAdPlacement d;
    public static final IconAdPlacement e;
    public static final IconAdPlacement f;
    public static final IconAdPlacement g;
    public static final IconAdPlacement h;
    public static final IconAdPlacement i;
    public static final IconAdPlacement j;
    public static final IconAdPlacement k;
    public static final /* synthetic */ IconAdPlacement[] l;
    public final int a;

    static {
        IconAdPlacement iconAdPlacement = new IconAdPlacement("UNSPECIFIED", 0, 1);
        b = iconAdPlacement;
        IconAdPlacement iconAdPlacement2 = new IconAdPlacement("BROWSER", 1, 2);
        c = iconAdPlacement2;
        IconAdPlacement iconAdPlacement3 = new IconAdPlacement("FOLDER", 2, 3);
        d = iconAdPlacement3;
        IconAdPlacement iconAdPlacement4 = new IconAdPlacement("HOME", 3, 4);
        e = iconAdPlacement4;
        IconAdPlacement iconAdPlacement5 = new IconAdPlacement("LOCKSCREEN", 4, 5);
        f = iconAdPlacement5;
        IconAdPlacement iconAdPlacement6 = new IconAdPlacement("MINUS_ONE_SCREEN", 5, 6);
        g = iconAdPlacement6;
        IconAdPlacement iconAdPlacement7 = new IconAdPlacement("NOTIFICATION", 6, 7);
        h = iconAdPlacement7;
        IconAdPlacement iconAdPlacement8 = new IconAdPlacement("SEARCH", 7, 8);
        i = iconAdPlacement8;
        IconAdPlacement iconAdPlacement9 = new IconAdPlacement("SHARE", 8, 9);
        j = iconAdPlacement9;
        IconAdPlacement iconAdPlacement10 = new IconAdPlacement("STORE", 9, 10);
        k = iconAdPlacement10;
        IconAdPlacement[] iconAdPlacementArr = {iconAdPlacement, iconAdPlacement2, iconAdPlacement3, iconAdPlacement4, iconAdPlacement5, iconAdPlacement6, iconAdPlacement7, iconAdPlacement8, iconAdPlacement9, iconAdPlacement10};
        l = iconAdPlacementArr;
        jc0.a(iconAdPlacementArr);
    }

    public IconAdPlacement(String str, int i2, int i3) {
        this.a = i3;
    }

    public static IconAdPlacement[] values() {
        return (IconAdPlacement[]) l.clone();
    }

    public final int d() {
        return this.a;
    }
}
