package defpackage;

import android.webkit.WebMessage;
import android.webkit.WebMessagePort;
import java.lang.reflect.InvocationHandler;
import java.lang.reflect.Proxy;
import org.chromium.support_lib_boundary.WebMessagePortBoundaryInterface;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public class m53 extends l53 {
    public WebMessagePort a;
    public WebMessagePortBoundaryInterface b;

    public m53(InvocationHandler invocationHandler) {
        this.b = (WebMessagePortBoundaryInterface) dn.a(WebMessagePortBoundaryInterface.class, invocationHandler);
    }

    public static WebMessage c(i53 i53Var) {
        return new WebMessage(i53Var.c(), d(i53Var.d()));
    }

    public static WebMessagePort[] d(l53[] l53VarArr) {
        if (l53VarArr == null) {
            return null;
        }
        int length = l53VarArr.length;
        WebMessagePort[] webMessagePortArr = new WebMessagePort[length];
        for (int i = 0; i < length; i++) {
            webMessagePortArr[i] = l53VarArr[i].a();
        }
        return webMessagePortArr;
    }

    public static l53[] g(WebMessagePort[] webMessagePortArr) {
        if (webMessagePortArr == null) {
            return null;
        }
        l53[] l53VarArr = new l53[webMessagePortArr.length];
        for (int i = 0; i < webMessagePortArr.length; i++) {
            l53VarArr[i] = new m53(webMessagePortArr[i]);
        }
        return l53VarArr;
    }

    @Override // defpackage.l53
    public WebMessagePort a() {
        return f();
    }

    @Override // defpackage.l53
    public InvocationHandler b() {
        return Proxy.getInvocationHandler(e());
    }

    public final WebMessagePortBoundaryInterface e() {
        if (this.b == null) {
            this.b = (WebMessagePortBoundaryInterface) dn.a(WebMessagePortBoundaryInterface.class, j63.c().d(this.a));
        }
        return this.b;
    }

    public final WebMessagePort f() {
        if (this.a == null) {
            this.a = j63.c().c(Proxy.getInvocationHandler(this.b));
        }
        return this.a;
    }

    public m53(WebMessagePort webMessagePort) {
        this.a = webMessagePort;
    }
}
