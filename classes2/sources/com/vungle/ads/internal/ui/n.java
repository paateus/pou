package com.vungle.ads.internal.ui;

import android.webkit.WebView;
import android.webkit.WebViewRenderProcess;
import defpackage.lm0;
import defpackage.t71;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes2.dex */
public final class n extends t71 implements lm0 {
    public final /* synthetic */ WebView a;
    public final /* synthetic */ WebViewRenderProcess b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public n(WebView webView, WebViewRenderProcess webViewRenderProcess) {
        super(0);
        this.a = webView;
        this.b = webViewRenderProcess;
    }

    @Override // defpackage.lm0
    public final Object invoke() {
        StringBuilder sbA = com.iab.omid.library.vungle.internal.l.a("onRenderProcessUnresponsive(Title = ");
        sbA.append(this.a.getTitle());
        sbA.append(", URL = ");
        sbA.append(this.a.getOriginalUrl());
        sbA.append(", (webViewRenderProcess != null) = ");
        sbA.append(this.b != null);
        return sbA.toString();
    }
}
