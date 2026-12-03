package com.fyber.inneractive.sdk.web;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class n0 implements Runnable {
    public final /* synthetic */ o0 a;

    public n0(o0 o0Var) {
        this.a = o0Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        try {
            this.a.a.evictAll();
        } catch (Throwable unused) {
        }
    }
}
