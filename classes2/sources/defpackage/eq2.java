package defpackage;

import defpackage.l32;
import java.util.concurrent.atomic.AtomicReference;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes2.dex */
public final class eq2 extends l0 {
    public final AtomicReference a = new AtomicReference(null);

    @Override // defpackage.l0
    /* renamed from: d, reason: merged with bridge method [inline-methods] */
    public boolean a(cq2 cq2Var) {
        if (jy.a(this.a) != null) {
            return false;
        }
        jy.b(this.a, dq2.a);
        return true;
    }

    public final Object e(r10 r10Var) {
        zp zpVar = new zp(wz0.c(r10Var), 1);
        zpVar.G();
        if (!a94.a(this.a, dq2.a, zpVar)) {
            l32.a aVar = l32.b;
            zpVar.resumeWith(l32.b(j03.a));
        }
        Object objA = zpVar.A();
        if (objA == xz0.f()) {
            t40.c(r10Var);
        }
        return objA == xz0.f() ? objA : j03.a;
    }

    @Override // defpackage.l0
    /* renamed from: f, reason: merged with bridge method [inline-methods] */
    public r10[] b(cq2 cq2Var) {
        jy.b(this.a, null);
        return k0.a;
    }

    public final void g() {
        AtomicReference atomicReference = this.a;
        while (true) {
            Object objA = jy.a(atomicReference);
            if (objA == null || objA == dq2.b) {
                return;
            }
            ot2 ot2Var = dq2.a;
            AtomicReference atomicReference2 = this.a;
            if (objA == ot2Var) {
                if (a94.a(atomicReference2, objA, dq2.b)) {
                    return;
                }
            } else if (a94.a(atomicReference2, objA, dq2.a)) {
                l32.a aVar = l32.b;
                ((zp) objA).resumeWith(l32.b(j03.a));
                return;
            }
        }
    }

    public final boolean h() {
        Object andSet = this.a.getAndSet(dq2.a);
        andSet.getClass();
        return andSet == dq2.b;
    }
}
