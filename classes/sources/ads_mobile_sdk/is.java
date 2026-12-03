package ads_mobile_sdk;

import java.lang.ref.WeakReference;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class is implements defpackage.u24 {
    public final WeakReference a;
    public final f0 b;

    public is(WeakReference weakReference, f0 f0Var) {
        weakReference.getClass();
        f0Var.getClass();
        this.a = weakReference;
        this.b = f0Var;
    }

    @Override // defpackage.u24
    public final Object b(long j, r10 r10Var) {
        ms msVar = (ms) this.a.get();
        if (msVar != null) {
            Object objB = msVar.b(j, r10Var);
            return objB == xz0.f() ? objB : j03.a;
        }
        this.b.a(this);
        return j03.a;
    }

    @Override // defpackage.u24
    public final Object d(long j, r10 r10Var) {
        ms msVar = (ms) this.a.get();
        if (msVar != null) {
            Object objD = msVar.d(j, r10Var);
            return objD == xz0.f() ? objD : j03.a;
        }
        this.b.a(this);
        return j03.a;
    }
}
