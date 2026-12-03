package com.fyber.inneractive.sdk.flow.promo.controller.webview;

import android.net.Uri;
import android.os.Build;
import android.webkit.RenderProcessGoneDetail;
import android.webkit.WebResourceError;
import android.webkit.WebResourceRequest;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import com.fyber.inneractive.sdk.network.events.b;
import com.fyber.inneractive.sdk.util.IAlog;
import com.fyber.inneractive.sdk.util.i0;
import com.google.android.gms.ads.RequestConfiguration;
import java.util.HashMap;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public abstract class a extends WebViewClient {
    public com.fyber.inneractive.sdk.flow.promo.controller.webview.handler.a a;
    public com.fyber.inneractive.sdk.flow.promo.controller.listener.a b;

    public a(com.fyber.inneractive.sdk.flow.promo.controller.webview.handler.a aVar, com.fyber.inneractive.sdk.flow.promo.controller.listener.a aVar2) {
        this.a = aVar;
        this.b = aVar2;
    }

    public final void a(String str, RenderProcessGoneDetail renderProcessGoneDetail) {
        String strValueOf;
        strValueOf = "unknown";
        if (Build.VERSION.SDK_INT >= 26) {
            strValueOf = renderProcessGoneDetail != null ? String.valueOf(renderProcessGoneDetail.didCrash()) : "unknown";
            IAlog.a("%s: onRenderProcessGone: handled, webview crashed: %s view: %s", b(), strValueOf, str);
        } else {
            IAlog.a("%s: onRenderProcessGone: handled, view: %s", b(), str);
        }
        String str2 = "Webview did crash: " + strValueOf + " on webview: " + str;
        b bVar = b.WEB_VIEW_CRASH_ERROR;
        com.fyber.inneractive.sdk.flow.promo.controller.listener.a aVar = this.b;
        if (aVar != null) {
            aVar.a(bVar, str2, null);
        }
    }

    public abstract boolean a(Uri uri);

    public abstract String b();

    @Override // android.webkit.WebViewClient
    public void onReceivedError(WebView webView, WebResourceRequest webResourceRequest, WebResourceError webResourceError) {
        int errorCode;
        super.onReceivedError(webView, webResourceRequest, webResourceError);
        String string = RequestConfiguration.MAX_AD_CONTENT_RATING_UNSPECIFIED;
        if (webResourceError != null) {
            if (webResourceError.getDescription() != null) {
                string = webResourceError.getDescription().toString();
            }
            errorCode = webResourceError.getErrorCode();
        } else {
            errorCode = -999;
        }
        String string2 = (webResourceRequest == null || webResourceRequest.getUrl() == null) ? "unknown" : webResourceRequest.getUrl().toString();
        IAlog.a("%s: onReceivedError: error: %s errorCode: %d, failing url: %s", b(), string, Integer.valueOf(errorCode), string2);
        String str = string + " errCode: " + errorCode;
        b bVar = b.TEMPLATE_CONTENT_ERROR;
        if (!i0.e(string2)) {
            string2 = null;
        }
        com.fyber.inneractive.sdk.flow.promo.controller.listener.a aVar = this.b;
        if (aVar != null) {
            aVar.a(bVar, str, string2);
        }
    }

    @Override // android.webkit.WebViewClient
    public final boolean onRenderProcessGone(WebView webView, RenderProcessGoneDetail renderProcessGoneDetail) {
        if (webView == null) {
            a("unknown", renderProcessGoneDetail);
            return true;
        }
        a(webView.toString(), renderProcessGoneDetail);
        webView.destroy();
        return true;
    }

    @Override // android.webkit.WebViewClient
    public boolean shouldOverrideUrlLoading(WebView webView, String str) {
        IAlog.a("%s: shouldOverrideUrlLoading: url: %s", b(), str);
        Uri uri = Uri.parse(str);
        if (!a(uri)) {
            return true;
        }
        HashMap mapA = i0.a(uri);
        String host = uri.getHost();
        com.fyber.inneractive.sdk.flow.promo.controller.webview.handler.a aVar = this.a;
        if (aVar == null) {
            return true;
        }
        aVar.a(host, mapA);
        return true;
    }

    public void a() {
        this.a = null;
        this.b = null;
    }

    @Override // android.webkit.WebViewClient
    public void onReceivedError(WebView webView, int i, String str, String str2) {
        super.onReceivedError(webView, i, str, str2);
        IAlog.a("%s: onReceivedError: error: %s errorCode: %d, failing url: %s", b(), str, Integer.valueOf(i), str2);
        String str3 = str + " errCode: " + i;
        b bVar = b.TEMPLATE_CONTENT_ERROR;
        if (!i0.e(str2)) {
            str2 = null;
        }
        com.fyber.inneractive.sdk.flow.promo.controller.listener.a aVar = this.b;
        if (aVar != null) {
            aVar.a(bVar, str3, str2);
        }
    }
}
