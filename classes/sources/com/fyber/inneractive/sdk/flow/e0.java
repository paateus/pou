package com.fyber.inneractive.sdk.flow;

import com.fyber.inneractive.sdk.bidder.adm.AdmParametersOuterClass$AdmParameters;
import com.fyber.inneractive.sdk.config.IAConfigManager;
import com.fyber.inneractive.sdk.external.InneractiveErrorCode;
import com.fyber.inneractive.sdk.external.InneractiveInfrastructureError;
import com.fyber.inneractive.sdk.network.k1;
import com.fyber.inneractive.sdk.util.IAlog;
import java.util.ArrayList;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONException;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class e0 {
    public final /* synthetic */ com.fyber.inneractive.sdk.bidder.adm.y a;
    public final /* synthetic */ com.fyber.inneractive.sdk.config.global.r b;
    public final /* synthetic */ String c;
    public final /* synthetic */ j0 d;

    public e0(j0 j0Var, com.fyber.inneractive.sdk.bidder.adm.y yVar, com.fyber.inneractive.sdk.config.global.r rVar, String str) {
        this.d = j0Var;
        this.a = yVar;
        this.b = rVar;
        this.c = str;
    }

    public final void a(Exception exc, InneractiveErrorCode inneractiveErrorCode, com.fyber.inneractive.sdk.response.e... eVarArr) throws JSONException {
        boolean z = this.d.n.get();
        j0 j0Var = this.d;
        if (z) {
            IAlog.a("%s : onResponseDataError: spot is already destroyed won't continue", j0.a(j0Var));
            j0 j0Var2 = this.d;
            r rVar = j0Var2.l;
            j0Var2.a(j0Var2.e);
            return;
        }
        IAlog.a("%s : InneractiveAdSpotImpl data error", j0.a(j0Var));
        com.fyber.inneractive.sdk.response.e eVar = eVarArr.length > 0 ? eVarArr[0] : null;
        this.d.getClass();
        InneractiveInfrastructureError inneractiveInfrastructureError = new InneractiveInfrastructureError(inneractiveErrorCode, exc.getCause() instanceof com.fyber.inneractive.sdk.response.nativead.a ? k.NATIVE_AD_PARSING_ERROR : k.ADM_FETCH_FAILED);
        g0 g0Var = this.d.d;
        if (g0Var != null) {
            g0Var.a(null, eVar, inneractiveInfrastructureError);
        }
        r rVar2 = this.d.l;
        if (rVar2 != null) {
            IAlog.e("%sgot handleFailedLoading! with: %s", rVar2.d(), inneractiveInfrastructureError);
            p pVar = rVar2.b;
            if (pVar != null) {
                ((g0) pVar).a(null, eVar, inneractiveInfrastructureError);
            }
            if (inneractiveInfrastructureError.getFyberMarketplaceAdLoadFailureReason() != k.NATIVE_AD_PARSING_ERROR) {
                rVar2.a(null, eVar);
            }
        }
        j0 j0Var3 = this.d;
        String str = this.c;
        com.fyber.inneractive.sdk.config.global.r rVar3 = this.b;
        j0Var3.getClass();
        int i = h0.a[inneractiveErrorCode.ordinal()];
        com.fyber.inneractive.sdk.network.t tVar = (i == 1 || i == 2) ? com.fyber.inneractive.sdk.network.t.FATAL_ADM_MARKUP_FETCHING_ERROR : i != 3 ? com.fyber.inneractive.sdk.network.t.FATAL_ADM_PARSING_ERROR : com.fyber.inneractive.sdk.network.t.NATIVE_ERROR_INVALID_NATIVE_RESPONSE;
        if (eVar != null) {
            eVar.A = false;
        }
        String name = exc.getClass().getName();
        if (exc instanceof k1) {
            name = "NetworkStackException";
        }
        JSONArray jSONArrayB = rVar3.b();
        com.fyber.inneractive.sdk.network.w wVar = new com.fyber.inneractive.sdk.network.w(eVar);
        wVar.b = tVar;
        wVar.a = null;
        wVar.d = jSONArrayB;
        com.fyber.inneractive.sdk.network.x xVar = new com.fyber.inneractive.sdk.network.x();
        xVar.a(name, "exception").a(exc.getLocalizedMessage() != null ? exc.getLocalizedMessage() : exc, "message");
        InneractiveErrorCode inneractiveErrorCode2 = InneractiveErrorCode.NATIVE_AD_FAILED_TO_LOAD;
        if (inneractiveErrorCode == inneractiveErrorCode2 && exc.getCause() != null && exc.getCause().getCause() != null) {
            xVar.a(exc.getCause().getCause().getMessage(), "reason");
        } else if (inneractiveErrorCode != inneractiveErrorCode2) {
            xVar.a(str, "admPayload");
        }
        wVar.f.put(xVar.a);
        wVar.a((String) null);
    }

    public final void a() {
        com.fyber.inneractive.sdk.config.global.b bVar;
        com.fyber.inneractive.sdk.config.global.k kVar;
        com.fyber.inneractive.sdk.config.global.l lVar;
        IAlog.a("%s : InneractiveAdSpotImpl markup data available", j0.a(this.d));
        if (this.d.n.get()) {
            j0 j0Var = this.d;
            r rVar = j0Var.l;
            j0Var.a(j0Var.e);
            return;
        }
        AdmParametersOuterClass$AdmParameters admParametersOuterClass$AdmParameters = this.a.a;
        if (admParametersOuterClass$AdmParameters != null) {
            com.fyber.inneractive.sdk.config.global.r rVar2 = this.b;
            List<AdmParametersOuterClass$AdmParameters.Experiment> abExperimentsList = admParametersOuterClass$AdmParameters.getAbExperimentsList();
            rVar2.getClass();
            com.fyber.inneractive.sdk.config.global.a aVar = IAConfigManager.Q.z;
            aVar.getClass();
            for (com.fyber.inneractive.sdk.config.global.features.i iVar : rVar2.b.values()) {
                if (iVar != null && (lVar = aVar.a) != null) {
                    com.fyber.inneractive.sdk.config.global.q qVar = (com.fyber.inneractive.sdk.config.global.q) lVar.a.get(iVar.b);
                    if (qVar != null) {
                        iVar.a = qVar.a;
                    }
                }
            }
            if (abExperimentsList == null || abExperimentsList.size() <= 0) {
                return;
            }
            com.fyber.inneractive.sdk.config.global.a aVar2 = IAConfigManager.Q.z;
            aVar2.b = rVar2;
            for (com.fyber.inneractive.sdk.config.global.features.i iVar2 : rVar2.b.values()) {
                for (AdmParametersOuterClass$AdmParameters.Experiment experiment : abExperimentsList) {
                    String identifier = experiment.getIdentifier();
                    String variant = experiment.getVariant();
                    com.fyber.inneractive.sdk.config.global.l lVar2 = aVar2.a;
                    if (lVar2 != null) {
                        com.fyber.inneractive.sdk.config.global.q qVar2 = (com.fyber.inneractive.sdk.config.global.q) lVar2.a.get(iVar2.b);
                        if (qVar2 != null && (bVar = (com.fyber.inneractive.sdk.config.global.b) qVar2.c.get(identifier)) != null) {
                            ArrayList arrayList = bVar.c;
                            int size = arrayList.size();
                            int i = 0;
                            while (true) {
                                if (i >= size) {
                                    kVar = null;
                                    break;
                                }
                                Object obj = arrayList.get(i);
                                i++;
                                kVar = (com.fyber.inneractive.sdk.config.global.k) obj;
                                if (kVar.b.equals(variant)) {
                                    break;
                                }
                            }
                            iVar2.c.put(bVar.a, bVar);
                            if (kVar != null) {
                                iVar2.d.put(bVar.a, kVar);
                            }
                        }
                    }
                }
            }
        }
    }
}
