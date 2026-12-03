package defpackage;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes2.dex */
public class ds extends cs {
    public final bn0 d;

    public /* synthetic */ ds(bn0 bn0Var, a20 a20Var, int i, qn qnVar, int i2, d50 d50Var) {
        this(bn0Var, (i2 & 2) != 0 ? sb0.a : a20Var, (i2 & 4) != 0 ? -2 : i, (i2 & 8) != 0 ? qn.a : qnVar);
    }

    public static /* synthetic */ Object n(ds dsVar, tx1 tx1Var, r10 r10Var) {
        Object objInvoke = dsVar.d.invoke(tx1Var, r10Var);
        return objInvoke == xz0.f() ? objInvoke : j03.a;
    }

    @Override // defpackage.cs
    public Object h(tx1 tx1Var, r10 r10Var) {
        return n(this, tx1Var, r10Var);
    }

    @Override // defpackage.cs
    public cs i(a20 a20Var, int i, qn qnVar) {
        return new ds(this.d, a20Var, i, qnVar);
    }

    @Override // defpackage.cs
    public String toString() {
        return "block[" + this.d + "] -> " + super.toString();
    }

    public ds(bn0 bn0Var, a20 a20Var, int i, qn qnVar) {
        super(a20Var, i, qnVar);
        this.d = bn0Var;
    }
}
