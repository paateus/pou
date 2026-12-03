package com.fyber.inneractive.sdk.bidder.adm;

import com.fyber.inneractive.sdk.config.IAConfigManager;
import com.fyber.inneractive.sdk.external.InneractiveErrorCode;
import com.fyber.inneractive.sdk.flow.e0;
import com.fyber.inneractive.sdk.flow.g0;
import com.fyber.inneractive.sdk.flow.j0;
import com.fyber.inneractive.sdk.network.f0;
import com.fyber.inneractive.sdk.network.k1;
import com.fyber.inneractive.sdk.util.IAlog;
import org.json.JSONException;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class v implements f0 {
    public final /* synthetic */ e0 a;
    public final /* synthetic */ com.fyber.inneractive.sdk.response.e b;
    public final /* synthetic */ y c;

    public v(y yVar, e0 e0Var, com.fyber.inneractive.sdk.response.e eVar) {
        this.c = yVar;
        this.a = e0Var;
        this.b = eVar;
    }

    @Override // com.fyber.inneractive.sdk.network.f0
    public final void a(Object obj, Exception exc, boolean z) throws JSONException {
        com.fyber.inneractive.sdk.response.e eVar = (com.fyber.inneractive.sdk.response.e) obj;
        if (eVar == null || exc != null) {
            String message = exc != null ? exc.getMessage() : "empty";
            com.fyber.inneractive.sdk.metrics.i iVarB = com.fyber.inneractive.sdk.metrics.d.d.b(this.c.d);
            iVarB.a.put(new com.fyber.inneractive.sdk.metrics.h(message), Long.valueOf(System.currentTimeMillis() - iVarB.c));
            if (this.a != null) {
                Exception exc2 = exc != null ? exc : new Exception("adm markup network result is empty");
                e0 e0Var = this.a;
                this.c.getClass();
                e0Var.a(exc2, (exc == null || !(exc.getCause() instanceof com.fyber.inneractive.sdk.response.nativead.a)) ? ((exc instanceof k1) && ((k1) exc).a == 404) ? InneractiveErrorCode.NO_FILL : InneractiveErrorCode.CONNECTION_ERROR : InneractiveErrorCode.NATIVE_AD_FAILED_TO_LOAD, this.b);
                return;
            }
            return;
        }
        com.fyber.inneractive.sdk.metrics.d dVar = com.fyber.inneractive.sdk.metrics.d.d;
        com.fyber.inneractive.sdk.metrics.i iVarB2 = dVar.b(this.c.d);
        iVarB2.a.put(new com.fyber.inneractive.sdk.metrics.h("success"), Long.valueOf(System.currentTimeMillis() - iVarB2.c));
        e0 e0Var2 = this.a;
        if (e0Var2 != null) {
            IAlog.a("%s : InneractiveAdSpotImpl data available", j0.a(e0Var2.d));
            j0 j0Var = e0Var2.d;
            com.fyber.inneractive.sdk.config.global.r rVar = e0Var2.b;
            g0 g0Var = j0Var.d;
            if (j0Var.n.get()) {
                IAlog.a("%s: loadAdWithRetries: spot is already destroyed won't continue", IAlog.a(j0Var));
                j0Var.a(j0Var.e);
                return;
            }
            com.fyber.inneractive.sdk.flow.r rVar2 = j0Var.l;
            if (rVar2 != null) {
                rVar2.b = g0Var;
                dVar.b(j0Var.a).d = System.currentTimeMillis();
                rVar2.g = eVar;
                if (!IAConfigManager.d()) {
                    IAConfigManager.addListener(rVar2);
                    IAConfigManager.a();
                } else {
                    rVar2.c = rVar;
                    com.fyber.inneractive.sdk.network.p pVar = new com.fyber.inneractive.sdk.network.p(rVar, eVar, j0Var.a, rVar2);
                    rVar2.d = pVar;
                    pVar.c();
                }
            }
        }
    }
}
