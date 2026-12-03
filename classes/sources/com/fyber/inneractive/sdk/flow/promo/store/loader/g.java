package com.fyber.inneractive.sdk.flow.promo.store.loader;

import android.text.TextUtils;
import com.fyber.inneractive.sdk.util.IAlog;
import com.fyber.inneractive.sdk.util.h1;
import java.util.HashMap;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class g implements com.fyber.inneractive.sdk.flow.promo.controller.webview.handler.a, com.fyber.inneractive.sdk.flow.promo.controller.webview.bridge.a {
    public com.fyber.inneractive.sdk.flow.promo.c a;
    public com.fyber.inneractive.sdk.flow.promo.store.model.c b;
    public com.fyber.inneractive.sdk.flow.promo.store.controller.webview.a c;
    public a e;
    public com.fyber.inneractive.sdk.flow.promo.controller.webview.handler.b d = new com.fyber.inneractive.sdk.flow.promo.controller.webview.handler.b(this);
    public j f = new j();

    public g(com.fyber.inneractive.sdk.flow.promo.store.model.c cVar, a aVar) {
        this.e = aVar;
        this.c = new com.fyber.inneractive.sdk.flow.promo.store.controller.webview.a(this, this.e);
        try {
            this.a = new com.fyber.inneractive.sdk.flow.promo.c(this.c);
        } catch (Throwable th) {
            IAlog.a("failed to create a promo webview", new Object[0]);
            this.e.a(com.fyber.inneractive.sdk.network.events.b.NO_WEBVIEW_INSTALLED, th.getLocalizedMessage(), null);
        }
        this.b = cVar;
    }

    @Override // com.fyber.inneractive.sdk.flow.promo.controller.webview.bridge.a
    public final void a(HashMap map) {
        String str = (String) map.get("error");
        if (TextUtils.isEmpty(str)) {
            str = "Unknown error occurred on Store Promo side";
        }
        a aVar = this.e;
        if (aVar != null) {
            aVar.a(com.fyber.inneractive.sdk.network.events.b.TEMPLATE_ERROR, str, null);
        }
    }

    @Override // com.fyber.inneractive.sdk.flow.promo.controller.webview.bridge.a
    public final void b() {
        com.fyber.inneractive.sdk.flow.promo.c cVar = this.a;
        if (cVar != null) {
            cVar.a("DTStorePromoBridge.nativeCallComplete()");
        }
    }

    @Override // com.fyber.inneractive.sdk.flow.promo.controller.webview.bridge.a
    public final void a() {
        com.fyber.inneractive.sdk.flow.promo.store.model.c cVar;
        a aVar;
        com.fyber.inneractive.sdk.flow.promo.c cVar2 = this.a;
        if (cVar2 == null || (cVar = this.b) == null || (aVar = this.e) == null) {
            return;
        }
        aVar.a(cVar2, cVar);
    }

    @Override // com.fyber.inneractive.sdk.flow.promo.controller.webview.bridge.a
    public final void a(int i, h1 h1Var) {
    }

    @Override // com.fyber.inneractive.sdk.flow.promo.controller.webview.handler.a
    public final void a(String str, HashMap map) throws NumberFormatException {
        com.fyber.inneractive.sdk.flow.promo.c cVar = this.a;
        if (cVar == null) {
            IAlog.b("StorePromoContentLoader: onCommandReceived: command: %s the webview is null", str);
            return;
        }
        com.fyber.inneractive.sdk.flow.promo.controller.webview.handler.b bVar = this.d;
        if (bVar != null) {
            bVar.a(str, map, cVar.getLastClickedLocation());
        }
    }
}
