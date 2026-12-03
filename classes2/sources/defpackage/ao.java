package defpackage;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes2.dex */
public abstract /* synthetic */ class ao {
    /* JADX WARN: Removed duplicated region for block: B:16:0x0036  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Object a(a20 a20Var, bn0 bn0Var) {
        qc0 qc0VarA;
        a20 a20VarH;
        Thread threadCurrentThread = Thread.currentThread();
        t10 t10Var = (t10) a20Var.get(t10.Qo);
        if (t10Var == null) {
            qc0VarA = mv2.a.b();
            a20VarH = e20.h(qp0.a, a20Var.plus(qc0VarA));
        } else {
            qc0 qc0Var = t10Var instanceof qc0 ? (qc0) t10Var : null;
            if (qc0Var == null) {
                qc0VarA = mv2.a.a();
                a20VarH = e20.h(qp0.a, a20Var);
            } else {
                qc0 qc0Var2 = qc0Var.I0() ? qc0Var : null;
                if (qc0Var2 != null) {
                    qc0VarA = qc0Var2;
                }
                a20VarH = e20.h(qp0.a, a20Var);
            }
        }
        dm dmVar = new dm(a20VarH, threadCurrentThread, qc0VarA);
        dmVar.W0(s20.a, dmVar, bn0Var);
        return dmVar.X0();
    }

    public static /* synthetic */ Object b(a20 a20Var, bn0 bn0Var, int i, Object obj) {
        if ((i & 1) != 0) {
            a20Var = sb0.a;
        }
        return zn.e(a20Var, bn0Var);
    }
}
