package defpackage;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes2.dex */
public abstract class cx {
    public static final ax a(b21 b21Var) {
        return new bx(b21Var);
    }

    public static final ax b(Object obj) {
        bx bxVar = new bx(null);
        bxVar.L(obj);
        return bxVar;
    }

    public static /* synthetic */ ax c(b21 b21Var, int i, Object obj) {
        if ((i & 1) != 0) {
            b21Var = null;
        }
        return a(b21Var);
    }

    public static final boolean d(ax axVar, Object obj) {
        Throwable thE = l32.e(obj);
        return thE == null ? axVar.L(obj) : axVar.A(thE);
    }
}
