package com.fyber.inneractive.sdk.renderers;

import com.fyber.inneractive.sdk.flow.y0;
import com.fyber.inneractive.sdk.util.IAlog;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class d0 implements com.fyber.inneractive.sdk.ui.controller.c {
    public final /* synthetic */ f0 a;

    public d0(f0 f0Var) {
        this.a = f0Var;
    }

    @Override // com.fyber.inneractive.sdk.ui.controller.c
    public final void t() {
        f0 f0Var = this.a;
        boolean z = f0Var.m;
        if (z) {
            return;
        }
        if (f0Var.b != null && !z) {
            f0Var.m = true;
            IAlog.a("%sTracking impression", IAlog.a(f0Var));
            com.fyber.inneractive.sdk.flow.nativead.trackers.a aVar = new com.fyber.inneractive.sdk.flow.nativead.trackers.a((y0) f0Var.b);
            f0Var.n = aVar;
            aVar.a(f0Var);
        }
        f0Var.E();
    }
}
