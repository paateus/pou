package com.fyber.inneractive.sdk.flow.promo.store.controller;

import com.fyber.inneractive.sdk.flow.promo.store.loader.g;
import com.fyber.inneractive.sdk.util.IAlog;
import com.fyber.inneractive.sdk.util.h1;
import com.fyber.inneractive.sdk.util.v;
import java.util.HashMap;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class c extends com.fyber.inneractive.sdk.flow.promo.controller.b implements com.fyber.inneractive.sdk.flow.promo.store.loader.a {
    public g e;
    public com.fyber.inneractive.sdk.flow.promo.store.loader.a f;
    public b g;

    public c(com.fyber.inneractive.sdk.flow.promo.store.model.c cVar, com.fyber.inneractive.sdk.flow.promo.store.loader.a aVar, b bVar) {
        this.f = aVar;
        this.g = bVar;
        this.b = new com.fyber.inneractive.sdk.flow.promo.store.controller.webview.a(this, this);
        this.e = new g(cVar, this);
    }

    @Override // com.fyber.inneractive.sdk.flow.promo.controller.webview.bridge.a
    public final void a(int i, h1 h1Var) {
        b bVar = this.g;
        if (i == 0) {
            if (bVar != null) {
                IAlog.a("StorePromoView: onClick: type: " + a.CLOSE, new Object[0]);
                bVar.f();
                return;
            }
            return;
        }
        if (bVar != null) {
            a aVar = a.INSTALL;
            IAlog.a("StorePromoView: onClick: type: " + aVar, new Object[0]);
            if (aVar == a.CLOSE) {
                bVar.f();
                return;
            }
            com.fyber.inneractive.sdk.flow.promo.store.loader.b bVar2 = bVar.e;
            if (bVar2 != null) {
                bVar2.a(h1Var);
            }
        }
    }

    @Override // com.fyber.inneractive.sdk.flow.promo.controller.webview.bridge.a
    public final void b() {
        com.fyber.inneractive.sdk.flow.promo.c cVar = this.a;
        if (cVar != null) {
            cVar.a("DTStorePromoBridge.nativeCallComplete()");
        }
    }

    public final void d() {
        com.fyber.inneractive.sdk.flow.promo.c cVar = this.a;
        if (cVar != null) {
            v.a(cVar);
            this.a.destroy();
            this.a = null;
        }
        this.d = null;
        g gVar = this.e;
        if (gVar != null) {
            com.fyber.inneractive.sdk.flow.promo.c cVar2 = gVar.a;
            if (cVar2 != null) {
                v.a(cVar2);
                gVar.a.destroy();
                gVar.a = null;
            }
            gVar.e = null;
            gVar.d = null;
            gVar.c = null;
            gVar.f = null;
            gVar.b = null;
        }
        this.f = null;
        this.g = null;
        this.e = null;
    }

    @Override // com.fyber.inneractive.sdk.flow.promo.controller.webview.bridge.a
    public final void a(HashMap map) {
    }

    @Override // com.fyber.inneractive.sdk.flow.promo.controller.listener.a
    public final void a(com.fyber.inneractive.sdk.network.events.b bVar, String str, String str2) {
        this.c = false;
        com.fyber.inneractive.sdk.flow.promo.store.loader.a aVar = this.f;
        if (aVar != null) {
            aVar.a(bVar, str, str2);
            this.f = null;
        }
    }

    @Override // com.fyber.inneractive.sdk.flow.promo.controller.webview.bridge.a
    public final void a() {
    }

    @Override // com.fyber.inneractive.sdk.flow.promo.store.loader.a
    public final void a(com.fyber.inneractive.sdk.flow.promo.c cVar, com.fyber.inneractive.sdk.flow.promo.store.model.c cVar2) {
        IAlog.a("StorePromoWebViewController: onContentLoadedSuccess: content is loaded successfully", new Object[0]);
        this.c = true;
        this.a = cVar;
        cVar.setWebViewClient(this.b);
        com.fyber.inneractive.sdk.flow.promo.store.loader.a aVar = this.f;
        if (aVar != null) {
            aVar.a(this.a, cVar2);
            this.f = null;
        }
    }
}
