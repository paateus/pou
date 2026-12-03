package com.unity3d.ads.core.domain.adload;

import com.unity3d.ads.adplayer.AdPlayer;
import com.unity3d.ads.adplayer.WebViewBridge;
import com.unity3d.ads.adplayer.model.LoadEvent;
import defpackage.vz0;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes2.dex */
public final class PreloadedWebView {
    private final AdPlayer adPlayer;
    private final WebViewBridge bridge;
    private final LoadEvent loadEvent;

    public PreloadedWebView(AdPlayer adPlayer, WebViewBridge webViewBridge, LoadEvent loadEvent) {
        adPlayer.getClass();
        webViewBridge.getClass();
        loadEvent.getClass();
        this.adPlayer = adPlayer;
        this.bridge = webViewBridge;
        this.loadEvent = loadEvent;
    }

    public static /* synthetic */ PreloadedWebView copy$default(PreloadedWebView preloadedWebView, AdPlayer adPlayer, WebViewBridge webViewBridge, LoadEvent loadEvent, int i, Object obj) {
        if ((i & 1) != 0) {
            adPlayer = preloadedWebView.adPlayer;
        }
        if ((i & 2) != 0) {
            webViewBridge = preloadedWebView.bridge;
        }
        if ((i & 4) != 0) {
            loadEvent = preloadedWebView.loadEvent;
        }
        return preloadedWebView.copy(adPlayer, webViewBridge, loadEvent);
    }

    public final AdPlayer component1() {
        return this.adPlayer;
    }

    public final WebViewBridge component2() {
        return this.bridge;
    }

    public final LoadEvent component3() {
        return this.loadEvent;
    }

    public final PreloadedWebView copy(AdPlayer adPlayer, WebViewBridge webViewBridge, LoadEvent loadEvent) {
        adPlayer.getClass();
        webViewBridge.getClass();
        loadEvent.getClass();
        return new PreloadedWebView(adPlayer, webViewBridge, loadEvent);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof PreloadedWebView)) {
            return false;
        }
        PreloadedWebView preloadedWebView = (PreloadedWebView) obj;
        return vz0.a(this.adPlayer, preloadedWebView.adPlayer) && vz0.a(this.bridge, preloadedWebView.bridge) && vz0.a(this.loadEvent, preloadedWebView.loadEvent);
    }

    public final AdPlayer getAdPlayer() {
        return this.adPlayer;
    }

    public final WebViewBridge getBridge() {
        return this.bridge;
    }

    public final LoadEvent getLoadEvent() {
        return this.loadEvent;
    }

    public int hashCode() {
        return (((this.adPlayer.hashCode() * 31) + this.bridge.hashCode()) * 31) + this.loadEvent.hashCode();
    }

    public String toString() {
        return "PreloadedWebView(adPlayer=" + this.adPlayer + ", bridge=" + this.bridge + ", loadEvent=" + this.loadEvent + ')';
    }
}
