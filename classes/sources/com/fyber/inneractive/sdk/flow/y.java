package com.fyber.inneractive.sdk.flow;

import com.fyber.inneractive.sdk.config.IAConfigManager;
import com.fyber.inneractive.sdk.external.InneractiveAdRequest;
import com.fyber.inneractive.sdk.util.IAlog;
import com.google.android.gms.ads.RequestConfiguration;
import java.util.concurrent.TimeUnit;
import org.json.JSONArray;
import org.json.JSONException;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public abstract class y extends z {
    public com.fyber.inneractive.sdk.flow.promo.ignite.e h;
    public final x i;

    public y(com.fyber.inneractive.sdk.config.x0 x0Var, com.fyber.inneractive.sdk.config.global.r rVar) {
        super(x0Var, rVar);
        this.i = new x(this);
    }

    @Override // com.fyber.inneractive.sdk.flow.z
    public final void a(String str) throws JSONException {
        com.fyber.inneractive.sdk.response.e eVar;
        String str2;
        long j;
        y yVar;
        com.fyber.inneractive.sdk.ignite.r rVarF = f();
        com.fyber.inneractive.sdk.response.e eVar2 = this.b;
        com.fyber.inneractive.sdk.flow.promo.ignite.e eVar3 = null;
        if (eVar2 != null && eVar2.E.a() && !isVideoAd()) {
            com.fyber.inneractive.sdk.ignite.r rVar = this.b.E;
            String str3 = (!rVar.a() || isVideoAd()) ? null : b() ? "tst_not_supported_for_fullscreen_display_ads" : "tst_not_supported_for_display_ads";
            x xVar = this.i;
            com.fyber.inneractive.sdk.network.t tVar = com.fyber.inneractive.sdk.network.t.IGNITE_FLOW_MODE_NOT_COMPATIBLE;
            Object[] objArr = {"requestedMode", str3 != null ? rVar.b() : null, "downgradeReason", str3};
            xVar.getClass();
            y yVar2 = xVar.a;
            InneractiveAdRequest inneractiveAdRequest = yVar2.a;
            com.fyber.inneractive.sdk.response.e eVar4 = yVar2.b;
            com.fyber.inneractive.sdk.config.global.r rVar2 = yVar2.c;
            JSONArray jSONArrayB = rVar2 != null ? rVar2.b() : null;
            com.fyber.inneractive.sdk.network.w wVar = new com.fyber.inneractive.sdk.network.w(eVar4);
            wVar.b = tVar;
            wVar.a = inneractiveAdRequest;
            wVar.d = jSONArrayB;
            com.fyber.inneractive.sdk.network.x xVar2 = new com.fyber.inneractive.sdk.network.x();
            xVar2.a(rVarF.b(), "ignitem");
            xVar.a.a(xVar2, objArr);
            wVar.f.put(xVar2.a);
            wVar.a((String) null);
        }
        com.fyber.inneractive.sdk.network.u uVar = com.fyber.inneractive.sdk.network.u.IGNITE_FLOW_ELIGIBLE;
        if (uVar.a()) {
            com.fyber.inneractive.sdk.ignite.j jVar = IAConfigManager.Q.F;
            if (jVar.f) {
                com.fyber.inneractive.sdk.response.e eVar5 = this.b;
                if (eVar5 == null || !eVar5.a()) {
                    IAlog.a("%sIgnite no mandatory headers", IAlog.a(this));
                } else if (!jVar.o()) {
                    IAlog.a("%sIgnite adapter not enabled", IAlog.a(this));
                } else if (this.b.E == com.fyber.inneractive.sdk.ignite.r.NONE) {
                    IAlog.a("%sIgnite mode is none", IAlog.a(this));
                } else {
                    this.i.a(uVar, rVarF);
                }
            } else {
                IAlog.a("%sIgnite flow disabled", IAlog.a(this));
            }
        }
        com.fyber.inneractive.sdk.ignite.j jVar2 = IAConfigManager.Q.F;
        if (!jVar2.f || (eVar = this.b) == null || !eVar.a() || !jVar2.o()) {
            com.fyber.inneractive.sdk.response.e eVar6 = this.b;
            if (eVar6 != null) {
                eVar6.E = com.fyber.inneractive.sdk.ignite.r.NONE;
                return;
            }
            return;
        }
        InneractiveAdRequest inneractiveAdRequest2 = this.a;
        com.fyber.inneractive.sdk.response.e eVar7 = this.b;
        com.fyber.inneractive.sdk.config.global.r rVar3 = this.c;
        String str4 = RequestConfiguration.MAX_AD_CONTENT_RATING_UNSPECIFIED;
        String str5 = eVar7 != null ? eVar7.x : RequestConfiguration.MAX_AD_CONTENT_RATING_UNSPECIFIED;
        String str6 = eVar7 != null ? eVar7.D : RequestConfiguration.MAX_AD_CONTENT_RATING_UNSPECIFIED;
        String str7 = eVar7 != null ? eVar7.F : RequestConfiguration.MAX_AD_CONTENT_RATING_UNSPECIFIED;
        com.fyber.inneractive.sdk.ignite.r rVarF2 = f();
        com.fyber.inneractive.sdk.ignite.r rVar4 = com.fyber.inneractive.sdk.ignite.r.TRUE_SINGLE_TAP;
        com.fyber.inneractive.sdk.config.global.features.q qVar = rVar3 != null ? (com.fyber.inneractive.sdk.config.global.features.q) rVar3.a(com.fyber.inneractive.sdk.config.global.features.q.class) : null;
        if (qVar != null) {
            String strA = qVar.a("detail_url", "https://init-mp.digitalturbine.com/app-details?packageName=%s");
            if (strA != null) {
                try {
                    str4 = String.format(strA, str5);
                } catch (Exception unused) {
                }
            }
            str2 = str4;
        } else {
            str2 = "https://init-mp.digitalturbine.com/app-details?packageName=%s";
        }
        if (qVar != null) {
            Integer numA = qVar.a("load_timeout");
            int i = 10;
            int iIntValue = numA != null ? numA.intValue() : 10;
            if (iIntValue < 30 && iIntValue > 2) {
                i = iIntValue;
            }
            j = i;
        } else {
            j = 10;
        }
        long millis = TimeUnit.SECONDS.toMillis(j);
        com.fyber.inneractive.sdk.flow.promo.ignite.model.a aVar = new com.fyber.inneractive.sdk.flow.promo.ignite.model.a(str5, str6, rVarF2, str7, str2);
        if (com.fyber.inneractive.sdk.util.v.b(str7) && com.fyber.inneractive.sdk.util.v.b(str5) && com.fyber.inneractive.sdk.util.i0.e(str6) && com.fyber.inneractive.sdk.util.i0.e(str2)) {
            yVar = this;
            eVar3 = new com.fyber.inneractive.sdk.flow.promo.ignite.e(aVar, eVar7, inneractiveAdRequest2, yVar, millis);
        } else {
            yVar = this;
            IAlog.f("%s: Invalid IgniteStorePromo parameters", IAlog.a(com.fyber.inneractive.sdk.flow.promo.ignite.b.class));
        }
        yVar.h = eVar3;
        if (eVar3 != null) {
            eVar3.h();
        }
    }

    @Override // com.fyber.inneractive.sdk.flow.z
    public final boolean d() {
        com.fyber.inneractive.sdk.flow.promo.ignite.e eVar = this.h;
        return eVar != null && eVar.i.b;
    }

    @Override // com.fyber.inneractive.sdk.flow.z
    public final void e() {
        com.fyber.inneractive.sdk.response.e eVar;
        com.fyber.inneractive.sdk.response.e eVar2;
        com.fyber.inneractive.sdk.ignite.j jVar = IAConfigManager.Q.F;
        if (!jVar.f || (eVar = this.b) == null || !eVar.a() || !jVar.o() || d() || (eVar2 = this.b) == null) {
            return;
        }
        com.fyber.inneractive.sdk.ignite.r rVar = eVar2.E;
        com.fyber.inneractive.sdk.ignite.r rVar2 = com.fyber.inneractive.sdk.ignite.r.NONE;
        if (rVar != rVar2) {
            IAlog.a("ignite webpage was not loaded yet, stopping the loading process", new Object[0]);
            com.fyber.inneractive.sdk.response.e eVar3 = this.b;
            com.fyber.inneractive.sdk.ignite.r rVar3 = eVar3.E;
            eVar3.E = rVar2;
            com.fyber.inneractive.sdk.flow.promo.ignite.e eVar4 = this.h;
            if (eVar4 != null) {
                com.fyber.inneractive.sdk.flow.promo.controller.a aVar = eVar4.h;
                if (aVar != null && aVar.d() != null) {
                    aVar.d().c();
                }
                this.i.a(com.fyber.inneractive.sdk.network.t.IGNITE_FLOW_FAILED_TO_LOAD_WEBPAGE, this.h.c, com.fyber.inneractive.sdk.ignite.o.WEBPAGE_NOT_LOADED_BEFORE_SHOW.a(), rVar3);
            }
        }
    }

    public final com.fyber.inneractive.sdk.ignite.r f() {
        com.fyber.inneractive.sdk.ignite.r rVar = com.fyber.inneractive.sdk.ignite.r.NONE;
        com.fyber.inneractive.sdk.response.e eVar = this.b;
        if (eVar == null) {
            return rVar;
        }
        com.fyber.inneractive.sdk.ignite.r rVar2 = eVar.E;
        rVar2.getClass();
        com.fyber.inneractive.sdk.ignite.r rVar3 = com.fyber.inneractive.sdk.ignite.r.SINGLE_TAP;
        return (rVar2 != rVar3 && (!this.b.E.a() || isVideoAd())) ? this.b.E : rVar3;
    }

    @Override // com.fyber.inneractive.sdk.flow.z
    public final com.fyber.inneractive.sdk.flow.promo.ignite.e a() {
        return this.h;
    }

    public final void a(com.fyber.inneractive.sdk.network.x xVar, Object... objArr) throws JSONException {
        if (objArr == null || objArr.length == 0) {
            return;
        }
        for (int i = 0; i < objArr.length - 1; i += 2) {
            try {
                xVar.a(objArr[i + 1], (String) objArr[i]);
            } catch (ClassCastException unused) {
                IAlog.b("%saddExtraDimensions: skipping non-String key at index %d: %s", IAlog.a(this), Integer.valueOf(i), objArr[i]);
            }
        }
    }

    @Override // com.fyber.inneractive.sdk.flow.z
    public final boolean a(boolean z, com.fyber.inneractive.sdk.util.g gVar) {
        com.fyber.inneractive.sdk.ignite.r rVar;
        com.fyber.inneractive.sdk.response.e eVar = this.b;
        if (eVar != null) {
            rVar = eVar.E;
        } else {
            rVar = com.fyber.inneractive.sdk.ignite.r.NONE;
        }
        if (z || rVar == null || !rVar.a()) {
            return false;
        }
        return gVar == com.fyber.inneractive.sdk.util.g.VIDEO_CTA || gVar == com.fyber.inneractive.sdk.util.g.DEFAULT_ENDCARD;
    }
}
