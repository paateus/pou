package defpackage;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes2.dex */
public final class ti1 extends h20 implements s50 {
    public final /* synthetic */ s50 c;
    public final h20 d;
    public final String e;

    /* JADX WARN: Multi-variable type inference failed */
    public ti1(h20 h20Var, String str) {
        s50 s50Var = h20Var instanceof s50 ? (s50) h20Var : null;
        this.c = s50Var == null ? f50.a() : s50Var;
        this.d = h20Var;
        this.e = str;
    }

    @Override // defpackage.s50
    public h70 d(long j, Runnable runnable, a20 a20Var) {
        return this.c.d(j, runnable, a20Var);
    }

    @Override // defpackage.s50
    public void h(long j, xp xpVar) {
        this.c.h(j, xpVar);
    }

    @Override // defpackage.h20
    public void j(a20 a20Var, Runnable runnable) {
        this.d.j(a20Var, runnable);
    }

    @Override // defpackage.h20
    public void m(a20 a20Var, Runnable runnable) {
        this.d.m(a20Var, runnable);
    }

    @Override // defpackage.h20
    public boolean n(a20 a20Var) {
        return this.d.n(a20Var);
    }

    @Override // defpackage.h20
    public String toString() {
        return this.e;
    }
}
