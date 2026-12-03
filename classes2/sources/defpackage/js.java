package defpackage;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes2.dex */
public abstract class js {
    public static final zr a(int i, qn qnVar, nm0 nm0Var) {
        if (i == -2) {
            return qnVar == qn.a ? new un(zr.Po.a(), nm0Var) : new py(1, qnVar, nm0Var);
        }
        if (i != -1) {
            return i != 0 ? i != Integer.MAX_VALUE ? qnVar == qn.a ? new un(i, nm0Var) : new py(i, qnVar, nm0Var) : new un(Integer.MAX_VALUE, nm0Var) : qnVar == qn.a ? new un(0, nm0Var) : new py(1, qnVar, nm0Var);
        }
        if (qnVar == qn.a) {
            return new py(1, qn.b, nm0Var);
        }
        kn.a("CONFLATED capacity cannot be used with non-default onBufferOverflow");
        return null;
    }

    public static /* synthetic */ zr b(int i, qn qnVar, nm0 nm0Var, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            i = 0;
        }
        if ((i2 & 2) != 0) {
            qnVar = qn.a;
        }
        if ((i2 & 4) != 0) {
            nm0Var = null;
        }
        return a(i, qnVar, nm0Var);
    }
}
