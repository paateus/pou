package com.fyber.inneractive.sdk.flow.promo.ignite.controller;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class c implements com.fyber.inneractive.sdk.util.backpresshandler.e {
    public final /* synthetic */ m a;

    public c(m mVar) {
        this.a = mVar;
    }

    @Override // com.fyber.inneractive.sdk.util.backpresshandler.e
    public final boolean a() {
        m mVar = this.a;
        if (!mVar.z.c.get()) {
            return false;
        }
        mVar.G.a();
        a aVar = mVar.h;
        if (aVar == null) {
            return true;
        }
        aVar.a.b.z.a();
        aVar.a.b.y.set(false);
        return true;
    }
}
