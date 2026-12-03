package defpackage;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes3.dex */
public abstract class ak0 implements cp2 {
    private final cp2 delegate;

    public ak0(cp2 cp2Var) {
        cp2Var.getClass();
        this.delegate = cp2Var;
    }

    /* renamed from: -deprecated_delegate, reason: not valid java name */
    public final cp2 m0deprecated_delegate() {
        return this.delegate;
    }

    @Override // defpackage.cp2, java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        this.delegate.close();
    }

    public final cp2 delegate() {
        return this.delegate;
    }

    @Override // defpackage.cp2
    public long read(pn pnVar, long j) {
        pnVar.getClass();
        return this.delegate.read(pnVar, j);
    }

    @Override // defpackage.cp2
    public cw2 timeout() {
        return this.delegate.timeout();
    }

    public String toString() {
        return getClass().getSimpleName() + '(' + this.delegate + ')';
    }
}
