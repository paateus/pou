package com.fyber.inneractive.sdk.measurement.tracker;

import android.webkit.WebView;
import com.fyber.inneractive.sdk.util.r0;
import com.fyber.inneractive.sdk.web.m;
import defpackage.bo1;
import defpackage.d30;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class b extends e {
    public b(to1 to1Var, m mVar) {
        super(to1Var, mVar);
    }

    @Override // com.fyber.inneractive.sdk.measurement.tracker.e
    public final void a(m mVar) {
        super.a(mVar);
        mVar.loadUrl("javascript:FyberMraidVideoTracker.initOmid(\"" + this.d.b() + "\",\"" + this.d.c() + "\");");
    }

    @Override // com.fyber.inneractive.sdk.measurement.tracker.e
    public final m3 b() {
        try {
            d30 d30Var = d30.DEFINED_BY_JAVASCRIPT;
            cy0 cy0Var = cy0.b;
            bo1 bo1Var = bo1.JAVASCRIPT;
            return m3.a(d30Var, cy0Var, bo1Var, bo1Var, false);
        } catch (Throwable unused) {
            return null;
        }
    }

    @Override // com.fyber.inneractive.sdk.measurement.tracker.e
    public final void c() {
        WebView webView;
        if (this.c || this.a == null || (webView = this.e) == null) {
            return;
        }
        this.c = true;
        r0.a(webView, "FyberMraidVideoTracker.impression();");
    }

    @Override // com.fyber.inneractive.sdk.measurement.tracker.e
    public final void a() {
        WebView webView = this.e;
        if (webView != null) {
            r0.a(webView, "FyberMraidVideoTracker.adUserInteraction();");
        }
    }
}
