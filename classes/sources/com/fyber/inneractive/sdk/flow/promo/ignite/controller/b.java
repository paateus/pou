package com.fyber.inneractive.sdk.flow.promo.ignite.controller;

import com.fyber.inneractive.sdk.flow.y;
import com.fyber.inneractive.sdk.network.t;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class b extends com.fyber.inneractive.sdk.flow.promo.controller.a implements k {
    public final k a;
    public final m b;

    public b(com.fyber.inneractive.sdk.flow.promo.ignite.model.a aVar, com.fyber.inneractive.sdk.flow.promo.ignite.e eVar, com.fyber.inneractive.sdk.flow.promo.ignite.e eVar2, y yVar, long j) {
        this.a = eVar;
        this.b = new m(aVar, eVar2, this, new a(this), yVar, j);
    }

    @Override // com.fyber.inneractive.sdk.flow.promo.ignite.controller.k
    public final void a() {
        this.a.a();
    }

    @Override // com.fyber.inneractive.sdk.flow.promo.ignite.controller.k
    public final void b() {
        this.a.b();
    }

    @Override // com.fyber.inneractive.sdk.flow.promo.ignite.controller.k
    public final void c() {
        this.a.c();
    }

    @Override // com.fyber.inneractive.sdk.flow.promo.controller.a
    public final com.fyber.inneractive.sdk.flow.promo.controller.b d() {
        return this.b;
    }

    @Override // com.fyber.inneractive.sdk.flow.promo.controller.a
    public final boolean e() {
        return this.b.z.c.get();
    }

    @Override // com.fyber.inneractive.sdk.flow.promo.ignite.controller.k
    public final void a(t tVar, String str, String str2) {
        this.a.a(tVar, str, str2);
    }
}
