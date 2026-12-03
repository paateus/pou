package defpackage;

import android.net.Uri;
import android.os.Bundle;
import android.os.CancellationSignal;
import android.webkit.ValueCallback;
import android.webkit.WebChromeClient;
import android.webkit.WebViewClient;
import androidx.webkit.Profile;
import androidx.webkit.WebViewCompat;
import java.lang.reflect.InvocationHandler;
import java.util.concurrent.Executor;
import org.chromium.support_lib_boundary.ProfileBoundaryInterface;
import org.chromium.support_lib_boundary.WebViewProviderBoundaryInterface;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public class o63 {
    public final WebViewProviderBoundaryInterface a;

    public o63(WebViewProviderBoundaryInterface webViewProviderBoundaryInterface) {
        this.a = webViewProviderBoundaryInterface;
    }

    public h72 e(String str, String[] strArr) {
        return h72.a(this.a.addDocumentStartJavaScript(str, strArr));
    }

    public void f(Executor executor, fj1 fj1Var) {
        this.a.addWebViewNavigationListener(executor, dn.c(new gj1(fj1Var)));
    }

    public void g(String str, String[] strArr, WebViewCompat.d dVar) {
        this.a.addWebMessageListener(str, strArr, dn.c(new j53(dVar)));
    }

    public Profile h() {
        return new vx1((ProfileBoundaryInterface) dn.a(ProfileBoundaryInterface.class, this.a.getProfile()));
    }

    public WebChromeClient i() {
        return this.a.getWebChromeClient();
    }

    public n53 j() {
        InvocationHandler webViewNavigationClient = this.a.getWebViewNavigationClient();
        if (webViewNavigationClient == null) {
            return null;
        }
        ((o53) dn.e(webViewNavigationClient)).a();
        return null;
    }

    public WebViewClient k() {
        return this.a.getWebViewClient();
    }

    public r63 l() {
        return w63.c(this.a.getWebViewRenderer());
    }

    public s63 m() {
        InvocationHandler webViewRendererClient = this.a.getWebViewRendererClient();
        if (webViewRendererClient == null) {
            return null;
        }
        ((t63) dn.e(webViewRendererClient)).a();
        return null;
    }

    public boolean n() {
        return this.a.isAudioMuted();
    }

    public void o(i53 i53Var, Uri uri) {
        this.a.postMessageToMainFrame(dn.c(new g53(i53Var)), uri);
    }

    public void p(String str, CancellationSignal cancellationSignal, Executor executor, final tw1 tw1Var) {
        this.a.prerenderUrl(str, cancellationSignal, executor, new ValueCallback() { // from class: m63
            @Override // android.webkit.ValueCallback
            public final void onReceiveValue(Object obj) {
                tw1Var.a();
            }
        }, new ValueCallback() { // from class: n63
            @Override // android.webkit.ValueCallback
            public final void onReceiveValue(Object obj) {
                tw1Var.b(new sw1("Prerender operation failed", (Throwable) obj));
            }
        });
    }

    public void q(String str, CancellationSignal cancellationSignal, Executor executor, jp2 jp2Var, final tw1 tw1Var) {
        this.a.prerenderUrl(str, cancellationSignal, executor, dn.c(new kp2(jp2Var)), new ValueCallback() { // from class: k63
            @Override // android.webkit.ValueCallback
            public final void onReceiveValue(Object obj) {
                tw1Var.a();
            }
        }, new ValueCallback() { // from class: l63
            @Override // android.webkit.ValueCallback
            public final void onReceiveValue(Object obj) {
                tw1Var.b(new sw1("Prerender operation failed", (Throwable) obj));
            }
        });
    }

    public void r(fj1 fj1Var) {
        this.a.removeWebViewNavigationListener(dn.c(new gj1(fj1Var)));
    }

    public void s(String str) {
        this.a.removeWebMessageListener(str);
    }

    public void t(Bundle bundle, int i, boolean z) {
        this.a.saveState(bundle, i, z);
    }

    public void u(boolean z) {
        this.a.setAudioMuted(z);
    }

    public void v(String str) {
        this.a.setProfile(str);
    }

    public void w(n53 n53Var) {
        this.a.setWebViewNavigationClient(dn.c(new o53(n53Var)));
    }

    public void x(Executor executor, s63 s63Var) {
        this.a.setWebViewRendererClient((InvocationHandler) null);
    }
}
