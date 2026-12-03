package defpackage;

import android.webkit.WebView;

/* loaded from: /content/classes2.dex */
public class sc3 extends r3 {
    public sc3(String str, WebView webView) {
        super(str);
        if (webView != null && !webView.getSettings().getJavaScriptEnabled()) {
            webView.getSettings().setJavaScriptEnabled(true);
        }
        h(webView);
    }
}
