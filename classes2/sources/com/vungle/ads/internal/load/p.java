package com.vungle.ads.internal.load;

import android.content.Context;
import com.vungle.ads.AdMarkupInvalidError;
import com.vungle.ads.InvalidBidPayloadError;
import com.vungle.ads.internal.ConfigManager;
import com.vungle.ads.internal.i2;
import com.vungle.ads.internal.model.i0;
import com.vungle.ads.internal.model.q0;
import com.vungle.ads.internal.network.VungleApiClient;
import com.vungle.ads.internal.network.r;
import com.vungle.ads.internal.protos.Sdk;
import com.vungle.ads.internal.util.PathProvider;
import com.vungle.ads.internal.util.t;
import com.vungle.ads.internal.util.u;
import defpackage.i81;
import defpackage.k81;
import java.util.Iterator;
import java.util.List;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes2.dex */
public final class p extends i {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public p(Context context, VungleApiClient vungleApiClient, com.vungle.ads.internal.executor.d dVar, com.vungle.ads.internal.omsdk.c cVar, com.vungle.ads.internal.downloader.n nVar, PathProvider pathProvider, b bVar) {
        super(context, vungleApiClient, dVar, cVar, nVar, pathProvider, bVar);
        context.getClass();
        vungleApiClient.getClass();
        dVar.getClass();
        cVar.getClass();
        nVar.getClass();
        pathProvider.getClass();
        bVar.getClass();
    }

    @Override // com.vungle.ads.internal.load.i
    public final void i() {
        com.vungle.ads.internal.model.i iVarK;
        i0 i0Var = this.p;
        List list = (i0Var == null || (iVarK = i0Var.k()) == null) ? null : iVarK.q;
        if (list == null || !list.isEmpty()) {
            g81 g81VarB = i81.b(k81.a, new o(d()));
            if (list != null) {
                Iterator it = list.iterator();
                while (it.hasNext()) {
                    ((r) g81VarB.getValue()).a(new com.vungle.ads.internal.network.p((String) it.next()).b("win-notification").a(e()).a(), false);
                }
            }
        }
    }

    @Override // com.vungle.ads.internal.load.i
    public final void k() throws Throwable {
        q0 q0VarA = b().a();
        if (q0VarA == null) {
            a(new InvalidBidPayloadError().setLogEntry$vungle_ads_release(e()).logError$vungle_ads_release());
            return;
        }
        ConfigManager.INSTANCE.getClass();
        if (ConfigManager.s()) {
            try {
                String strB = q0VarA.b();
                boolean z = u.a;
                t.a("RTA_DEBUGGER", String.valueOf(strB));
                g81 g81VarB = i81.b(k81.a, new n(d()));
                if (strB != null) {
                    new m((VungleApiClient) g81VarB.getValue()).a(strB);
                }
            } catch (Throwable unused) {
            }
        }
        i0 i0VarA = q0VarA.a();
        Integer numC = q0VarA.c();
        if (numC == null || numC.intValue() != 2 || i0VarA == null) {
            a(new AdMarkupInvalidError("The ad response did not contain valid ad markup").setLogEntry$vungle_ads_release(e()).logError$vungle_ads_release());
        } else {
            a(i0VarA, new i2(Sdk.SDKMetric.SDKMetricType.CONFIG_LOADED_FROM_ADM_LOAD));
        }
    }
}
