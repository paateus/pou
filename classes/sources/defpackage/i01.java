package defpackage;

import java.lang.reflect.InvocationHandler;
import java.util.concurrent.Callable;
import org.chromium.support_lib_boundary.JsReplyProxyBoundaryInterface;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public class i01 extends g01 {
    public final JsReplyProxyBoundaryInterface a;

    public i01(JsReplyProxyBoundaryInterface jsReplyProxyBoundaryInterface) {
        this.a = jsReplyProxyBoundaryInterface;
    }

    public static /* synthetic */ Object a(JsReplyProxyBoundaryInterface jsReplyProxyBoundaryInterface) {
        return new i01(jsReplyProxyBoundaryInterface);
    }

    public static i01 b(InvocationHandler invocationHandler) {
        final JsReplyProxyBoundaryInterface jsReplyProxyBoundaryInterface = (JsReplyProxyBoundaryInterface) dn.a(JsReplyProxyBoundaryInterface.class, invocationHandler);
        return (i01) jsReplyProxyBoundaryInterface.getOrCreatePeer(new Callable() { // from class: h01
            @Override // java.util.concurrent.Callable
            public final Object call() {
                return i01.a(jsReplyProxyBoundaryInterface);
            }
        });
    }
}
