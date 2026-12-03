package defpackage;

import android.webkit.WebViewRenderProcess;
import java.lang.ref.WeakReference;
import java.lang.reflect.InvocationHandler;
import java.util.WeakHashMap;
import java.util.concurrent.Callable;
import org.chromium.support_lib_boundary.WebViewRendererBoundaryInterface;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public class w63 extends r63 {
    public static final WeakHashMap c = new WeakHashMap();
    public WebViewRendererBoundaryInterface a;
    public WeakReference b;

    public w63(WebViewRenderProcess webViewRenderProcess) {
        this.b = new WeakReference(webViewRenderProcess);
    }

    public static /* synthetic */ Object a(WebViewRendererBoundaryInterface webViewRendererBoundaryInterface) {
        return new w63(webViewRendererBoundaryInterface);
    }

    public static w63 b(WebViewRenderProcess webViewRenderProcess) {
        WeakHashMap weakHashMap = c;
        w63 w63Var = (w63) weakHashMap.get(webViewRenderProcess);
        if (w63Var != null) {
            return w63Var;
        }
        w63 w63Var2 = new w63(webViewRenderProcess);
        weakHashMap.put(webViewRenderProcess, w63Var2);
        return w63Var2;
    }

    public static w63 c(InvocationHandler invocationHandler) {
        final WebViewRendererBoundaryInterface webViewRendererBoundaryInterface = (WebViewRendererBoundaryInterface) dn.a(WebViewRendererBoundaryInterface.class, invocationHandler);
        return (w63) webViewRendererBoundaryInterface.getOrCreatePeer(new Callable() { // from class: v63
            @Override // java.util.concurrent.Callable
            public final Object call() {
                return w63.a(webViewRendererBoundaryInterface);
            }
        });
    }

    public w63(WebViewRendererBoundaryInterface webViewRendererBoundaryInterface) {
        this.a = webViewRendererBoundaryInterface;
    }
}
