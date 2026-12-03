package com.fyber.inneractive.sdk.flow.promo.store.controller.webview;

import android.net.Uri;
import android.text.TextUtils;
import android.webkit.WebResourceError;
import android.webkit.WebResourceRequest;
import android.webkit.WebView;
import com.fyber.inneractive.sdk.config.IAConfigManager;
import com.fyber.inneractive.sdk.config.r;
import com.fyber.inneractive.sdk.config.v;
import com.fyber.inneractive.sdk.util.IAlog;
import com.google.android.gms.ads.RequestConfiguration;
import org.json.JSONArray;
import org.json.JSONException;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class a extends com.fyber.inneractive.sdk.flow.promo.controller.webview.a {
    public static final String[] c = {"https://fonts.googleapis.com", "https://fonts.googleapis.com"};

    public a(com.fyber.inneractive.sdk.flow.promo.controller.webview.handler.a aVar, com.fyber.inneractive.sdk.flow.promo.controller.listener.a aVar2) {
        super(aVar, aVar2);
    }

    public static boolean a(String str) {
        v vVar;
        if (str == null || (vVar = IAConfigManager.Q.u) == null) {
            return false;
        }
        r rVar = vVar.b;
        String[] strArr = c;
        String strA = rVar.a("font_urls", (String) null);
        if (strA != null) {
            try {
                JSONArray jSONArray = new JSONArray(strA);
                String[] strArr2 = new String[jSONArray.length()];
                for (int i = 0; i < jSONArray.length(); i++) {
                    strArr2[i] = jSONArray.getString(i);
                }
                strArr = strArr2;
            } catch (JSONException unused) {
            }
        }
        for (String str2 : strArr) {
            if (str.contains(str2.trim())) {
                return true;
            }
        }
        return false;
    }

    @Override // com.fyber.inneractive.sdk.flow.promo.controller.webview.a
    public final String b() {
        return "StorePromoWebviewClient";
    }

    @Override // com.fyber.inneractive.sdk.flow.promo.controller.webview.a, android.webkit.WebViewClient
    public final void onReceivedError(WebView webView, WebResourceRequest webResourceRequest, WebResourceError webResourceError) {
        Uri url = webResourceRequest != null ? webResourceRequest.getUrl() : Uri.EMPTY;
        String string = url != null ? url.toString() : RequestConfiguration.MAX_AD_CONTENT_RATING_UNSPECIFIED;
        if (a(string.trim())) {
            IAlog.a("%s: onReceivedError: isKnownFontUrlError: failing url: %s", "StorePromoWebviewClient", string);
        } else {
            super.onReceivedError(webView, webResourceRequest, webResourceError);
        }
    }

    @Override // com.fyber.inneractive.sdk.flow.promo.controller.webview.a, android.webkit.WebViewClient
    public final void onReceivedError(WebView webView, int i, String str, String str2) {
        if (a(str2)) {
            IAlog.a("%s: onReceivedError: isKnownFontUrlError: failing url: %s", "StorePromoWebviewClient", str2);
        } else {
            super.onReceivedError(webView, i, str, str2);
        }
    }

    @Override // com.fyber.inneractive.sdk.flow.promo.controller.webview.a
    public final boolean a(Uri uri) {
        return (uri == null || TextUtils.isEmpty(uri.getScheme()) || TextUtils.isEmpty(uri.getAuthority()) || TextUtils.isEmpty(uri.getHost()) || !"FyRemote://".toLowerCase().contains(uri.getScheme())) ? false : true;
    }
}
