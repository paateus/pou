package com.fyber.inneractive.sdk.flow.promo.ignite.controller;

import defpackage.rd3;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class g implements Runnable {
    public final /* synthetic */ rd3 a;
    public final /* synthetic */ m b;

    public g(m mVar, rd3 rd3Var) {
        this.b = mVar;
        this.a = rd3Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.b.f.a(this.a);
    }
}
