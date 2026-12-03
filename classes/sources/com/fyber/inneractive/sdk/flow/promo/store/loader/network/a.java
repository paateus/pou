package com.fyber.inneractive.sdk.flow.promo.store.loader.network;

import com.fyber.inneractive.sdk.config.IAConfigManager;
import com.fyber.inneractive.sdk.network.c1;
import com.fyber.inneractive.sdk.network.l;
import com.fyber.inneractive.sdk.network.o0;
import com.fyber.inneractive.sdk.network.t0;
import java.util.Map;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class a extends c1 {
    public int r;

    public a(String str, com.fyber.inneractive.sdk.flow.promo.store.loader.network.callbacks.b bVar) {
        super(bVar, str, null);
    }

    @Override // com.fyber.inneractive.sdk.network.c1, com.fyber.inneractive.sdk.network.t0
    public final o0 a(l lVar, Map map, int i) throws com.fyber.inneractive.sdk.flow.promo.store.loader.network.exception.a {
        int iA;
        int iA2 = IAConfigManager.Q.u.b.a("sp_max_size", 307200, 0);
        this.r = iA2;
        int i2 = iA2 + 10;
        if (lVar != null && (iA = t0.a(lVar.d)) >= 0) {
            i2 = iA;
        }
        long j = i2;
        int i3 = this.r;
        if (j <= i3) {
            return super.a(lVar, map, i);
        }
        throw new com.fyber.inneractive.sdk.flow.promo.store.loader.network.exception.a("The image exceeds the maximal size: " + i3 + ", actual size: " + i2);
    }
}
