package defpackage;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes2.dex */
public abstract class hy {
    public static final ot2 a = new ot2("CLOSED");

    public static final iy b(iy iyVar) {
        while (true) {
            Object objG = iyVar.g();
            if (objG == a) {
                return iyVar;
            }
            iy iyVar2 = (iy) objG;
            if (iyVar2 != null) {
                iyVar = iyVar2;
            } else if (iyVar.m()) {
                return iyVar;
            }
        }
    }

    public static final Object c(v72 v72Var, long j, bn0 bn0Var) {
        while (true) {
            if (v72Var.c >= j && !v72Var.k()) {
                return w72.a(v72Var);
            }
            Object objG = v72Var.g();
            if (objG == a) {
                return w72.a(a);
            }
            v72 v72Var2 = (v72) ((iy) objG);
            if (v72Var2 == null) {
                v72Var2 = (v72) bn0Var.invoke(Long.valueOf(v72Var.c + 1), v72Var);
                if (v72Var.o(v72Var2)) {
                    if (v72Var.k()) {
                        v72Var.n();
                    }
                }
            }
            v72Var = v72Var2;
        }
    }
}
