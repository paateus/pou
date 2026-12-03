package defpackage;

import defpackage.l32;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes2.dex */
public abstract class ix {
    public static final Object a(Object obj, r10 r10Var) {
        if (!(obj instanceof gx)) {
            return l32.b(obj);
        }
        l32.a aVar = l32.b;
        return l32.b(n32.a(((gx) obj).a));
    }

    public static final Object b(Object obj) {
        Throwable thE = l32.e(obj);
        return thE == null ? obj : new gx(thE, false, 2, null);
    }

    public static final Object c(Object obj, xp xpVar) {
        Throwable thE = l32.e(obj);
        return thE == null ? obj : new gx(thE, false, 2, null);
    }
}
