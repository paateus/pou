package com.fyber.inneractive.sdk.flow.promo.store.controller;

import com.fyber.inneractive.sdk.config.IAConfigManager;
import com.fyber.inneractive.sdk.external.InneractiveAdRequest;
import com.fyber.inneractive.sdk.flow.endcard.k;
import com.fyber.inneractive.sdk.network.u;
import com.fyber.inneractive.sdk.network.w;
import com.fyber.inneractive.sdk.response.e;
import com.fyber.inneractive.sdk.util.IAlog;
import com.fyber.inneractive.sdk.util.v;
import org.json.JSONException;
import org.json.JSONObject;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class b extends com.fyber.inneractive.sdk.flow.promo.controller.a implements com.fyber.inneractive.sdk.flow.promo.store.loader.a {
    public final InneractiveAdRequest a;
    public final e b;
    public c c;
    public com.fyber.inneractive.sdk.flow.promo.store.ui.c d;
    public com.fyber.inneractive.sdk.flow.promo.store.loader.b e;
    public com.fyber.inneractive.sdk.flow.promo.a f;
    public boolean g = false;
    public com.fyber.inneractive.sdk.flow.promo.controller.listener.a h;
    public k i;

    public b(com.fyber.inneractive.sdk.flow.promo.store.model.c cVar, com.fyber.inneractive.sdk.flow.promo.a aVar, com.fyber.inneractive.sdk.flow.promo.store.loader.b bVar, com.fyber.inneractive.sdk.flow.promo.controller.listener.a aVar2, e eVar, InneractiveAdRequest inneractiveAdRequest) {
        this.h = aVar2;
        this.c = new c(cVar, this, this);
        this.f = aVar;
        this.a = inneractiveAdRequest;
        this.b = eVar;
        this.e = bVar;
    }

    @Override // com.fyber.inneractive.sdk.flow.promo.store.loader.a
    public final void a(com.fyber.inneractive.sdk.flow.promo.c cVar, com.fyber.inneractive.sdk.flow.promo.store.model.c cVar2) throws JSONException {
        this.d = new com.fyber.inneractive.sdk.flow.promo.store.ui.c(IAConfigManager.Q.v.a(), cVar, this.f);
        u uVar = u.VAST_EVENT_SP_LOADED;
        InneractiveAdRequest inneractiveAdRequest = this.a;
        e eVar = this.b;
        String str = cVar2.h;
        w wVar = new w(uVar, inneractiveAdRequest, eVar);
        JSONObject jSONObject = new JSONObject();
        if (v.b(str)) {
            try {
                jSONObject.put("templateURL", str);
            } catch (Exception unused) {
                IAlog.f("Got exception adding param to json object: %s, %s", "templateURL", str);
            }
            wVar.f.put(jSONObject);
        }
        wVar.a((String) null);
        IAlog.a("StorePromoController: onContentLoadedSuccess", new Object[0]);
    }

    @Override // com.fyber.inneractive.sdk.flow.promo.controller.a
    public final com.fyber.inneractive.sdk.flow.promo.controller.b d() {
        return this.c;
    }

    @Override // com.fyber.inneractive.sdk.flow.promo.controller.a
    public final boolean e() {
        com.fyber.inneractive.sdk.flow.promo.store.ui.c cVar = this.d;
        return cVar != null && cVar.a();
    }

    public final void f() {
        com.fyber.inneractive.sdk.flow.promo.store.ui.c cVar = this.d;
        if (cVar == null || !cVar.a()) {
            IAlog.a("%s : promo not shown - unable to dismiss it", IAlog.a(this));
            return;
        }
        com.fyber.inneractive.sdk.flow.promo.store.ui.c cVar2 = this.d;
        if (cVar2.b != null && cVar2.a != null) {
            cVar2.d.setAnimationListener(cVar2.i);
            cVar2.a.setAnimation(cVar2.d);
            cVar2.a.setVisibility(8);
        }
        k kVar = this.i;
        if (kVar == null || kVar.b.a() == null || kVar.b.a().f().b() == null) {
            return;
        }
        IAlog.a("%s onPromoDismissed restoring endcard focus", IAlog.a(kVar));
        kVar.b.a().f().b().requestFocus();
    }

    @Override // com.fyber.inneractive.sdk.flow.promo.controller.listener.a
    public final void a(com.fyber.inneractive.sdk.network.events.b bVar, String str, String str2) {
        this.g = true;
        f();
        com.fyber.inneractive.sdk.flow.promo.controller.listener.a aVar = this.h;
        if (aVar != null) {
            aVar.a(bVar, str, str2);
        }
    }
}
