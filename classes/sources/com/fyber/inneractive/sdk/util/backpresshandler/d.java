package com.fyber.inneractive.sdk.util.backpresshandler;

import android.app.Activity;
import android.os.Build;
import android.webkit.WebView;
import com.fyber.inneractive.sdk.util.IAlog;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class d {
    public c a;
    public e b;
    public WebView c;

    public final void a() {
        if (Build.VERSION.SDK_INT >= 33 && this.a != null) {
            try {
                WebView webView = this.c;
                if (webView != null && (webView.getContext() instanceof Activity)) {
                    ((Activity) this.c.getContext()).getOnBackInvokedDispatcher().unregisterOnBackInvokedCallback(this.a);
                }
                this.a = null;
            } catch (Exception e) {
                IAlog.f("%s: failed to unregisterOnBackInvokedCallback: %s", "IAWebviewBackPressHandler", e.getMessage());
            }
        }
        WebView webView2 = this.c;
        this.c = null;
        this.b = null;
        if (webView2 != null) {
            webView2.post(new a(webView2));
        }
    }

    public final void a(WebView webView, e eVar) {
        WebView webView2;
        a();
        this.b = eVar;
        this.c = webView;
        if (webView != null) {
            webView.setOnKeyListener(new b(this));
        }
        if (Build.VERSION.SDK_INT < 33 || (webView2 = this.c) == null || !(webView2.getContext() instanceof Activity)) {
            return;
        }
        this.a = new c(this);
        ((Activity) this.c.getContext()).getOnBackInvokedDispatcher().registerOnBackInvokedCallback(0, this.a);
    }
}
