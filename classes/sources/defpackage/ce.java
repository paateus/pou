package defpackage;

import android.webkit.WebView;
import android.webkit.WebViewRenderProcess;
import android.webkit.WebViewRenderProcessClient;
import java.util.concurrent.Executor;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public abstract class ce {
    public static WebViewRenderProcess a(WebView webView) {
        return webView.getWebViewRenderProcess();
    }

    public static WebViewRenderProcessClient b(WebView webView) {
        return webView.getWebViewRenderProcessClient();
    }

    public static void c(WebView webView, s63 s63Var) {
        webView.setWebViewRenderProcessClient(null);
    }

    public static void d(WebView webView, Executor executor, s63 s63Var) {
        webView.setWebViewRenderProcessClient(executor, null);
    }
}
