package com.fyber.inneractive.sdk.flow.promo.ignite;

import com.fyber.inneractive.sdk.external.InneractiveAdRequest;
import com.fyber.inneractive.sdk.flow.promo.ignite.controller.k;
import com.fyber.inneractive.sdk.flow.promo.ignite.controller.m;
import com.fyber.inneractive.sdk.flow.x;
import com.fyber.inneractive.sdk.flow.y;
import com.fyber.inneractive.sdk.ignite.o;
import com.fyber.inneractive.sdk.network.t;
import com.fyber.inneractive.sdk.util.IAlog;
import com.fyber.inneractive.sdk.util.i0;
import com.fyber.inneractive.sdk.util.r;
import com.fyber.inneractive.sdk.util.v;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class e extends com.fyber.inneractive.sdk.flow.promo.a implements k, c {
    public static final String m = IAlog.a(e.class);
    public final a i;
    public final y j;
    public final long k;
    public String l;

    public e(com.fyber.inneractive.sdk.flow.promo.ignite.model.a aVar, com.fyber.inneractive.sdk.response.e eVar, InneractiveAdRequest inneractiveAdRequest, y yVar, long j) {
        super(inneractiveAdRequest, eVar);
        this.i = new a(aVar);
        this.j = yVar;
        this.c = aVar.e;
        this.k = j;
    }

    @Override // com.fyber.inneractive.sdk.flow.promo.ignite.controller.k
    public final void a() {
        a aVar = this.i;
        aVar.b = true;
        IAlog.a("%s: webpage preloaded successfully in %d ms", m, Long.valueOf(aVar.c > 0 ? System.currentTimeMillis() - aVar.c : 0L));
    }

    @Override // com.fyber.inneractive.sdk.flow.promo.ignite.controller.k
    public final void b() {
        this.g = true;
        com.fyber.inneractive.sdk.flow.promo.observer.c cVarD = d();
        IAlog.a("PromoManager: notifyObservers: %s isShown: %s isClicked: %s", cVarD.c, Boolean.valueOf(cVarD.a), Boolean.valueOf(cVarD.b));
        a(cVarD);
    }

    @Override // com.fyber.inneractive.sdk.flow.promo.ignite.controller.k
    public final void c() {
        this.i.b = false;
        r.b.post(new d(this));
    }

    @Override // com.fyber.inneractive.sdk.flow.promo.a
    public final com.fyber.inneractive.sdk.flow.promo.observer.c d() {
        return new com.fyber.inneractive.sdk.flow.promo.observer.c(f(), this.g, com.fyber.inneractive.sdk.flow.promo.observer.b.IGNITE, 1);
    }

    @Override // com.fyber.inneractive.sdk.flow.promo.a
    public final void g() {
        com.fyber.inneractive.sdk.flow.promo.controller.a aVar = this.h;
        if (aVar != null) {
            ((com.fyber.inneractive.sdk.flow.promo.ignite.controller.b) aVar).b.f();
            this.h = null;
        }
    }

    public final void h() {
        e eVar;
        com.fyber.inneractive.sdk.flow.promo.ignite.model.a aVar = this.i.a;
        if (!v.b(aVar.d) || !v.b(aVar.a) || !i0.e(aVar.b) || !i0.e(aVar.e)) {
            String strA = o.INVALID_IGNITE_PROMO_MODEL.a();
            this.i.getClass();
            a(t.IGNITE_FLOW_FAILED_TO_LOAD_WEBPAGE, strA, this.i.a.e);
            return;
        }
        this.i.c = System.currentTimeMillis();
        if (this.h != null) {
            eVar = this;
        } else {
            eVar = this;
            com.fyber.inneractive.sdk.flow.promo.ignite.controller.b bVar = new com.fyber.inneractive.sdk.flow.promo.ignite.controller.b(this.i.a, eVar, this, this.j, this.k);
            eVar.h = bVar;
            m mVar = bVar.b;
            mVar.H = eVar;
            com.fyber.inneractive.sdk.flow.promo.controller.webview.a aVar2 = mVar.b;
            if (aVar2 instanceof com.fyber.inneractive.sdk.flow.promo.ignite.controller.webview.a) {
                ((com.fyber.inneractive.sdk.flow.promo.ignite.controller.webview.a) aVar2).c = eVar;
            }
        }
        com.fyber.inneractive.sdk.flow.promo.controller.a aVar3 = eVar.h;
        if (aVar3 != null) {
            ((com.fyber.inneractive.sdk.flow.promo.ignite.controller.b) aVar3).b.i();
        }
    }

    @Override // com.fyber.inneractive.sdk.flow.promo.ignite.controller.k
    public final void a(t tVar, String str, String str2) {
        x xVar;
        a aVar = this.i;
        aVar.b = false;
        y yVar = this.j;
        if (yVar == null || (xVar = yVar.i) == null) {
            return;
        }
        xVar.a(tVar, str2, str, aVar.a.c);
    }
}
