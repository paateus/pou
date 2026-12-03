package defpackage;

import defpackage.l32;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes2.dex */
public abstract class fp {
    public static final boolean a;

    static {
        Object objB;
        try {
            l32.a aVar = l32.b;
            objB = l32.b(Class.forName("java.lang.ClassValue"));
        } catch (Throwable th) {
            l32.a aVar2 = l32.b;
            objB = l32.b(n32.a(th));
        }
        if (l32.h(objB)) {
            objB = Boolean.TRUE;
        }
        Object objB2 = l32.b(objB);
        Boolean bool = Boolean.FALSE;
        if (l32.g(objB2)) {
            objB2 = bool;
        }
        a = ((Boolean) objB2).booleanValue();
    }

    public static final q92 a(nm0 nm0Var) {
        nm0Var.getClass();
        return a ? new qt(nm0Var) : new ey(nm0Var);
    }

    public static final qo1 b(bn0 bn0Var) {
        bn0Var.getClass();
        return a ? new st(bn0Var) : new fy(bn0Var);
    }
}
