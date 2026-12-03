package ads_mobile_sdk;

import android.net.Uri;
import android.webkit.WebResourceRequest;
import android.webkit.WebView;
import android.webkit.WebViewClient;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class t21 extends WebViewClient {
    public final /* synthetic */ u21 a;

    public t21(u21 u21Var) {
        this.a = u21Var;
    }

    @Override // android.webkit.WebViewClient
    public final boolean shouldOverrideUrlLoading(WebView webView, WebResourceRequest webResourceRequest) {
        webView.getClass();
        webResourceRequest.getClass();
        g41 g41Var = this.a.a;
        Uri url = webResourceRequest.getUrl();
        url.getClass();
        g41Var.a(url);
        return true;
    }
}
