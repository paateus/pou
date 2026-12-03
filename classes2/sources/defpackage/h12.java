package defpackage;

import java.util.List;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes2.dex */
public class h12 {
    public l61 b(Class cls) {
        return new nt(cls);
    }

    public n61 c(Class cls, String str) {
        return new eo1(cls, str);
    }

    public z61 d(z61 z61Var) {
        gy2 gy2Var = (gy2) z61Var;
        return new gy2(z61Var.e(), z61Var.d(), gy2Var.k(), gy2Var.j() | 2);
    }

    public String i(ln0 ln0Var) {
        String string = ln0Var.getClass().getGenericInterfaces()[0].toString();
        return string.startsWith("kotlin.jvm.functions.") ? string.substring(21) : string;
    }

    public String j(t71 t71Var) {
        return i(t71Var);
    }

    public z61 k(m61 m61Var, List list, boolean z) {
        return new gy2(m61Var, list, z);
    }

    public o61 a(mn0 mn0Var) {
        return mn0Var;
    }

    public t61 e(dg1 dg1Var) {
        return dg1Var;
    }

    public u61 f(fg1 fg1Var) {
        return fg1Var;
    }

    public w61 g(hy1 hy1Var) {
        return hy1Var;
    }

    public x61 h(jy1 jy1Var) {
        return jy1Var;
    }
}
