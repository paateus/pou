package com.vungle.ads.internal.ui;

import android.webkit.RenderProcessGoneDetail;
import android.webkit.WebView;
import defpackage.lm0;
import defpackage.t71;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes2.dex */
public final class u extends t71 implements lm0 {
    public final /* synthetic */ WebView a;
    public final /* synthetic */ RenderProcessGoneDetail b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public u(WebView webView, RenderProcessGoneDetail renderProcessGoneDetail) {
        super(0);
        this.a = webView;
        this.b = renderProcessGoneDetail;
    }

    @Override // defpackage.lm0
    public final Object invoke() {
        StringBuilder sbA = com.iab.omid.library.vungle.internal.l.a("onRenderProcessGone url: ");
        WebView webView = this.a;
        sbA.append(webView != null ? webView.getUrl() : null);
        sbA.append(", did crash: ");
        RenderProcessGoneDetail renderProcessGoneDetail = this.b;
        sbA.append(renderProcessGoneDetail != null ? Boolean.valueOf(ap3.a(renderProcessGoneDetail)) : null);
        return sbA.toString();
    }
}
