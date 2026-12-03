package com.fyber.inneractive.sdk.renderers;

import android.content.Context;
import com.fyber.inneractive.sdk.config.IAConfigManager;
import com.fyber.inneractive.sdk.config.x0;
import com.fyber.inneractive.sdk.external.InneractiveAdSpot;
import com.fyber.inneractive.sdk.flow.v0;
import com.fyber.inneractive.sdk.flow.w0;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class f extends i0 {
    public f(com.fyber.inneractive.sdk.player.t tVar) {
        super(tVar);
    }

    @Override // com.fyber.inneractive.sdk.renderers.i0
    public final com.fyber.inneractive.sdk.player.controller.b a(InneractiveAdSpot inneractiveAdSpot, v0 v0Var) {
        if (this.a == null) {
            Object selectedUnitController = inneractiveAdSpot.getSelectedUnitController();
            boolean zIsOverlayOutside = selectedUnitController instanceof w0 ? ((w0) selectedUnitController).isOverlayOutside() : false;
            com.fyber.inneractive.sdk.player.n nVar = this.c;
            com.fyber.inneractive.sdk.player.ui.s sVar = this.b;
            x0 x0Var = inneractiveAdSpot.getAdContent().d;
            com.fyber.inneractive.sdk.config.global.r rVar = v0Var.c;
            boolean z = IAConfigManager.Q.l;
            this.a = new com.fyber.inneractive.sdk.player.controller.g(nVar, sVar, x0Var, rVar, zIsOverlayOutside, a());
        }
        return this.a;
    }

    @Override // com.fyber.inneractive.sdk.renderers.i0
    public final void b() {
        this.c.getClass();
    }

    @Override // com.fyber.inneractive.sdk.renderers.i0
    public final com.fyber.inneractive.sdk.player.ui.m a(Context context, com.fyber.inneractive.sdk.config.global.r rVar) {
        if (this.b == null) {
            this.b = new com.fyber.inneractive.sdk.player.ui.i(context, new com.fyber.inneractive.sdk.player.ui.f(), this.c, rVar, a());
        }
        return this.b;
    }

    @Override // com.fyber.inneractive.sdk.renderers.i0
    public final void a(com.fyber.inneractive.sdk.player.e eVar) {
        this.c.getClass();
        eVar.a();
    }
}
