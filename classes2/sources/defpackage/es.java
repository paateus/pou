package defpackage;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes2.dex */
public abstract class es {
    public static final Object b(a20 a20Var, Object obj, Object obj2, bn0 bn0Var, r10 r10Var) {
        Object objF = lv2.f(a20Var, obj2);
        try {
            np2 np2Var = new np2(r10Var, a20Var);
            Object objD = !(bn0Var instanceof ok) ? wz0.d(bn0Var, obj, np2Var) : ((bn0) ey2.c(bn0Var, 2)).invoke(obj, np2Var);
            lv2.d(a20Var, objF);
            if (objD == xz0.f()) {
                t40.c(r10Var);
            }
            return objD;
        } catch (Throwable th) {
            lv2.d(a20Var, objF);
            throw th;
        }
    }

    public static /* synthetic */ Object c(a20 a20Var, Object obj, Object obj2, bn0 bn0Var, r10 r10Var, int i, Object obj3) {
        if ((i & 4) != 0) {
            obj2 = lv2.e(a20Var);
        }
        return b(a20Var, obj, obj2, bn0Var, r10Var);
    }

    public static final nh0 d(nh0 nh0Var, a20 a20Var) {
        return ((nh0Var instanceof n82) || (nh0Var instanceof tk1)) ? nh0Var : new e03(nh0Var, a20Var);
    }
}
