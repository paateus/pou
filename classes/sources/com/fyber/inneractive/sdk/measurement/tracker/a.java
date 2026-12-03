package com.fyber.inneractive.sdk.measurement.tracker;

import com.fyber.inneractive.sdk.util.IAlog;
import com.fyber.inneractive.sdk.web.m;
import defpackage.bo1;
import defpackage.d30;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class a extends e {
    public a(to1 to1Var, m mVar) {
        super(to1Var, mVar);
    }

    @Override // com.fyber.inneractive.sdk.measurement.tracker.e
    public final void a(m mVar) {
        super.a(mVar);
        try {
            g3 g3VarA = g3.a(this.a);
            this.b = g3VarA;
            g3VarA.c();
        } catch (Throwable unused) {
        }
    }

    @Override // com.fyber.inneractive.sdk.measurement.tracker.e
    public final m3 b() {
        try {
            return m3.a(d30.HTML_DISPLAY, cy0.c, bo1.NATIVE, bo1.NONE, false);
        } catch (Throwable unused) {
            return null;
        }
    }

    @Override // com.fyber.inneractive.sdk.measurement.tracker.e
    public final void c() {
        g3 g3Var;
        if (this.c || this.a == null || (g3Var = this.b) == null) {
            return;
        }
        this.c = true;
        try {
            g3Var.b();
        } catch (Throwable unused) {
        }
    }

    @Override // com.fyber.inneractive.sdk.measurement.tracker.e
    public final void a() {
        IAlog.f("%s Unsupported functionality for non video MRAID ads", IAlog.a(this));
    }
}
