package com.fyber.inneractive.sdk.flow.promo.ignite.controller;

import com.fyber.inneractive.sdk.ignite.o;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class j implements Runnable {
    public final /* synthetic */ m a;

    public j(m mVar) {
        this.a = mVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        m mVar = this.a;
        mVar.getClass();
        mVar.f(o.LOAD_WEBPAGE_TIMEOUT.a());
    }
}
