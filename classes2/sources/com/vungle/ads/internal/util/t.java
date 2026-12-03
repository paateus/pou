package com.vungle.ads.internal.util;

import android.util.Log;
import defpackage.lm0;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes2.dex */
public abstract class t {
    public static void a(String str, String str2, Throwable th) {
        str.getClass();
        str2.getClass();
        th.getClass();
        if (u.a) {
            StringBuilder sb = new StringBuilder();
            str2.getClass();
            sb.append(u.b.g(str2, "xxx.xxx.xxx.xxx"));
            sb.append("; error: ");
            sb.append(th.getLocalizedMessage());
            Log.e(str, sb.toString());
        }
    }

    public static void b(String str, String str2) {
        str.getClass();
        str2.getClass();
        if (u.a) {
            str2.getClass();
            Log.e(str, u.b.g(str2, "xxx.xxx.xxx.xxx"));
        }
    }

    public static void c(String str, String str2) {
        str.getClass();
        str2.getClass();
        if (u.a) {
            str2.getClass();
            Log.w(str, u.b.g(str2, "xxx.xxx.xxx.xxx"));
        }
    }

    public static int a(String str, String str2) {
        str.getClass();
        str2.getClass();
        if (!u.a) {
            return -1;
        }
        str2.getClass();
        return Log.d(str, u.b.g(str2, "xxx.xxx.xxx.xxx"));
    }

    public static void a(String str, lm0 lm0Var) {
        str.getClass();
        lm0Var.getClass();
        if (u.a) {
            String str2 = (String) lm0Var.invoke();
            str2.getClass();
            Log.w(str, u.b.g(str2, "xxx.xxx.xxx.xxx"));
        }
    }
}
