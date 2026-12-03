package com.vungle.ads.internal.network;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes2.dex */
public abstract class n {
    public static o a(Object obj, h32 h32Var) {
        h32Var.getClass();
        if (h32Var.m()) {
            return new o(h32Var, obj, 0);
        }
        kn.a("rawResponse must be successful response");
        return null;
    }

    public static o a(h32 h32Var) {
        h32Var.getClass();
        if (!h32Var.m()) {
            return new o(h32Var, null, 0);
        }
        kn.a("rawResponse should not be successful response");
        return null;
    }
}
