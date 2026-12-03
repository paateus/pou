package com.fyber.inneractive.sdk.flow;

import com.fyber.inneractive.sdk.util.w1;
import com.fyber.inneractive.sdk.util.x1;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class q0 implements w1 {
    public final /* synthetic */ r0 a;

    public q0(r0 r0Var) {
        this.a = r0Var;
    }

    @Override // com.fyber.inneractive.sdk.util.w1
    public final void a() {
        Runnable runnable = this.a.n;
        if (runnable != null) {
            com.fyber.inneractive.sdk.util.r.b.post(runnable);
        }
        r0 r0Var = this.a;
        x1 x1Var = r0Var.o;
        if (x1Var != null) {
            x1Var.e = null;
            r0Var.o = null;
        }
    }
}
