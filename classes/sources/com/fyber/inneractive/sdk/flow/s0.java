package com.fyber.inneractive.sdk.flow;

import com.fyber.inneractive.sdk.config.enums.UnitDisplayType;
import com.fyber.inneractive.sdk.ui.IAmraidWebViewController;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class s0 extends y {
    public IAmraidWebViewController j;

    public s0(com.fyber.inneractive.sdk.config.x0 x0Var, com.fyber.inneractive.sdk.config.global.r rVar) {
        super(x0Var, rVar);
    }

    @Override // com.fyber.inneractive.sdk.flow.z
    public final boolean b() {
        com.fyber.inneractive.sdk.config.q0 q0Var;
        UnitDisplayType unitDisplayType;
        com.fyber.inneractive.sdk.config.x0 x0Var = this.d;
        if (x0Var == null || (q0Var = ((com.fyber.inneractive.sdk.config.w0) x0Var).c) == null || (unitDisplayType = q0Var.b) == null) {
            return false;
        }
        return unitDisplayType.isFullscreenUnit();
    }

    @Override // com.fyber.inneractive.sdk.flow.z
    public final boolean c() {
        IAmraidWebViewController iAmraidWebViewController = this.j;
        return (iAmraidWebViewController == null || iAmraidWebViewController.b == null) ? false : true;
    }

    @Override // com.fyber.inneractive.sdk.flow.z
    public final void destroy() {
        k3 k3Var;
        com.fyber.inneractive.sdk.flow.promo.ignite.e eVar = this.h;
        if (eVar != null) {
            eVar.g();
            eVar.d.clear();
            this.h = null;
        }
        IAmraidWebViewController iAmraidWebViewController = this.j;
        if (iAmraidWebViewController != null) {
            com.fyber.inneractive.sdk.measurement.tracker.e eVar2 = iAmraidWebViewController.I;
            if (eVar2 != null && (k3Var = eVar2.a) != null) {
                try {
                    k3Var.c();
                } catch (Throwable unused) {
                }
                com.fyber.inneractive.sdk.util.r.b.postDelayed(new com.fyber.inneractive.sdk.measurement.tracker.c(eVar2), 1000L);
                eVar2.a = null;
                eVar2.b = null;
            }
            this.j.e();
            this.j = null;
        }
    }

    @Override // com.fyber.inneractive.sdk.flow.z
    public boolean isVideoAd() {
        return false;
    }
}
