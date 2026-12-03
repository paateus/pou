package com.vungle.ads.internal.bidding;

import com.vungle.ads.internal.ConfigManager;
import com.vungle.ads.internal.model.w2;
import com.vungle.ads.internal.util.t;
import com.vungle.ads.internal.util.u;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes2.dex */
public final class a extends com.vungle.ads.internal.util.b {
    public final /* synthetic */ e a;

    public a(e eVar) {
        this.a = eVar;
    }

    @Override // com.vungle.ads.internal.util.b
    public final void a() {
        e eVar = this.a;
        eVar.getClass();
        boolean z = u.a;
        t.a("BidTokenEncoder", "BidTokenEncoder#onBackground()");
        eVar.e = System.currentTimeMillis();
    }

    @Override // com.vungle.ads.internal.util.b
    public final void b() {
        Integer num;
        e eVar = this.a;
        eVar.getClass();
        boolean z = u.a;
        t.a("BidTokenEncoder", "BidTokenEncoder#onForeground()");
        long jCurrentTimeMillis = System.currentTimeMillis();
        ConfigManager.INSTANCE.getClass();
        w2 w2Var = ConfigManager.a;
        if (jCurrentTimeMillis > eVar.e + (((w2Var == null || (num = w2Var.j) == null) ? 900 : num.intValue()) * 1000)) {
            eVar.c = 0;
            eVar.e = 0L;
        }
    }
}
