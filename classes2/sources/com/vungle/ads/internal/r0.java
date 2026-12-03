package com.vungle.ads.internal;

import android.content.Context;
import com.vungle.ads.APIFailedStatusCodeError;
import com.vungle.ads.NetworkUnreachable;
import com.vungle.ads.internal.protos.Sdk;
import defpackage.nm0;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes2.dex */
public final class r0 implements com.vungle.ads.internal.network.a {
    public final /* synthetic */ nm0 a;
    public final /* synthetic */ Context b;

    public r0(Context context, n2 n2Var) {
        this.a = n2Var;
        this.b = context;
    }

    @Override // com.vungle.ads.internal.network.a
    public final void a(com.vungle.ads.internal.network.o oVar) {
        if (q1.a() == null) {
            this.a.invoke(Boolean.FALSE);
            return;
        }
        if (oVar != null && oVar.c() && oVar.a() != null) {
            ConfigManager.INSTANCE.a(this.b, (com.vungle.ads.internal.model.w2) oVar.a(), p0.INIT_FRESH, new i2(Sdk.SDKMetric.SDKMetricType.CONFIG_LOADED_FROM_INIT));
            this.a.invoke(Boolean.TRUE);
        } else {
            StringBuilder sbA = com.iab.omid.library.vungle.internal.l.a("config API: ");
            sbA.append(oVar != null ? Integer.valueOf(oVar.b()) : null);
            new APIFailedStatusCodeError(sbA.toString()).logErrorNoReturnValue$vungle_ads_release();
            this.a.invoke(Boolean.FALSE);
        }
    }

    @Override // com.vungle.ads.internal.network.a
    public final void a(Throwable th) {
        if (q1.a() == null) {
            this.a.invoke(Boolean.FALSE);
            return;
        }
        StringBuilder sbA = com.iab.omid.library.vungle.internal.l.a("Error while fetching config: ");
        sbA.append(th != null ? th.getMessage() : null);
        new NetworkUnreachable(sbA.toString()).logErrorNoReturnValue$vungle_ads_release();
        this.a.invoke(Boolean.FALSE);
    }
}
