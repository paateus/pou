package defpackage;

import androidx.webkit.WebViewFeature;
import java.lang.reflect.InvocationHandler;
import org.chromium.support_lib_boundary.WebViewNavigationClientBoundaryInterface;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public class o53 implements WebViewNavigationClientBoundaryInterface {
    public o53(n53 n53Var) {
    }

    public n53 a() {
        return null;
    }

    public String[] getSupportedFeatures() {
        return new String[]{WebViewFeature.NAVIGATION_CALLBACK_BASIC};
    }

    public void onFirstContentfulPaint(InvocationHandler invocationHandler) {
        ho1.b(invocationHandler);
        throw null;
    }

    public void onNavigationCompleted(InvocationHandler invocationHandler) {
        ej1.b(invocationHandler);
        throw null;
    }

    public void onNavigationRedirected(InvocationHandler invocationHandler) {
        ej1.b(invocationHandler);
        throw null;
    }

    public void onNavigationStarted(InvocationHandler invocationHandler) {
        ej1.b(invocationHandler);
        throw null;
    }

    public void onPageDOMContentLoadedEventFired(InvocationHandler invocationHandler) {
        ho1.b(invocationHandler);
        throw null;
    }

    public void onPageDeleted(InvocationHandler invocationHandler) {
        ho1.b(invocationHandler);
        throw null;
    }

    public void onPageLoadEventFired(InvocationHandler invocationHandler) {
        ho1.b(invocationHandler);
        throw null;
    }
}
