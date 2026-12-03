package com.fyber.inneractive.sdk.flow;

import com.fyber.inneractive.sdk.config.enums.UnitDisplayType;
import com.fyber.inneractive.sdk.external.InneractiveAdRequest;
import com.fyber.inneractive.sdk.external.InneractiveErrorCode;
import com.fyber.inneractive.sdk.external.InneractiveInfrastructureError;
import com.fyber.inneractive.sdk.util.IAlog;
import org.json.JSONException;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class s implements com.fyber.inneractive.sdk.web.g {
    public final /* synthetic */ u a;

    public s(u uVar) {
        this.a = uVar;
    }

    @Override // com.fyber.inneractive.sdk.web.g
    public final void a(com.fyber.inneractive.sdk.web.i iVar) {
        String str;
        u uVar = this.a;
        uVar.getClass();
        IAlog.a("%sweb view returned onReady!", IAlog.a(uVar));
        com.fyber.inneractive.sdk.response.e eVar = this.a.b;
        String str2 = null;
        UnitDisplayType unitDisplayType = eVar != null ? ((com.fyber.inneractive.sdk.response.f) eVar).n : null;
        if (unitDisplayType != null && unitDisplayType.isFullscreenUnit()) {
            u uVar2 = this.a;
            uVar2.getClass();
            try {
                com.fyber.inneractive.sdk.network.u uVar3 = com.fyber.inneractive.sdk.network.u.EVENT_READY_ON_CLIENT;
                InneractiveAdRequest inneractiveAdRequest = uVar2.a;
                z zVar = uVar2.c;
                new com.fyber.inneractive.sdk.network.w(uVar3, inneractiveAdRequest, zVar != null ? ((s0) zVar).b : null).a((String) null);
            } catch (Exception unused) {
            }
        }
        u uVar4 = this.a;
        uVar4.k.a();
        InneractiveAdRequest inneractiveAdRequest2 = uVar4.a;
        if (inneractiveAdRequest2 != null) {
            str2 = inneractiveAdRequest2.b;
        } else {
            com.fyber.inneractive.sdk.response.e eVar2 = uVar4.b;
            if (eVar2 != null && (str = eVar2.y) != null) {
                str2 = str;
            }
        }
        com.fyber.inneractive.sdk.metrics.d.d.a(str2).i();
        com.fyber.inneractive.sdk.interfaces.a aVar = uVar4.d;
        if (aVar != null) {
            aVar.a(uVar4.a);
        }
    }

    @Override // com.fyber.inneractive.sdk.web.g
    public final void a(com.fyber.inneractive.sdk.web.i iVar, InneractiveInfrastructureError inneractiveInfrastructureError) throws JSONException {
        u uVar = this.a;
        uVar.getClass();
        com.fyber.inneractive.sdk.util.r.a.execute(new g(new h(uVar.b, uVar.a, "send_failed_display_creatives", uVar.g.b()), inneractiveInfrastructureError));
        u uVar2 = this.a;
        uVar2.getClass();
        IAlog.a("%sweb view returned onFailedLoading!", IAlog.a(uVar2));
        this.a.b(inneractiveInfrastructureError);
        if (inneractiveInfrastructureError.getErrorCode() == InneractiveErrorCode.NON_SECURE_CONTENT_DETECTED) {
            com.fyber.inneractive.sdk.network.t tVar = com.fyber.inneractive.sdk.network.t.MRAID_ERROR_UNSECURE_CONTENT;
            u uVar3 = this.a;
            new com.fyber.inneractive.sdk.network.w(tVar, uVar3.a, uVar3.b).a((String) null);
        }
    }
}
