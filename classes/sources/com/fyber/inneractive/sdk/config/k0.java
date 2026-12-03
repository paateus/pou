package com.fyber.inneractive.sdk.config;

import android.webkit.WebView;
import com.fyber.inneractive.sdk.util.IAlog;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class k0 implements Runnable {
    @Override // java.lang.Runnable
    public final void run() {
        WebView webView;
        IAConfigManager iAConfigManager = IAConfigManager.Q;
        WebView webView2 = iAConfigManager.M;
        if (webView2 == null || iAConfigManager.g == null) {
            return;
        }
        webView2.destroy();
        try {
            webView = new WebView(iAConfigManager.g);
            webView.setWebViewClient(new c0());
        } catch (Throwable unused) {
            IAlog.a("failed to create a new webview", new Object[0]);
            webView = null;
        }
        iAConfigManager.M = webView;
    }
}
