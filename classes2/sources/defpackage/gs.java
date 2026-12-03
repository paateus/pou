package defpackage;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes2.dex */
public final class gs extends fs {
    public /* synthetic */ gs(mh0 mh0Var, a20 a20Var, int i, qn qnVar, int i2, d50 d50Var) {
        this(mh0Var, (i2 & 2) != 0 ? sb0.a : a20Var, (i2 & 4) != 0 ? -3 : i, (i2 & 8) != 0 ? qn.a : qnVar);
    }

    @Override // defpackage.cs
    public cs i(a20 a20Var, int i, qn qnVar) {
        return new gs(this.d, a20Var, i, qnVar);
    }

    @Override // defpackage.cs
    public mh0 j() {
        return this.d;
    }

    @Override // defpackage.fs
    public Object q(nh0 nh0Var, r10 r10Var) {
        Object objCollect = this.d.collect(nh0Var, r10Var);
        return objCollect == xz0.f() ? objCollect : j03.a;
    }

    public gs(mh0 mh0Var, a20 a20Var, int i, qn qnVar) {
        super(mh0Var, a20Var, i, qnVar);
    }
}
