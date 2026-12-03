package com.fyber.inneractive.sdk.bidder.adm;

import com.fyber.inneractive.sdk.flow.e0;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class t implements Runnable {
    public final /* synthetic */ e0 a;
    public final /* synthetic */ com.fyber.inneractive.sdk.config.global.r b;
    public final /* synthetic */ y c;

    public t(y yVar, e0 e0Var, com.fyber.inneractive.sdk.config.global.r rVar) {
        this.c = yVar;
        this.a = e0Var;
        this.b = rVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.c.a(this.a, this.b);
    }
}
