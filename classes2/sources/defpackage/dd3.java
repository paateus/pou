package defpackage;

import android.webkit.WebView;

/* loaded from: /content/classes2.dex */
public class dd3 extends s3 {
    public dd3(String str, WebView webView) {
        super(str);
        if (webView != null && !webView.getSettings().getJavaScriptEnabled()) {
            webView.getSettings().setJavaScriptEnabled(true);
        }
        g(webView);
    }
}
