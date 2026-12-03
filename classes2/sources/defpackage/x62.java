package defpackage;

import java.util.concurrent.Executor;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes2.dex */
public abstract class x62 extends dd0 {
    public final int d;
    public final int e;
    public final long f;
    public final String g;
    public n20 h = O();

    public x62(int i, int i2, long j, String str) {
        this.d = i;
        this.e = i2;
        this.f = j;
        this.g = str;
    }

    public final n20 O() {
        return new n20(this.d, this.e, this.f, this.g);
    }

    @Override // defpackage.h20
    public void j(a20 a20Var, Runnable runnable) {
        n20.g(this.h, runnable, false, false, 6, null);
    }

    public final void j0(Runnable runnable, boolean z, boolean z2) {
        this.h.f(runnable, z, z2);
    }

    @Override // defpackage.h20
    public void m(a20 a20Var, Runnable runnable) {
        n20.g(this.h, runnable, false, true, 2, null);
    }

    @Override // defpackage.dd0
    public Executor u() {
        return this.h;
    }
}
