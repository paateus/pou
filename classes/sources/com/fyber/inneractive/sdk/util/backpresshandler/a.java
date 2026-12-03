package com.fyber.inneractive.sdk.util.backpresshandler;

import android.webkit.WebView;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class a implements Runnable {
    public final /* synthetic */ WebView a;

    public a(WebView webView) {
        this.a = webView;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.a.setOnKeyListener(null);
    }
}
