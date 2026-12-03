package ads_mobile_sdk;

import android.os.Message;
import android.webkit.ConsoleMessage;
import android.webkit.JsPromptResult;
import android.webkit.JsResult;
import android.webkit.WebChromeClient;
import android.webkit.WebView;
import com.google.common.base.Splitter;
import defpackage.ab4;
import defpackage.me3;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class u21 extends WebChromeClient {
    public final g41 a;
    public final ab4 b;

    public u21(g41 g41Var) {
        g41Var.getClass();
        this.a = g41Var;
        this.b = g41Var.a();
    }

    @Override // android.webkit.WebChromeClient
    public final void onCloseWindow(WebView webView) {
        me3 me3Var;
        webView.getClass();
        if (!(webView instanceof r31) || (me3Var = ((r31) webView).p) == null) {
            return;
        }
        me3Var.a(ky.c);
    }

    @Override // android.webkit.WebChromeClient
    public final boolean onConsoleMessage(ConsoleMessage consoleMessage) {
        consoleMessage.getClass();
        if (consoleMessage.message() == null) {
            return true;
        }
        zn.d(this.a.c, (a20) null, (s20) null, new s21(this, consoleMessage, null), 3, (Object) null);
        return true;
    }

    @Override // android.webkit.WebChromeClient
    public final boolean onCreateWindow(WebView webView, boolean z, boolean z2, Message message) {
        webView.getClass();
        message.getClass();
        WebView webView2 = new WebView(webView.getContext());
        webView2.setWebViewClient(new t21(this));
        Object obj = message.obj;
        obj.getClass();
        ((WebView.WebViewTransport) obj).setWebView(webView2);
        message.sendToTarget();
        return true;
    }

    @Override // android.webkit.WebChromeClient
    public final boolean onJsAlert(WebView webView, String str, String str2, JsResult jsResult) {
        webView.getClass();
        str.getClass();
        str2.getClass();
        jsResult.getClass();
        Splitter splitter = f01.a;
        f01.c("JavaScript alert() ignored: " + str2, null);
        jsResult.cancel();
        return true;
    }

    @Override // android.webkit.WebChromeClient
    public final boolean onJsConfirm(WebView webView, String str, String str2, JsResult jsResult) {
        webView.getClass();
        str.getClass();
        str2.getClass();
        jsResult.getClass();
        Splitter splitter = f01.a;
        f01.c("JavaScript confirm() ignored: " + str2, null);
        jsResult.cancel();
        return true;
    }

    @Override // android.webkit.WebChromeClient
    public final boolean onJsPrompt(WebView webView, String str, String str2, String str3, JsPromptResult jsPromptResult) {
        webView.getClass();
        str.getClass();
        str2.getClass();
        str3.getClass();
        jsPromptResult.getClass();
        Splitter splitter = f01.a;
        f01.c("JavaScript prompt() ignored: " + str2, null);
        jsPromptResult.cancel();
        return true;
    }
}
