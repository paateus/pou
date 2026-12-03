package com.fyber.inneractive.sdk.config;

import android.content.Context;
import android.webkit.WebView;
import com.fyber.inneractive.sdk.util.IAlog;
import com.google.android.gms.ads.RequestConfiguration;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class j0 implements Runnable {
    public final /* synthetic */ String a;
    public final /* synthetic */ String b;

    public j0(String str, String str2) {
        this.a = str;
        this.b = str2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        Context context;
        WebView webView;
        IAConfigManager iAConfigManager = IAConfigManager.Q;
        if (iAConfigManager.M == null && (context = iAConfigManager.g) != null) {
            try {
                webView = new WebView(context);
                webView.setWebViewClient(new c0());
            } catch (Throwable unused) {
                IAlog.a("failed to create a new webview", new Object[0]);
                webView = null;
            }
            iAConfigManager.M = webView;
        }
        WebView webView2 = iAConfigManager.M;
        String str = this.a;
        String str2 = this.b;
        if (webView2 != null) {
            if (str2 == null) {
                str2 = RequestConfiguration.MAX_AD_CONTENT_RATING_UNSPECIFIED;
            }
            webView2.loadDataWithBaseURL(str, str2, "text/html", "utf-8", null);
        }
        com.fyber.inneractive.sdk.util.r.b.postDelayed(IAConfigManager.S, 10000L);
    }
}
