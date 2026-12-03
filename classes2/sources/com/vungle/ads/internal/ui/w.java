package com.vungle.ads.internal.ui;

import android.webkit.WebView;
import com.vungle.ads.EvaluateJsError;
import defpackage.j03;
import defpackage.l32;
import defpackage.lm0;
import defpackage.n32;
import defpackage.t71;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes2.dex */
public final class w extends t71 implements lm0 {
    public final /* synthetic */ x a;
    public final /* synthetic */ WebView b;
    public final /* synthetic */ String c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public w(x xVar, WebView webView, String str) {
        super(0);
        this.a = xVar;
        this.b = webView;
        this.c = str;
    }

    @Override // defpackage.lm0
    public final Object invoke() {
        Object objB;
        WebView webView = this.b;
        String str = this.c;
        try {
            l32.a aVar = l32.b;
            j03 j03Var = null;
            if (webView != null) {
                webView.evaluateJavascript(str, null);
                j03Var = j03.a;
            }
            objB = l32.b(j03Var);
        } catch (Throwable th) {
            l32.a aVar2 = l32.b;
            objB = l32.b(n32.a(th));
        }
        x xVar = this.a;
        Throwable thE = l32.e(objB);
        if (thE != null) {
            StringBuilder sbA = com.iab.omid.library.vungle.internal.l.a("Evaluate js failed ");
            sbA.append(thE.getLocalizedMessage());
            new EvaluateJsError(sbA.toString()).setLogEntry$vungle_ads_release(xVar.a.q()).logErrorNoReturnValue$vungle_ads_release();
        }
        return j03.a;
    }
}
