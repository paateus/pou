package com.fyber.inneractive.sdk.activities;

import android.webkit.RenderProcessGoneDetail;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import com.fyber.inneractive.sdk.network.u;
import com.fyber.inneractive.sdk.network.w;
import com.fyber.inneractive.sdk.network.z;
import com.fyber.inneractive.sdk.util.IAlog;
import com.fyber.inneractive.sdk.util.l1;
import com.fyber.inneractive.sdk.util.r0;
import com.fyber.inneractive.sdk.util.v;
import org.json.JSONException;
import org.json.JSONObject;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class a extends WebViewClient {
    public final /* synthetic */ FyberReportAdActivity a;

    public a(FyberReportAdActivity fyberReportAdActivity) {
        this.a = fyberReportAdActivity;
    }

    @Override // android.webkit.WebViewClient
    public final void onReceivedError(WebView webView, int i, String str, String str2) {
        IAlog.f("Received Error on WebViewClient: Code: %d, Description: %s, failingUrl: %s", Integer.valueOf(i), str, str2);
    }

    @Override // android.webkit.WebViewClient
    public final boolean onRenderProcessGone(WebView webView, RenderProcessGoneDetail renderProcessGoneDetail) {
        z.a("WebViewRendererProcessGone", "Web view renderer process has gone. Web view destroyed", null, null);
        FyberReportAdActivity fyberReportAdActivity = this.a;
        if (fyberReportAdActivity.b == webView) {
            fyberReportAdActivity.b = null;
        }
        if (webView != null) {
            v.a(webView);
            webView.destroy();
        }
        this.a.finish();
        return true;
    }

    @Override // android.webkit.WebViewClient
    public final boolean shouldOverrideUrlLoading(WebView webView, String str) throws JSONException {
        com.fyber.inneractive.sdk.flow.j jVar;
        if (str == null) {
            return false;
        }
        if (l1.a(str)) {
            WebView webView2 = this.a.b;
            if (webView2 != null) {
                webView2.loadUrl("chrome://crash");
            }
            return true;
        }
        if (!str.startsWith("fybermarketplace://reportAd?") || (jVar = FyberReportAdActivity.f) == null) {
            return false;
        }
        String strSubstring = str.substring(28);
        com.fyber.inneractive.sdk.flow.i iVar = (com.fyber.inneractive.sdk.flow.i) jVar;
        w wVar = new w(u.FYBER_REPORT_AD, iVar.b, iVar.c);
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("message", strSubstring);
        } catch (Exception unused) {
            IAlog.f("Got exception adding param to json object: %s, %s", "message", strSubstring);
        }
        wVar.f.put(jSONObject);
        wVar.g = true;
        wVar.a((String) null);
        WebView webView3 = this.a.b;
        if (webView3 != null) {
            r0.a(webView3, "reportSent();");
        }
        return true;
    }
}
