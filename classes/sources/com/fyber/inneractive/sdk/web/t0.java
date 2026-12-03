package com.fyber.inneractive.sdk.web;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class t0 implements Runnable {
    public final /* synthetic */ v0 a;

    public t0(v0 v0Var) {
        this.a = v0Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        com.fyber.inneractive.sdk.measurement.tracker.e eVar;
        v0 v0Var = this.a;
        if (v0Var.H == null || (eVar = v0Var.I) == null) {
            return;
        }
        eVar.c();
    }
}
