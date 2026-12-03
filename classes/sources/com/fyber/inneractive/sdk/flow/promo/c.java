package com.fyber.inneractive.sdk.flow.promo;

import com.fyber.inneractive.sdk.web.m;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public class c extends m {
    public final com.fyber.inneractive.sdk.flow.promo.controller.webview.a h;

    public c(com.fyber.inneractive.sdk.flow.promo.controller.webview.a aVar) {
        this.h = aVar;
        setWebViewClient(aVar);
        getSettings().setJavaScriptEnabled(true);
        setHorizontalScrollBarEnabled(false);
        setHorizontalScrollbarOverlay(false);
        setVerticalScrollBarEnabled(false);
        setVerticalScrollbarOverlay(false);
        getSettings().setSupportZoom(false);
        setOverScrollMode(2);
    }

    @Override // com.fyber.inneractive.sdk.web.m, android.webkit.WebView
    public final void destroy() {
        this.h.a();
        super.destroy();
    }
}
