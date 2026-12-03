package defpackage;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes2.dex */
public final class q32 implements Runnable {
    public final h20 a;
    public final xp b;

    public q32(h20 h20Var, xp xpVar) {
        this.a = h20Var;
        this.b = xpVar;
    }

    @Override // java.lang.Runnable
    public void run() {
        this.b.n(this.a, j03.a);
    }
}
