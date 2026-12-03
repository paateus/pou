package com.fyber.inneractive.sdk.flow;

import com.fyber.inneractive.sdk.external.InneractiveAdRequest;
import com.fyber.inneractive.sdk.external.InneractiveAdSpot;
import com.fyber.inneractive.sdk.external.InneractiveInfrastructureError;
import com.fyber.inneractive.sdk.util.IAlog;
import org.json.JSONArray;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class g0 implements p {
    public final /* synthetic */ j0 a;

    public g0(j0 j0Var) {
        this.a = j0Var;
    }

    public final void a(InneractiveAdRequest inneractiveAdRequest, com.fyber.inneractive.sdk.response.e eVar, InneractiveInfrastructureError inneractiveInfrastructureError) {
        com.fyber.inneractive.sdk.config.global.r rVar;
        boolean z = this.a.n.get();
        j0 j0Var = this.a;
        if (z) {
            IAlog.a("%s : onAdRequestFailed: spot is already destroyed", j0.a(j0Var));
            j0 j0Var2 = this.a;
            r rVar2 = j0Var2.l;
            j0Var2.a(j0Var2.e);
            return;
        }
        if (j0Var.b != null) {
            if (inneractiveInfrastructureError.getErrorCode().shouldSendTimeMetric()) {
                this.a.a(inneractiveAdRequest, eVar);
            }
            j0 j0Var3 = this.a;
            if (!j0Var3.j) {
                i0 i0Var = j0Var3.i;
                if (i0Var != null) {
                    i0Var.onAdRefreshFailed(j0Var3, inneractiveInfrastructureError.getErrorCode());
                    return;
                }
                return;
            }
            o oVar = j0Var3.h;
            r rVar3 = j0Var3.l;
            JSONArray jSONArrayB = null;
            com.fyber.inneractive.sdk.config.global.r rVar4 = rVar3 != null ? rVar3.c : null;
            if (oVar != null && (rVar = oVar.c) != null) {
                jSONArrayB = rVar.b();
            } else if (rVar4 != null) {
                jSONArrayB = rVar4.b();
            }
            a.a(inneractiveAdRequest, inneractiveInfrastructureError, j0Var3.e, eVar, jSONArrayB);
            j0 j0Var4 = this.a;
            InneractiveAdSpot.RequestListener requestListener = j0Var4.b;
            if (requestListener != null) {
                requestListener.onInneractiveFailedAdRequest(j0Var4, inneractiveInfrastructureError.getErrorCode());
            }
        }
    }
}
