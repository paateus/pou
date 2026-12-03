package com.fyber.inneractive.sdk.flow.promo.controller;

import com.fyber.inneractive.sdk.flow.promo.c;
import com.fyber.inneractive.sdk.util.IAlog;
import com.fyber.inneractive.sdk.util.h1;
import java.util.HashMap;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public abstract class b implements com.fyber.inneractive.sdk.flow.promo.controller.webview.handler.a, com.fyber.inneractive.sdk.flow.promo.controller.webview.bridge.a, com.fyber.inneractive.sdk.flow.promo.controller.listener.a {
    public c a;
    public com.fyber.inneractive.sdk.flow.promo.controller.webview.a b;
    public boolean c = false;
    public com.fyber.inneractive.sdk.flow.promo.controller.webview.handler.b d = new com.fyber.inneractive.sdk.flow.promo.controller.webview.handler.b(this);

    @Override // com.fyber.inneractive.sdk.flow.promo.controller.webview.handler.a
    public void a(String str, HashMap map) throws NumberFormatException {
        c cVar = this.a;
        if (cVar == null) {
            IAlog.b("StorePromoWebViewController: onCommandReceived: command: %s the webview is null", str);
            return;
        }
        h1 lastClickedLocation = cVar.getLastClickedLocation();
        com.fyber.inneractive.sdk.flow.promo.controller.webview.handler.b bVar = this.d;
        if (bVar != null) {
            bVar.a(str, map, lastClickedLocation);
        }
    }

    public void c() {
        c cVar = this.a;
        if (cVar != null) {
            cVar.stopLoading();
        }
    }
}
