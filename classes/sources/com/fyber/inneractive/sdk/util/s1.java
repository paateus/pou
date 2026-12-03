package com.fyber.inneractive.sdk.util;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class s1 implements Runnable {
    public final /* synthetic */ String a;
    public final /* synthetic */ u1 b;

    public s1(u1 u1Var, String str) {
        this.b = u1Var;
        this.a = str;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.b.c.getSharedPreferences("fyber.ua", 0).edit().putString("ua", this.a).apply();
    }
}
