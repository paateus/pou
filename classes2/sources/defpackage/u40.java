package defpackage;

import defpackage.l32;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes2.dex */
public abstract class u40 {
    public static final String a(Object obj) {
        return obj.getClass().getSimpleName();
    }

    public static final String b(Object obj) {
        return Integer.toHexString(System.identityHashCode(obj));
    }

    public static final String c(r10 r10Var) {
        Object objB;
        if (r10Var instanceof u60) {
            return ((u60) r10Var).toString();
        }
        try {
            l32.a aVar = l32.b;
            objB = l32.b(r10Var + '@' + b(r10Var));
        } catch (Throwable th) {
            l32.a aVar2 = l32.b;
            objB = l32.b(n32.a(th));
        }
        if (l32.e(objB) != null) {
            objB = r10Var.getClass().getName() + '@' + b(r10Var);
        }
        return (String) objB;
    }
}
