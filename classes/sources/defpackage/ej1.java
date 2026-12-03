package defpackage;

import java.lang.reflect.InvocationHandler;
import java.util.Objects;
import java.util.concurrent.Callable;
import org.chromium.support_lib_boundary.WebViewNavigationBoundaryInterface;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public class ej1 implements cj1 {
    public WebViewNavigationBoundaryInterface a;

    public ej1(WebViewNavigationBoundaryInterface webViewNavigationBoundaryInterface) {
        this.a = webViewNavigationBoundaryInterface;
    }

    public static /* synthetic */ Object a(WebViewNavigationBoundaryInterface webViewNavigationBoundaryInterface) {
        return new ej1(webViewNavigationBoundaryInterface);
    }

    public static cj1 b(InvocationHandler invocationHandler) {
        final WebViewNavigationBoundaryInterface webViewNavigationBoundaryInterface = (WebViewNavigationBoundaryInterface) dn.a(WebViewNavigationBoundaryInterface.class, invocationHandler);
        Object orCreatePeer = webViewNavigationBoundaryInterface.getOrCreatePeer(new Callable() { // from class: dj1
            @Override // java.util.concurrent.Callable
            public final Object call() {
                return ej1.a(webViewNavigationBoundaryInterface);
            }
        });
        Objects.requireNonNull(orCreatePeer);
        return (cj1) orCreatePeer;
    }
}
