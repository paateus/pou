package defpackage;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes2.dex */
public final class ew2 extends a72 implements Runnable {
    public final long e;

    public ew2(long j, r10 r10Var) {
        super(r10Var.getContext(), r10Var);
        this.e = j;
    }

    @Override // java.lang.Runnable
    public void run() {
        I(fw2.a(this.e, t50.c(getContext()), this));
    }

    @Override // defpackage.g, defpackage.o21
    public String w0() {
        return super.w0() + "(timeMillis=" + this.e + ')';
    }
}
