package com.fyber.inneractive.sdk.flow.promo.ignite.ui;

import com.fyber.inneractive.sdk.util.v;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class a implements Runnable {
    public final /* synthetic */ b a;

    public a(b bVar) {
        this.a = bVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        b bVar = this.a;
        v.a(bVar.a);
        com.fyber.inneractive.sdk.flow.promo.a aVar = bVar.b;
        if (aVar != null) {
            aVar.a(false);
        }
        this.a.d = null;
    }
}
