package defpackage;

import defpackage.a20;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes2.dex */
public abstract class t50 {
    public static final Object a(long j, r10 r10Var) {
        if (j <= 0) {
            return j03.a;
        }
        zp zpVar = new zp(wz0.c(r10Var), 1);
        zpVar.G();
        if (j < Long.MAX_VALUE) {
            c(zpVar.getContext()).h(j, zpVar);
        }
        Object objA = zpVar.A();
        if (objA == xz0.f()) {
            t40.c(r10Var);
        }
        return objA == xz0.f() ? objA : j03.a;
    }

    public static final Object b(long j, r10 r10Var) {
        Object objA = a(d(j), r10Var);
        return objA == xz0.f() ? objA : j03.a;
    }

    public static final s50 c(a20 a20Var) {
        a20.b bVar = a20Var.get(t10.Qo);
        s50 s50Var = bVar instanceof s50 ? (s50) bVar : null;
        return s50Var == null ? f50.a() : s50Var;
    }

    public static final long d(long j) {
        boolean zM = s80.M(j);
        if (zM) {
            return s80.y(s80.O(j, u80.t(999999L, w80.b)));
        }
        if (!zM) {
            return 0L;
        }
        iq3.a();
        return 0L;
    }
}
