package com.fyber.inneractive.sdk.flow;

import com.fyber.inneractive.sdk.util.IAlog;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class c0 implements Runnable {
    public final /* synthetic */ d0 a;

    public c0(d0 d0Var) {
        this.a = d0Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        d0 d0Var = this.a;
        d0Var.getClass();
        IAlog.a("%sRe-enabling clicks, grace period has passed", IAlog.a(d0Var));
        d0 d0Var2 = this.a;
        d0Var2.f = true;
        d0Var2.g = null;
    }
}
