package com.fyber.inneractive.sdk.flow;

import com.fyber.inneractive.sdk.util.IAlog;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class m0 implements Runnable {
    public final /* synthetic */ n0 a;

    public m0(n0 n0Var) {
        this.a = n0Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        r0 r0Var = this.a.b;
        if (r0Var.x) {
            r0Var.y = true;
            IAlog.a("%sclose flow paused by an overlay. Deferring fallback close button", IAlog.a(r0Var));
        } else {
            r0Var.e(!r0Var.t);
            this.a.b.n = null;
        }
    }
}
