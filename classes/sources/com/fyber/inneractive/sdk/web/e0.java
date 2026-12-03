package com.fyber.inneractive.sdk.web;

import com.fyber.inneractive.sdk.ui.IAmraidWebViewController;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class e0 implements f {
    public final com.fyber.inneractive.sdk.mraid.e a;
    public final /* synthetic */ h0 b;

    public e0(h0 h0Var, com.fyber.inneractive.sdk.mraid.e eVar) {
        this.b = h0Var;
        this.a = eVar;
    }

    @Override // com.fyber.inneractive.sdk.web.f
    public final String a() {
        return this.a.c();
    }

    @Override // com.fyber.inneractive.sdk.web.f
    public final void b() {
        com.fyber.inneractive.sdk.mraid.e eVar = this.a;
        if (eVar != null) {
            eVar.d();
        }
    }

    @Override // com.fyber.inneractive.sdk.web.f
    public final String c() {
        return this.a.a;
    }

    @Override // com.fyber.inneractive.sdk.web.f
    public final void d() {
        com.fyber.inneractive.sdk.measurement.tracker.e eVar = ((IAmraidWebViewController) this.b).I;
        if (eVar != null) {
            eVar.a();
        }
        this.a.a();
    }

    public final String toString() {
        return "action = " + this.a.a + " url = " + this.a.c();
    }
}
