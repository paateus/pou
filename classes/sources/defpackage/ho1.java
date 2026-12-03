package defpackage;

import java.lang.reflect.InvocationHandler;
import java.util.Objects;
import java.util.concurrent.Callable;
import org.chromium.support_lib_boundary.WebViewPageBoundaryInterface;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public class ho1 implements fo1 {
    private final WebViewPageBoundaryInterface mPageBoundaryInterface;

    public ho1(WebViewPageBoundaryInterface webViewPageBoundaryInterface) {
        this.mPageBoundaryInterface = webViewPageBoundaryInterface;
    }

    public static /* synthetic */ Object a(WebViewPageBoundaryInterface webViewPageBoundaryInterface) {
        return new ho1(webViewPageBoundaryInterface);
    }

    public static fo1 b(InvocationHandler invocationHandler) {
        final WebViewPageBoundaryInterface webViewPageBoundaryInterface = (WebViewPageBoundaryInterface) dn.a(WebViewPageBoundaryInterface.class, invocationHandler);
        Object orCreatePeer = webViewPageBoundaryInterface.getOrCreatePeer(new Callable() { // from class: go1
            @Override // java.util.concurrent.Callable
            public final Object call() {
                return ho1.a(webViewPageBoundaryInterface);
            }
        });
        Objects.requireNonNull(orCreatePeer);
        return (fo1) orCreatePeer;
    }
}
