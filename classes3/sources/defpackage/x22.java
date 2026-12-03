package defpackage;

import java.net.Proxy;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes3.dex */
public final class x22 {
    public static final x22 a = new x22();

    public final String a(t22 t22Var, Proxy.Type type) {
        t22Var.getClass();
        type.getClass();
        StringBuilder sb = new StringBuilder();
        sb.append(t22Var.h());
        sb.append(' ');
        x22 x22Var = a;
        if (x22Var.b(t22Var, type)) {
            sb.append(t22Var.j());
        } else {
            sb.append(x22Var.c(t22Var.j()));
        }
        sb.append(" HTTP/1.1");
        return sb.toString();
    }

    public final boolean b(t22 t22Var, Proxy.Type type) {
        return !t22Var.g() && type == Proxy.Type.HTTP;
    }

    public final String c(ex0 ex0Var) {
        ex0Var.getClass();
        String strD = ex0Var.d();
        String strF = ex0Var.f();
        if (strF == null) {
            return strD;
        }
        return strD + '?' + ((Object) strF);
    }
}
