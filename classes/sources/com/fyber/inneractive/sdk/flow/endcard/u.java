package com.fyber.inneractive.sdk.flow.endcard;

import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.webkit.ValueCallback;
import com.fyber.inneractive.sdk.config.IAConfigManager;
import com.fyber.inneractive.sdk.config.enums.UnitDisplayType;
import com.fyber.inneractive.sdk.external.InneractiveAdRequest;
import com.fyber.inneractive.sdk.flow.a1;
import com.fyber.inneractive.sdk.flow.v0;
import com.fyber.inneractive.sdk.util.IAlog;
import java.util.concurrent.atomic.AtomicBoolean;
import org.json.JSONArray;
import org.json.JSONException;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public class u extends a implements ValueCallback {
    public final com.fyber.inneractive.sdk.flow.vast.a c;
    public com.fyber.inneractive.sdk.player.controller.d d;
    public String e;
    public boolean f;
    public ViewGroup g;
    public final AtomicBoolean h;
    public final s i;

    public u(b bVar) {
        super(bVar);
        this.f = false;
        this.h = new AtomicBoolean(false);
        this.i = new s(this);
        a1 a1Var = bVar.c;
        v0 v0Var = a1Var.b;
        InneractiveAdRequest inneractiveAdRequest = a1Var.c;
        com.fyber.inneractive.sdk.response.g gVar = a1Var.d;
        this.c = new com.fyber.inneractive.sdk.flow.vast.a(gVar.n, inneractiveAdRequest == null || inneractiveAdRequest.getAllowFullscreen(), gVar.e, gVar.f, v0Var.d);
    }

    public final void a(com.fyber.inneractive.sdk.flow.endcard.loaders.listeners.a aVar) {
        String str = this.e;
        if (TextUtils.isEmpty(str)) {
            throw new com.fyber.inneractive.sdk.flow.vast.h("End-Card HTML not loaded", "No template");
        }
        e().a(str, aVar == null ? this.i : new t(this, aVar), !(this instanceof p));
    }

    @Override // com.fyber.inneractive.sdk.flow.endcard.n
    public final View b() {
        ViewGroup viewGroup = this.g;
        if (viewGroup != null) {
            return viewGroup;
        }
        if (!this.f) {
            return null;
        }
        com.fyber.inneractive.sdk.web.v0 v0Var = e().a;
        com.fyber.inneractive.sdk.web.m mVar = v0Var == null ? null : v0Var.b;
        if (mVar == null) {
            return null;
        }
        ViewGroup viewGroupA = a.a(mVar);
        this.g = viewGroupA;
        return viewGroupA;
    }

    @Override // com.fyber.inneractive.sdk.flow.endcard.a
    public final void c() {
        com.fyber.inneractive.sdk.player.controller.d dVarE = e();
        com.fyber.inneractive.sdk.web.v0 v0Var = dVarE.a;
        if (v0Var != null) {
            UnitDisplayType unitDisplayType = dVarE.c;
            if (!UnitDisplayType.INTERSTITIAL.equals(unitDisplayType) && !UnitDisplayType.REWARDED.equals(unitDisplayType)) {
                UnitDisplayType.VERTICAL.equals(unitDisplayType);
            }
            v0Var.l();
        }
    }

    public q d() {
        return null;
    }

    @Override // com.fyber.inneractive.sdk.flow.endcard.a, com.fyber.inneractive.sdk.flow.endcard.n
    public final void destroy() {
        a();
        com.fyber.inneractive.sdk.player.controller.d dVarE = e();
        com.fyber.inneractive.sdk.web.v0 v0Var = dVarE.a;
        if (v0Var != null) {
            v0Var.e();
            dVarE.a = null;
        }
    }

    public final com.fyber.inneractive.sdk.player.controller.d e() {
        com.fyber.inneractive.sdk.player.controller.d dVar = this.d;
        if (dVar == null) {
            b bVar = this.b;
            dVar = new com.fyber.inneractive.sdk.player.controller.d(bVar.c.a, this.c, bVar.i(), d());
            a1 a1Var = this.b.c;
            com.fyber.inneractive.sdk.web.v0 v0Var = dVar.a;
            if (v0Var != null) {
                if (v0Var.s == null) {
                    v0Var.setAdContent(a1Var.b);
                }
                if (v0Var.r == null) {
                    v0Var.setAdRequest(a1Var.c);
                }
                if (v0Var.t == null) {
                    v0Var.setAdResponse(a1Var.d);
                }
            }
            this.d = dVar;
        }
        return dVar;
    }

    public boolean f() {
        com.fyber.inneractive.sdk.config.v vVar = IAConfigManager.Q.u;
        return vVar != null && vVar.b.a(false, "dt_plbl");
    }

    @Override // android.webkit.ValueCallback
    public final void onReceiveValue(Object obj) {
        String str = (String) obj;
        if (!TextUtils.isEmpty(str)) {
            IAlog.a("%s Playable detected: %s", this.a, str);
            try {
                this.b.a(new JSONArray(str));
            } catch (JSONException e) {
                IAlog.f("%s invalid playable detection method: %s", this.a, e.getMessage());
            }
        }
        this.b.m();
    }

    @Override // com.fyber.inneractive.sdk.flow.endcard.a, com.fyber.inneractive.sdk.flow.endcard.n
    public final void a() {
        com.fyber.inneractive.sdk.util.v.a(b());
        com.fyber.inneractive.sdk.web.v0 v0Var = e().a;
        if (v0Var != null) {
            v0Var.a(false);
        }
    }
}
