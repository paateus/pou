package com.fyber.inneractive.sdk.config;

import android.content.Context;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class d0 implements Runnable {
    public final /* synthetic */ e0 a;

    public d0(e0 e0Var) {
        this.a = e0Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.a.a.L = new com.fyber.inneractive.sdk.measurement.e();
        e0 e0Var = this.a;
        com.fyber.inneractive.sdk.measurement.e eVar = e0Var.a.L;
        Context context = e0Var.b;
        if (eVar.a) {
            return;
        }
        eVar.a = true;
        com.fyber.inneractive.sdk.util.r.b.post(new com.fyber.inneractive.sdk.measurement.d(eVar, context));
    }
}
