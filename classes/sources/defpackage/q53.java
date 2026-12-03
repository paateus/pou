package defpackage;

import android.webkit.WebResourceError;
import java.lang.reflect.InvocationHandler;
import java.lang.reflect.Proxy;
import org.chromium.support_lib_boundary.WebResourceErrorBoundaryInterface;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public class q53 extends p53 {
    public WebResourceError a;
    public WebResourceErrorBoundaryInterface b;

    public q53(InvocationHandler invocationHandler) {
        this.b = (WebResourceErrorBoundaryInterface) dn.a(WebResourceErrorBoundaryInterface.class, invocationHandler);
    }

    @Override // defpackage.p53
    public CharSequence a() {
        return c().getDescription();
    }

    @Override // defpackage.p53
    public int b() {
        return c().getErrorCode();
    }

    public final WebResourceError c() {
        if (this.a == null) {
            this.a = j63.c().e(Proxy.getInvocationHandler(this.b));
        }
        return this.a;
    }

    public q53(WebResourceError webResourceError) {
        this.a = webResourceError;
    }
}
