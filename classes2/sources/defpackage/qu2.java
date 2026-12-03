package defpackage;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes2.dex */
public final class qu2 extends nu2 {
    public final Runnable c;

    public qu2(Runnable runnable, long j, boolean z) {
        super(j, z);
        this.c = runnable;
    }

    @Override // java.lang.Runnable
    public void run() {
        this.c.run();
    }

    public String toString() {
        return "Task[" + u40.a(this.c) + '@' + u40.b(this.c) + ", " + this.a + ", " + wu2.c(this.b) + ']';
    }
}
