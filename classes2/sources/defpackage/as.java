package defpackage;

import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes2.dex */
public final class as extends cs {
    public static final /* synthetic */ AtomicIntegerFieldUpdater f = AtomicIntegerFieldUpdater.newUpdater(as.class, "consumed$volatile");
    private volatile /* synthetic */ int consumed$volatile;
    public final z02 d;
    public final boolean e;

    public /* synthetic */ as(z02 z02Var, boolean z, a20 a20Var, int i, qn qnVar, int i2, d50 d50Var) {
        this(z02Var, z, (i2 & 4) != 0 ? sb0.a : a20Var, (i2 & 8) != 0 ? -3 : i, (i2 & 16) != 0 ? qn.a : qnVar);
    }

    @Override // defpackage.cs, defpackage.mh0
    public Object collect(nh0 nh0Var, r10 r10Var) throws Throwable {
        if (this.b != -3) {
            Object objCollect = super.collect(nh0Var, r10Var);
            return objCollect == xz0.f() ? objCollect : j03.a;
        }
        o();
        Object objC = th0.c(nh0Var, this.d, this.e, r10Var);
        return objC == xz0.f() ? objC : j03.a;
    }

    @Override // defpackage.cs
    public String f() {
        return "channel=" + this.d;
    }

    @Override // defpackage.cs
    public Object h(tx1 tx1Var, r10 r10Var) throws Throwable {
        Object objC = th0.c(new n82(tx1Var), this.d, this.e, r10Var);
        return objC == xz0.f() ? objC : j03.a;
    }

    @Override // defpackage.cs
    public cs i(a20 a20Var, int i, qn qnVar) {
        return new as(this.d, this.e, a20Var, i, qnVar);
    }

    @Override // defpackage.cs
    public mh0 j() {
        return new as(this.d, this.e, null, 0, null, 28, null);
    }

    @Override // defpackage.cs
    public z02 m(o20 o20Var) {
        o();
        return this.b == -3 ? this.d : super.m(o20Var);
    }

    public final void o() {
        if (this.e && f.getAndSet(this, 1) == 1) {
            t72.a("ReceiveChannel.consumeAsFlow can be collected just once");
        }
    }

    public as(z02 z02Var, boolean z, a20 a20Var, int i, qn qnVar) {
        super(a20Var, i, qnVar);
        this.d = z02Var;
        this.e = z;
    }
}
