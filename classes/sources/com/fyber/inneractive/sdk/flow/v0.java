package com.fyber.inneractive.sdk.flow;

import com.fyber.inneractive.sdk.config.enums.UnitDisplayType;
import com.fyber.inneractive.sdk.external.InneractiveAdRequest;
import com.fyber.inneractive.sdk.util.IAlog;
import java.util.ArrayList;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class v0 extends y {
    public com.fyber.inneractive.sdk.player.t j;
    public boolean k;

    public v0(com.fyber.inneractive.sdk.config.x0 x0Var, com.fyber.inneractive.sdk.config.global.r rVar, com.fyber.inneractive.sdk.response.g gVar, InneractiveAdRequest inneractiveAdRequest) {
        super(x0Var, rVar);
        this.k = false;
        this.b = gVar;
        this.a = inneractiveAdRequest;
    }

    @Override // com.fyber.inneractive.sdk.flow.z
    public final boolean b() {
        com.fyber.inneractive.sdk.config.y0 y0Var;
        com.fyber.inneractive.sdk.config.x0 x0Var = this.d;
        if (x0Var == null || (y0Var = ((com.fyber.inneractive.sdk.config.w0) x0Var).f) == null) {
            IAlog.f("%s : isFullscreenAd() called with unit config: %s or mUnitConfig.getVideo is null", IAlog.a(this), this.d);
            return false;
        }
        UnitDisplayType unitDisplayType = y0Var.j;
        return UnitDisplayType.INTERSTITIAL.equals(unitDisplayType) || UnitDisplayType.REWARDED.equals(unitDisplayType) || UnitDisplayType.VERTICAL.equals(unitDisplayType);
    }

    @Override // com.fyber.inneractive.sdk.flow.z
    public final boolean c() {
        return this.j != null;
    }

    @Override // com.fyber.inneractive.sdk.flow.z
    public final void destroy() {
        com.fyber.inneractive.sdk.player.n nVar;
        com.fyber.inneractive.sdk.flow.promo.ignite.e eVar = this.h;
        if (eVar != null) {
            eVar.g();
            eVar.d.clear();
            this.h = null;
        }
        com.fyber.inneractive.sdk.player.t tVar = this.j;
        if (tVar != null) {
            com.fyber.inneractive.sdk.player.b bVar = tVar.a;
            if (bVar != null && (nVar = bVar.b) != null) {
                nVar.i = true;
                int i = 0;
                IAlog.a("IAMediaPlayerFlowManager: destroy", new Object[0]);
                nVar.a();
                com.fyber.inneractive.sdk.flow.endcard.b bVarA = nVar.u.b.a();
                if (bVarA != null) {
                    bVarA.destroy();
                }
                if (nVar.a != null) {
                    IAlog.a("%s : destroy() : playerController being destroyed", com.fyber.inneractive.sdk.player.f.class.getSimpleName());
                    nVar.a.a();
                    nVar.a = null;
                }
                nVar.l = null;
                com.fyber.inneractive.sdk.flow.endcard.k kVar = nVar.u;
                if (kVar != null) {
                    com.fyber.inneractive.sdk.flow.endcard.m mVar = kVar.b;
                    ArrayList arrayList = mVar.a;
                    int size = arrayList.size();
                    while (i < size) {
                        Object obj = arrayList.get(i);
                        i++;
                        ((com.fyber.inneractive.sdk.flow.endcard.b) obj).destroy();
                    }
                    mVar.a.clear();
                    mVar.b.clear();
                    mVar.c = -1;
                }
                com.fyber.inneractive.sdk.player.ui.remote.g gVar = nVar.v;
                if (gVar != null) {
                    gVar.a.a();
                }
                com.fyber.inneractive.sdk.flow.promo.store.b bVar2 = nVar.w;
                if (bVar2 != null) {
                    bVar2.e();
                }
            }
            this.j = null;
        }
    }

    @Override // com.fyber.inneractive.sdk.flow.z
    public boolean isVideoAd() {
        return true;
    }
}
