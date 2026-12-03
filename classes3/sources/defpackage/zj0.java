package defpackage;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes3.dex */
public abstract class zj0 implements jm2 {
    public final jm2 a;

    public zj0(jm2 jm2Var) {
        jm2Var.getClass();
        this.a = jm2Var;
    }

    @Override // defpackage.jm2, java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        this.a.close();
    }

    @Override // defpackage.jm2, java.io.Flushable
    public void flush() {
        this.a.flush();
    }

    @Override // defpackage.jm2
    public void m0(pn pnVar, long j) {
        pnVar.getClass();
        this.a.m0(pnVar, j);
    }

    @Override // defpackage.jm2
    public cw2 timeout() {
        return this.a.timeout();
    }

    public String toString() {
        return getClass().getSimpleName() + '(' + this.a + ')';
    }
}
