package com.unity3d.ads.adplayer.webviewpool;

import android.webkit.WebView;
import com.unity3d.ads.adplayer.AndroidWebViewClient;
import defpackage.vz0;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes2.dex */
public final class PoolEntry {
    private final AndroidWebViewClient client;
    private final WebView webView;

    public PoolEntry(WebView webView, AndroidWebViewClient androidWebViewClient) {
        webView.getClass();
        androidWebViewClient.getClass();
        this.webView = webView;
        this.client = androidWebViewClient;
    }

    public static /* synthetic */ PoolEntry copy$default(PoolEntry poolEntry, WebView webView, AndroidWebViewClient androidWebViewClient, int i, Object obj) {
        if ((i & 1) != 0) {
            webView = poolEntry.webView;
        }
        if ((i & 2) != 0) {
            androidWebViewClient = poolEntry.client;
        }
        return poolEntry.copy(webView, androidWebViewClient);
    }

    public final WebView component1() {
        return this.webView;
    }

    public final AndroidWebViewClient component2() {
        return this.client;
    }

    public final PoolEntry copy(WebView webView, AndroidWebViewClient androidWebViewClient) {
        webView.getClass();
        androidWebViewClient.getClass();
        return new PoolEntry(webView, androidWebViewClient);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof PoolEntry)) {
            return false;
        }
        PoolEntry poolEntry = (PoolEntry) obj;
        return vz0.a(this.webView, poolEntry.webView) && vz0.a(this.client, poolEntry.client);
    }

    public final AndroidWebViewClient getClient() {
        return this.client;
    }

    public final WebView getWebView() {
        return this.webView;
    }

    public int hashCode() {
        return (this.webView.hashCode() * 31) + this.client.hashCode();
    }

    public String toString() {
        return "PoolEntry(webView=" + this.webView + ", client=" + this.client + ')';
    }
}
