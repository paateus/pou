package defpackage;

import java.lang.reflect.InvocationHandler;
import org.chromium.support_lib_boundary.WebViewNavigationListenerBoundaryInterface;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public class gj1 implements WebViewNavigationListenerBoundaryInterface {
    public static final String[] a = {"WEB_VIEW_NAVIGATION_LISTENER_V1"};

    public gj1(fj1 fj1Var) {
    }

    public boolean equals(Object obj) {
        if (obj == null || !(obj instanceof gj1)) {
            return false;
        }
        throw null;
    }

    public String[] getSupportedFeatures() {
        return a;
    }

    public int hashCode() {
        throw null;
    }

    public void onFirstContentfulPaint(InvocationHandler invocationHandler, long j) {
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
