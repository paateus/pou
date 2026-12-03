package defpackage;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes2.dex */
public final class t60 extends Exception {
    public final Throwable a;

    public t60(Throwable th, h20 h20Var, a20 a20Var) {
        super("Coroutine dispatcher " + h20Var + " threw an exception, context = " + a20Var, th);
        this.a = th;
    }

    @Override // java.lang.Throwable
    public Throwable getCause() {
        return this.a;
    }
}
