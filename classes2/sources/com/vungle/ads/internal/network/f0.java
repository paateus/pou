package com.vungle.ads.internal.network;

import android.os.Build;
import com.vungle.ads.BuildConfig;
import defpackage.vz0;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes2.dex */
public abstract class f0 {
    public static String a = a();
    public static String b;
    public static String c;

    public static String a() {
        return (vz0.a("Amazon", Build.MANUFACTURER) ? "VungleAmazon/" : "VungleDroid/").concat(BuildConfig.VERSION_NAME);
    }

    public static String b() {
        return b;
    }

    public static void c(String str) {
        str.getClass();
        a = str;
    }

    public static String d() {
        return a;
    }

    public static void b(String str) {
        c = str;
    }

    public static String c() {
        return c;
    }

    public static void a(String str) {
        b = str;
    }
}
