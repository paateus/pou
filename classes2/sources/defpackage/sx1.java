package defpackage;

import defpackage.m82;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes2.dex */
public final class sx1 extends bs implements tx1 {
    public sx1(a20 a20Var, zr zrVar) {
        super(a20Var, zrVar, true, true);
    }

    @Override // defpackage.g
    public void U0(Throwable th, boolean z) {
        if (X0().r(th) || z) {
            return;
        }
        l20.a(getContext(), th);
    }

    @Override // defpackage.g
    /* renamed from: Y0, reason: merged with bridge method [inline-methods] */
    public void V0(j03 j03Var) {
        m82.a.a(X0(), null, 1, null);
    }

    @Override // defpackage.g, defpackage.o21, defpackage.b21
    public boolean isActive() {
        return super.isActive();
    }
}
