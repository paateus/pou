package com.fyber.inneractive.sdk.flow.promo.ignite.controller.webview;

import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.text.TextUtils;
import android.webkit.WebResourceError;
import android.webkit.WebResourceRequest;
import android.webkit.WebResourceResponse;
import android.webkit.WebView;
import com.fyber.inneractive.sdk.flow.promo.ignite.c;
import com.fyber.inneractive.sdk.flow.promo.ignite.e;
import com.fyber.inneractive.sdk.ignite.o;
import com.fyber.inneractive.sdk.network.events.b;
import com.fyber.inneractive.sdk.network.z;
import com.fyber.inneractive.sdk.util.IAlog;
import com.fyber.inneractive.sdk.util.e0;
import com.fyber.inneractive.sdk.util.g0;
import com.fyber.inneractive.sdk.util.h0;
import com.fyber.inneractive.sdk.util.i0;
import com.google.android.gms.ads.RequestConfiguration;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class a extends com.fyber.inneractive.sdk.flow.promo.controller.webview.a {
    public static final String d = IAlog.a(a.class);
    public c c;

    public a(com.fyber.inneractive.sdk.flow.promo.controller.webview.handler.a aVar, com.fyber.inneractive.sdk.flow.promo.controller.listener.a aVar2) {
        super(aVar, aVar2);
    }

    @Override // com.fyber.inneractive.sdk.flow.promo.controller.webview.a
    public final boolean a(Uri uri) {
        return (uri == null || TextUtils.isEmpty(uri.getScheme()) || TextUtils.isEmpty(uri.getAuthority()) || TextUtils.isEmpty(uri.getHost())) ? false : true;
    }

    @Override // com.fyber.inneractive.sdk.flow.promo.controller.webview.a
    public final String b() {
        return d;
    }

    @Override // com.fyber.inneractive.sdk.flow.promo.controller.webview.a, android.webkit.WebViewClient
    public final void onReceivedError(WebView webView, WebResourceRequest webResourceRequest, WebResourceError webResourceError) {
        if (webResourceRequest == null || !webResourceRequest.isForMainFrame()) {
            return;
        }
        o oVar = (webResourceError == null || webResourceError.getErrorCode() != 401) ? o.LOAD_WEBPAGE_HTTP_ERROR : o.FAILED_TO_AUTHENTICATE;
        b bVar = b.TEMPLATE_RESOURCE_ERROR;
        String string = webResourceRequest.getUrl() != null ? webResourceRequest.getUrl().toString() : RequestConfiguration.MAX_AD_CONTENT_RATING_UNSPECIFIED;
        String strA = oVar.a();
        com.fyber.inneractive.sdk.flow.promo.controller.listener.a aVar = this.b;
        if (aVar != null) {
            aVar.a(bVar, strA, string);
        }
    }

    @Override // android.webkit.WebViewClient
    public final void onReceivedHttpError(WebView webView, WebResourceRequest webResourceRequest, WebResourceResponse webResourceResponse) {
        if (webResourceRequest == null || !webResourceRequest.isForMainFrame()) {
            return;
        }
        o oVar = (webResourceResponse == null || webResourceResponse.getStatusCode() != 401) ? o.LOAD_WEBPAGE_HTTP_ERROR : o.FAILED_TO_AUTHENTICATE;
        b bVar = b.HTTP_ERROR;
        String string = webResourceRequest.getUrl() != null ? webResourceRequest.getUrl().toString() : RequestConfiguration.MAX_AD_CONTENT_RATING_UNSPECIFIED;
        String strA = oVar.a();
        com.fyber.inneractive.sdk.flow.promo.controller.listener.a aVar = this.b;
        if (aVar != null) {
            aVar.a(bVar, strA, string);
        }
    }

    @Override // com.fyber.inneractive.sdk.flow.promo.controller.webview.a, android.webkit.WebViewClient
    public final boolean shouldOverrideUrlLoading(WebView webView, String str) {
        c cVar;
        Uri uri = Uri.parse(str);
        String strConcat = null;
        String scheme = uri != null ? uri.getScheme() : null;
        if ("http".equalsIgnoreCase(scheme) || "https".equalsIgnoreCase(scheme)) {
            Context context = webView.getContext();
            String str2 = d;
            IAlog.a("%s: opening web link outside the store page: %s", str2, str);
            e0 e0VarA = i0.a(context, str, g0.OPEN_EVERYTHING);
            h0 h0Var = e0VarA.a;
            if (h0Var == h0.FAILED) {
                IAlog.b("%s: failed to open web link: %s", str2, str);
                Throwable th = e0VarA.b;
                if (th != null) {
                    z.a(th, null, null);
                }
            } else if ((h0Var == h0.OPEN_IN_EXTERNAL_BROWSER || h0Var == h0.OPEN_IN_EXTERNAL_APPLICATION || h0Var == h0.OPENED_USING_CHROME_NAVIGATE) && (cVar = this.c) != null) {
                e eVar = (e) cVar;
                eVar.a(new com.fyber.inneractive.sdk.flow.promo.observer.c(eVar.f(), eVar.g, com.fyber.inneractive.sdk.flow.promo.observer.b.IGNITE, 2));
            }
            return true;
        }
        if ("mailto".equalsIgnoreCase(uri != null ? uri.getScheme() : null)) {
            strConcat = str;
        } else if (!str.contains("://") && str.contains("@")) {
            strConcat = "mailto:".concat(str);
        }
        if (strConcat == null) {
            super.shouldOverrideUrlLoading(webView, str);
            return true;
        }
        Context context2 = webView.getContext();
        String str3 = d;
        IAlog.a("%s: opening mail link outside the store page: %s", str3, strConcat);
        if (i0.a(context2, new Intent("android.intent.action.VIEW", Uri.parse(strConcat)))) {
            c cVar2 = this.c;
            if (cVar2 != null) {
                e eVar2 = (e) cVar2;
                eVar2.a(new com.fyber.inneractive.sdk.flow.promo.observer.c(eVar2.f(), eVar2.g, com.fyber.inneractive.sdk.flow.promo.observer.b.IGNITE, 2));
            }
        } else {
            IAlog.b("%s: failed to open mail link (no email app installed): %s", str3, strConcat);
        }
        return true;
    }

    @Override // com.fyber.inneractive.sdk.flow.promo.controller.webview.a
    public final void a() {
        this.a = null;
        this.b = null;
        this.c = null;
    }
}
