package defpackage;

import java.util.Iterator;
import java.util.Map;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes2.dex */
public abstract class hx1 {
    public static final Map a = dc1.l(xx2.a(g12.b(String.class), co.C(jr2.a)), xx2.a(g12.b(Character.TYPE), co.v(us.a)), xx2.a(g12.b(char[].class), co.d()), xx2.a(g12.b(Double.TYPE), co.w(g80.a)), xx2.a(g12.b(double[].class), co.e()), xx2.a(g12.b(Float.TYPE), co.y(eh0.a)), xx2.a(g12.b(float[].class), co.f()), xx2.a(g12.b(Long.TYPE), co.A(ab1.a)), xx2.a(g12.b(long[].class), co.i()), xx2.a(g12.b(lz2.class), co.F(lz2.b)), xx2.a(g12.b(mz2.class), co.q()), xx2.a(g12.b(Integer.TYPE), co.z(mz0.a)), xx2.a(g12.b(int[].class), co.g()), xx2.a(g12.b(gz2.class), co.E(gz2.b)), xx2.a(g12.b(hz2.class), co.p()), xx2.a(g12.b(Short.TYPE), co.B(sl2.a)), xx2.a(g12.b(short[].class), co.m()), xx2.a(g12.b(rz2.class), co.G(rz2.b)), xx2.a(g12.b(sz2.class), co.r()), xx2.a(g12.b(Byte.TYPE), co.u(po.a)), xx2.a(g12.b(byte[].class), co.c()), xx2.a(g12.b(xy2.class), co.D(xy2.b)), xx2.a(g12.b(yy2.class), co.o()), xx2.a(g12.b(Boolean.TYPE), co.t(zm.a)), xx2.a(g12.b(boolean[].class), co.b()), xx2.a(g12.b(j03.class), co.H(j03.a)), xx2.a(g12.b(s80.class), co.x(s80.b)));

    public static final y82 a(String str, ex1 ex1Var) {
        str.getClass();
        ex1Var.getClass();
        d(str);
        return new gx1(str, ex1Var);
    }

    public static final y61 b(l61 l61Var) {
        l61Var.getClass();
        return (y61) a.get(l61Var);
    }

    public static final String c(String str) {
        if (str.length() <= 0) {
            return str;
        }
        StringBuilder sb = new StringBuilder();
        char cCharAt = str.charAt(0);
        sb.append((Object) (Character.isLowerCase(cCharAt) ? ys.e(cCharAt) : String.valueOf(cCharAt)));
        sb.append(str.substring(1));
        return sb.toString();
    }

    public static final void d(String str) {
        Iterator it = a.keySet().iterator();
        while (it.hasNext()) {
            String strC = ((l61) it.next()).c();
            strC.getClass();
            String strC2 = c(strC);
            if (as2.z(str, "kotlin." + strC2, true) || as2.z(str, strC2, true)) {
                kn.a(tr2.j("\n                The name of serial descriptor should uniquely identify associated serializer.\n                For serial name " + str + " there already exist " + c(strC2) + "Serializer.\n                Please refer to SerialDescriptor documentation for additional information.\n            "));
                return;
            }
        }
    }
}
