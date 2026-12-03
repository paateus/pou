package defpackage;

import defpackage.t10;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes2.dex */
public abstract /* synthetic */ class bo {
    public static final o50 a(o20 o20Var, a20 a20Var, s20 s20Var, bn0 bn0Var) {
        a20 a20VarH = e20.h(o20Var, a20Var);
        p50 h81Var = s20Var.f() ? new h81(a20VarH, bn0Var) : new p50(a20VarH, true);
        h81Var.W0(s20Var, h81Var, bn0Var);
        return h81Var;
    }

    public static /* synthetic */ o50 b(o20 o20Var, a20 a20Var, s20 s20Var, bn0 bn0Var, int i, Object obj) {
        if ((i & 1) != 0) {
            a20Var = sb0.a;
        }
        if ((i & 2) != 0) {
            s20Var = s20.a;
        }
        return zn.a(o20Var, a20Var, s20Var, bn0Var);
    }

    public static final b21 c(o20 o20Var, a20 a20Var, s20 s20Var, bn0 bn0Var) {
        a20 a20VarH = e20.h(o20Var, a20Var);
        qp2 j81Var = s20Var.f() ? new j81(a20VarH, bn0Var) : new qp2(a20VarH, true);
        j81Var.W0(s20Var, j81Var, bn0Var);
        return j81Var;
    }

    public static /* synthetic */ b21 d(o20 o20Var, a20 a20Var, s20 s20Var, bn0 bn0Var, int i, Object obj) {
        if ((i & 1) != 0) {
            a20Var = sb0.a;
        }
        if ((i & 2) != 0) {
            s20Var = s20.a;
        }
        return zn.c(o20Var, a20Var, s20Var, bn0Var);
    }

    public static final Object e(a20 a20Var, bn0 bn0Var, r10 r10Var) {
        Object objY0;
        a20 context = r10Var.getContext();
        a20 a20VarG = e20.g(context, a20Var);
        j21.f(a20VarG);
        if (a20VarG == context) {
            a72 a72Var = new a72(a20VarG, r10Var);
            objY0 = g03.d(a72Var, a72Var, bn0Var);
        } else {
            t10.b bVar = t10.Qo;
            if (vz0.a(a20VarG.get(bVar), context.get(bVar))) {
                f03 f03Var = new f03(a20VarG, r10Var);
                a20 context2 = f03Var.getContext();
                Object objF = lv2.f(context2, null);
                try {
                    Object objD = g03.d(f03Var, f03Var, bn0Var);
                    lv2.d(context2, objF);
                    objY0 = objD;
                } catch (Throwable th) {
                    lv2.d(context2, objF);
                    throw th;
                }
            } else {
                w60 w60Var = new w60(a20VarG, r10Var);
                cq.c(bn0Var, w60Var, w60Var);
                objY0 = w60Var.Y0();
            }
        }
        if (objY0 == xz0.f()) {
            t40.c(r10Var);
        }
        return objY0;
    }
}
