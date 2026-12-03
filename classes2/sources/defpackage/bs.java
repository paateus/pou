package defpackage;

import java.util.concurrent.CancellationException;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes2.dex */
public abstract class bs extends g implements zr {
    public final zr d;

    public bs(a20 a20Var, zr zrVar, boolean z, boolean z2) {
        super(a20Var, z, z2);
        this.d = zrVar;
    }

    @Override // defpackage.o21
    public void K(Throwable th) {
        CancellationException cancellationExceptionM0 = o21.M0(this, th, null, 1, null);
        this.d.c(cancellationExceptionM0);
        I(cancellationExceptionM0);
    }

    public final zr X0() {
        return this.d;
    }

    @Override // defpackage.o21, defpackage.b21, defpackage.z02
    public final void c(CancellationException cancellationException) {
        if (isCancelled()) {
            return;
        }
        if (cancellationException == null) {
            cancellationException = new c21(P(), null, this);
        }
        K(cancellationException);
    }

    @Override // defpackage.m82
    public void d(nm0 nm0Var) {
        this.d.d(nm0Var);
    }

    @Override // defpackage.z02
    public c82 h() {
        return this.d.h();
    }

    @Override // defpackage.z02
    public is iterator() {
        return this.d.iterator();
    }

    @Override // defpackage.z02
    public Object j(r10 r10Var) {
        Object objJ = this.d.j(r10Var);
        xz0.f();
        return objJ;
    }

    @Override // defpackage.m82
    public Object k(Object obj, r10 r10Var) {
        return this.d.k(obj, r10Var);
    }

    @Override // defpackage.z02
    public Object m() {
        return this.d.m();
    }

    @Override // defpackage.z02
    public Object o(r10 r10Var) {
        return this.d.o(r10Var);
    }

    @Override // defpackage.m82
    public boolean r(Throwable th) {
        return this.d.r(th);
    }

    @Override // defpackage.m82
    public Object u(Object obj) {
        return this.d.u(obj);
    }

    @Override // defpackage.m82
    public boolean w() {
        return this.d.w();
    }
}
