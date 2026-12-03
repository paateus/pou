package defpackage;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes2.dex */
public final class q02 implements bq2, mh0, on0 {
    public final /* synthetic */ bq2 a;
    public final b21 b;

    public q02(bq2 bq2Var, b21 b21Var) {
        this.a = bq2Var;
        this.b = b21Var;
    }

    @Override // defpackage.on0
    public mh0 b(a20 a20Var, int i, qn qnVar) {
        return dq2.d(this, a20Var, i, qnVar);
    }

    @Override // defpackage.fk2, defpackage.mh0
    public Object collect(nh0 nh0Var, r10 r10Var) {
        return this.a.collect(nh0Var, r10Var);
    }

    @Override // defpackage.bq2
    public Object getValue() {
        return this.a.getValue();
    }
}
