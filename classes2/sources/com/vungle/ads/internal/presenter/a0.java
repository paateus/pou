package com.vungle.ads.internal.presenter;

import android.webkit.WebView;
import defpackage.vz0;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes2.dex */
public final class a0 {
    public final WebView a;
    public final com.vungle.ads.internal.ui.x b;

    public a0(com.vungle.ads.internal.ui.x xVar, WebView webView) {
        webView.getClass();
        xVar.getClass();
        this.a = webView;
        this.b = xVar;
    }

    public final WebView a() {
        return this.a;
    }

    public final com.vungle.ads.internal.ui.x b() {
        return this.b;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof a0)) {
            return false;
        }
        a0 a0Var = (a0) obj;
        return vz0.a(this.a, a0Var.a) && vz0.a(this.b, a0Var.b);
    }

    public final int hashCode() {
        return this.b.hashCode() + (this.a.hashCode() * 31);
    }

    public final String toString() {
        StringBuilder sbA = com.iab.omid.library.vungle.internal.l.a("WebViewEntry(webView=");
        sbA.append(this.a);
        sbA.append(", webViewClient=");
        sbA.append(this.b);
        sbA.append(')');
        return sbA.toString();
    }
}
