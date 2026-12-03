package defpackage;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes2.dex */
public abstract class vm1 {
    public static final void a(nm0 nm0Var, Object obj, a20 a20Var) {
        d03 d03VarB = b(nm0Var, obj, null);
        if (d03VarB != null) {
            l20.a(a20Var, d03VarB);
        }
    }

    public static final d03 b(nm0 nm0Var, Object obj, d03 d03Var) {
        try {
            nm0Var.invoke(obj);
            return d03Var;
        } catch (Throwable th) {
            if (d03Var != null && d03Var.getCause() != th) {
                xc0.a(d03Var, th);
                return d03Var;
            }
            return new d03("Exception in undelivered element handler for " + obj, th);
        }
    }

    public static /* synthetic */ d03 c(nm0 nm0Var, Object obj, d03 d03Var, int i, Object obj2) {
        if ((i & 2) != 0) {
            d03Var = null;
        }
        return b(nm0Var, obj, d03Var);
    }
}
