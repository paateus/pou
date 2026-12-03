package com.unity3d.ads.adplayer;

import android.webkit.WebView;
import defpackage.bq2;
import defpackage.r10;
import org.json.JSONArray;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes2.dex */
public interface WebViewContainer {
    Object addJavascriptInterface(WebViewBridge webViewBridge, String str, r10 r10Var);

    Object destroy(r10 r10Var);

    Object evaluateJavascript(HandlerType handlerType, JSONArray jSONArray, r10 r10Var);

    bq2 getLastInputEvent();

    WebView getWebView();

    bq2 isRenderProcessGone();

    Object loadUrl(String str, r10 r10Var);
}
