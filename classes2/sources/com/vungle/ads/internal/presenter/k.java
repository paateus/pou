package com.vungle.ads.internal.presenter;

import android.webkit.WebView;
import defpackage.j03;
import defpackage.lm0;
import defpackage.t71;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes2.dex */
public final class k extends t71 implements lm0 {
    public final /* synthetic */ r a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public k(r rVar) {
        super(0);
        this.a = rVar;
    }

    @Override // defpackage.lm0
    public final Object invoke() {
        com.vungle.ads.internal.ui.x xVar = this.a.d;
        WebView webView = xVar.m;
        if (webView != null) {
            xVar.a(webView, "window.vungle.mraidBridgeExt.notifyPresentAppStoreFailed(0)");
        }
        return j03.a;
    }
}
