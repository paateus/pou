package com.fyber.inneractive.sdk.flow;

import android.text.TextUtils;
import com.fyber.inneractive.sdk.config.IAConfigManager;
import com.fyber.inneractive.sdk.external.InneractiveAdRequest;
import com.fyber.inneractive.sdk.external.InneractiveErrorCode;
import com.fyber.inneractive.sdk.external.InneractiveInfrastructureError;
import com.fyber.inneractive.sdk.external.InneractiveVideoError;
import com.fyber.inneractive.sdk.util.IAlog;
import com.google.android.gms.ads.RequestConfiguration;
import defpackage.bo1;
import defpackage.d30;
import java.util.ArrayList;
import java.util.HashMap;
import org.json.JSONArray;
import org.json.JSONException;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class w extends m implements com.fyber.inneractive.sdk.player.s {
    public com.fyber.inneractive.sdk.player.t m;
    public String n;
    public final v o = new v(this);

    public final void a(com.fyber.inneractive.sdk.config.global.r rVar, com.fyber.inneractive.sdk.response.g gVar, InneractiveAdRequest inneractiveAdRequest, com.fyber.inneractive.sdk.player.s sVar) {
        String str;
        com.fyber.inneractive.sdk.model.vast.b bVar;
        m3 m3VarA;
        String str2;
        com.fyber.inneractive.sdk.network.t tVar;
        com.fyber.inneractive.sdk.model.vast.b bVar2;
        InneractiveAdRequest inneractiveAdRequest2 = this.a;
        com.fyber.inneractive.sdk.config.x0 selectedUnitConfig = inneractiveAdRequest2 == null ? this.f : inneractiveAdRequest2.getSelectedUnitConfig();
        if (selectedUnitConfig == null && gVar != null) {
            selectedUnitConfig = com.fyber.inneractive.sdk.config.a.a(gVar.m);
        }
        o3 o3VarB = null;
        com.fyber.inneractive.sdk.model.vast.b bVar3 = gVar == null ? null : gVar.N;
        if (bVar3 != null && bVar3.d.size() < bVar3.i) {
            bVar3.d.clear();
            bVar3.g.clear();
            bVar3.d.addAll(bVar3.k);
            bVar3.g.addAll(bVar3.l);
        }
        v0 v0Var = new v0(selectedUnitConfig, rVar, gVar, inneractiveAdRequest);
        this.c = v0Var;
        InneractiveAdRequest inneractiveAdRequest3 = this.a;
        if (inneractiveAdRequest3 != null) {
            str = inneractiveAdRequest3.b;
        } else {
            com.fyber.inneractive.sdk.response.e eVar = this.b;
            if (eVar == null || (str = eVar.y) == null) {
                str = null;
            }
        }
        v0Var.a(str);
        com.fyber.inneractive.sdk.player.t tVar2 = new com.fyber.inneractive.sdk.player.t(gVar, inneractiveAdRequest, (v0) this.c, sVar);
        this.m = tVar2;
        v0 v0Var2 = (v0) this.c;
        v0Var2.j = tVar2;
        v0Var2.f = this.h;
        this.n = bVar3 != null ? bVar3.n : null;
        tVar2.e = null;
        if (gVar != null && (bVar2 = gVar.N) != null) {
            tVar2.e = (com.fyber.inneractive.sdk.model.vast.r) bVar2.d.poll();
        }
        int i = 0;
        if (tVar2.e == null) {
            InneractiveVideoError.Error playerError = new InneractiveVideoError(InneractiveVideoError.Error.ERROR_FAILED_PLAYING_ALL_MEDIA_FILES).getPlayerError();
            int i2 = com.fyber.inneractive.sdk.player.r.a[playerError.ordinal()];
            if (i2 == 1) {
                tVar = com.fyber.inneractive.sdk.network.t.VAST_ERROR_NO_MEDIA_FILES;
            } else if (i2 == 2) {
                tVar = com.fyber.inneractive.sdk.network.t.VAST_ERROR_FAILED_PLAYING_MEDIA_FILE;
            } else if (i2 == 3) {
                tVar = com.fyber.inneractive.sdk.network.t.VAST_ERROR_FAILED_PLAYING_ALL_MEDIA_FILES;
            } else if (i2 == 4) {
                tVar = com.fyber.inneractive.sdk.network.t.VAST_ERROR_PRE_BUFFER_TIMEOUT;
            } else if (i2 != 5) {
                IAlog.a("IAReportError, Does not know player error " + playerError.getErrorString(), new Object[0]);
                tVar = com.fyber.inneractive.sdk.network.t.VAST_UNKNOWN_PLAYER_ERROR;
            } else {
                tVar = com.fyber.inneractive.sdk.network.t.VAST_ERROR_BUFFER_TIMEOUT;
            }
            InneractiveAdRequest inneractiveAdRequest4 = tVar2.b;
            com.fyber.inneractive.sdk.response.g gVar2 = tVar2.c;
            JSONArray jSONArrayB = tVar2.h.b();
            com.fyber.inneractive.sdk.network.w wVar = new com.fyber.inneractive.sdk.network.w(gVar2);
            wVar.b = tVar;
            wVar.a = inneractiveAdRequest4;
            wVar.d = jSONArrayB;
            wVar.a((String) null);
            sVar.a(new InneractiveInfrastructureError(InneractiveErrorCode.SDK_INTERNAL_ERROR, k.VAST_NO_MEDIA_FILES));
        } else {
            try {
                tVar2.f = tVar2.a.a();
            } catch (Throwable th) {
                tVar2.d.a(new InneractiveInfrastructureError(InneractiveErrorCode.SDK_INTERNAL_ERROR, k.COULD_NOT_CREATE_FLOW_MANAGER, th));
            }
            com.fyber.inneractive.sdk.player.a aVar = tVar2.f;
            if (aVar != null) {
                com.fyber.inneractive.sdk.player.n nVar = (com.fyber.inneractive.sdk.player.n) aVar;
                com.fyber.inneractive.sdk.measurement.e eVar2 = nVar.d;
                if (eVar2 != null) {
                    com.fyber.inneractive.sdk.measurement.f fVar = new com.fyber.inneractive.sdk.measurement.f();
                    ArrayList arrayList = nVar.q.e;
                    v0 v0Var3 = nVar.b;
                    try {
                        try {
                            d30 d30Var = d30.VIDEO;
                            cy0 cy0Var = cy0.c;
                            bo1 bo1Var = bo1.NATIVE;
                            m3VarA = m3.a(d30Var, cy0Var, bo1Var, bo1Var, false);
                        } catch (Throwable th2) {
                            fVar.a(th2);
                            m3VarA = null;
                        }
                        ArrayList arrayListA = fVar.a(arrayList);
                        to1 to1Var = eVar2.e;
                        if (to1Var != null && (str2 = eVar2.b) != null) {
                            try {
                                o3VarB = o3.b(to1Var, str2, arrayListA, RequestConfiguration.MAX_AD_CONTENT_RATING_UNSPECIFIED, RequestConfiguration.MAX_AD_CONTENT_RATING_UNSPECIFIED);
                            } catch (Throwable th3) {
                                fVar.a(th3);
                            }
                        }
                        k3 k3VarB = k3.b(m3VarA, o3VarB);
                        fVar.a = k3VarB;
                        fVar.b = g3.a(k3VarB);
                        fVar.c = kd1.g(fVar.a);
                        fVar.a.f();
                        fVar.f = v0Var3;
                    } catch (Throwable th4) {
                        fVar.a(th4);
                    }
                    nVar.e = fVar;
                    nVar.f = new com.fyber.inneractive.sdk.player.p(fVar);
                }
                if (nVar.e == null && (bVar = nVar.q) != null) {
                    ArrayList arrayList2 = bVar.e;
                    int size = arrayList2.size();
                    while (i < size) {
                        Object obj = arrayList2.get(i);
                        i++;
                        com.fyber.inneractive.sdk.measurement.i iVar = com.fyber.inneractive.sdk.measurement.i.ERROR_DURING_RESOURCE_LOAD;
                        com.fyber.inneractive.sdk.model.vast.x xVar = com.fyber.inneractive.sdk.model.vast.x.EVENT_VERIFICATION_NOT_EXECUTED;
                        com.fyber.inneractive.sdk.player.n.a(new com.fyber.inneractive.sdk.measurement.g(((com.fyber.inneractive.sdk.measurement.h) obj).a(xVar), iVar), xVar);
                    }
                }
            }
            tVar2.a();
        }
        if (TextUtils.isEmpty(this.n)) {
            return;
        }
        IAConfigManager.Q.s.a(new com.fyber.inneractive.sdk.network.v0(this.o, com.fyber.inneractive.sdk.util.o.a, new com.fyber.inneractive.sdk.cache.m(this.n)));
    }

    @Override // com.fyber.inneractive.sdk.player.s
    public final void c() {
        String str;
        this.k.a();
        InneractiveAdRequest inneractiveAdRequest = this.a;
        if (inneractiveAdRequest != null) {
            str = inneractiveAdRequest.b;
        } else {
            com.fyber.inneractive.sdk.response.e eVar = this.b;
            if (eVar == null || (str = eVar.y) == null) {
                str = null;
            }
        }
        com.fyber.inneractive.sdk.metrics.d.d.a(str).i();
        com.fyber.inneractive.sdk.interfaces.a aVar = this.d;
        if (aVar != null) {
            aVar.a(this.a);
        }
    }

    @Override // com.fyber.inneractive.sdk.flow.m, com.fyber.inneractive.sdk.interfaces.c
    public final void cancel() {
        IAlog.a("%s: IAAdContentLoaderImpl : cancel load ad content retry task", IAlog.a(this));
        com.fyber.inneractive.sdk.util.r.b.removeCallbacks(this.l);
        this.k.a();
    }

    @Override // com.fyber.inneractive.sdk.flow.m
    public final String e() {
        return "send_failed_vast_creatives";
    }

    @Override // com.fyber.inneractive.sdk.flow.m
    public final void f() {
        IAlog.a(IAlog.a(this) + "start called", new Object[0]);
        a(this.g, (com.fyber.inneractive.sdk.response.g) this.b, this.a, this);
    }

    public final com.fyber.inneractive.sdk.player.ui.remote.g h() {
        com.fyber.inneractive.sdk.player.a aVar;
        com.fyber.inneractive.sdk.player.ui.remote.g gVar;
        com.fyber.inneractive.sdk.player.t tVar = this.m;
        if (tVar == null || (aVar = tVar.f) == null || (gVar = ((com.fyber.inneractive.sdk.player.n) aVar).v) == null) {
            return null;
        }
        return gVar;
    }

    public final void a(Exception exc, String str, boolean z) {
        HashMap map = new HashMap();
        map.put("description", str);
        if (exc != null) {
            map.put("exception", exc.getMessage());
        }
        if (h() != null) {
            h().a.a();
        }
        com.fyber.inneractive.sdk.network.events.a.a(com.fyber.inneractive.sdk.network.t.VAST_ERROR_DVC_FAILURE, com.fyber.inneractive.sdk.network.events.b.TEMPLATE_ERROR.name(), this.n, this.a, this.b, map, Boolean.valueOf(z));
    }

    @Override // com.fyber.inneractive.sdk.flow.m, com.fyber.inneractive.sdk.interfaces.b
    public final void a() throws JSONException {
        InneractiveVideoError inneractiveVideoError;
        com.fyber.inneractive.sdk.model.vast.b bVar;
        if (this.m != null) {
            com.fyber.inneractive.sdk.response.e eVar = this.b;
            if (eVar == null || (bVar = ((com.fyber.inneractive.sdk.response.g) eVar).N) == null) {
                inneractiveVideoError = null;
            } else if (bVar.d.size() == 0) {
                inneractiveVideoError = new InneractiveVideoError(InneractiveVideoError.Error.ERROR_FAILED_PLAYING_ALL_MEDIA_FILES, null);
            } else {
                inneractiveVideoError = new InneractiveVideoError(InneractiveVideoError.Error.ERROR_FAILED_PLAYING_MEDIA_FILE, null);
            }
            this.m.a(inneractiveVideoError, null, true);
        }
        IAlog.a("%s: IAAdContentLoaderImpl : cancel load ad content retry task", IAlog.a(this));
        com.fyber.inneractive.sdk.util.r.b.removeCallbacks(this.l);
        this.k.a();
        super.a();
    }

    @Override // com.fyber.inneractive.sdk.player.s
    public final void a(InneractiveInfrastructureError inneractiveInfrastructureError) throws JSONException {
        com.fyber.inneractive.sdk.util.r.a.execute(new g(new h(this.b, this.a, "send_failed_vast_creatives", this.g.b()), inneractiveInfrastructureError));
        b(inneractiveInfrastructureError);
    }
}
