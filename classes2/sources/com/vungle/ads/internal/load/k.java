package com.vungle.ads.internal.load;

import com.vungle.ads.APIFailedStatusCodeError;
import com.vungle.ads.AdResponseEmptyError;
import com.vungle.ads.AdRetryError;
import com.vungle.ads.internal.i2;
import com.vungle.ads.internal.load.k;
import com.vungle.ads.internal.model.i0;
import com.vungle.ads.internal.model.j3;
import com.vungle.ads.internal.protos.Sdk;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes2.dex */
public final class k implements com.vungle.ads.internal.network.a {
    public final /* synthetic */ l a;
    public final /* synthetic */ j3 b;

    public k(l lVar, j3 j3Var) {
        this.a = lVar;
        this.b = j3Var;
    }

    public static final void a(l lVar, j3 j3Var, com.vungle.ads.internal.network.o oVar) throws Throwable {
        lVar.getClass();
        j3Var.getClass();
        if (lVar.h().b(j3Var.b()) > 0) {
            lVar.a(new AdRetryError().setLogEntry$vungle_ads_release(lVar.e()).logError$vungle_ads_release());
            return;
        }
        if (oVar != null && !oVar.c()) {
            lVar.a(new APIFailedStatusCodeError(lVar.l() + " API: " + oVar.b()).setLogEntry$vungle_ads_release(lVar.e()).logError$vungle_ads_release());
            return;
        }
        i0 i0Var = oVar != null ? (i0) oVar.a() : null;
        if ((i0Var != null ? i0Var.c() : null) != null) {
            lVar.a(i0Var, new i2(Sdk.SDKMetric.SDKMetricType.CONFIG_LOADED_FROM_AD_LOAD));
            return;
        }
        lVar.a(new AdResponseEmptyError(lVar.l() + " ad response is empty").setLogEntry$vungle_ads_release(lVar.e()).logError$vungle_ads_release());
    }

    @Override // com.vungle.ads.internal.network.a
    public final void a(final com.vungle.ads.internal.network.o oVar) {
        final l lVar = this.a;
        com.vungle.ads.internal.executor.j jVar = ((com.vungle.ads.internal.executor.d) lVar.c).b;
        final j3 j3Var = this.b;
        jVar.execute(new Runnable() { // from class: hv3
            @Override // java.lang.Runnable
            public final void run() throws Throwable {
                k.a(lVar, j3Var, oVar);
            }
        });
    }

    @Override // com.vungle.ads.internal.network.a
    public final void a(final Throwable th) {
        final l lVar = this.a;
        ((com.vungle.ads.internal.executor.d) lVar.c).b.execute(new Runnable() { // from class: gv3
            @Override // java.lang.Runnable
            public final void run() {
                k.a(lVar, th);
            }
        });
    }

    public static final void a(l lVar, Throwable th) {
        lVar.getClass();
        lVar.a(l.a(lVar, th).setLogEntry$vungle_ads_release(lVar.e()).logError$vungle_ads_release());
    }
}
