package defpackage;

import defpackage.l32;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes2.dex */
public final class o32 extends m21 {
    public final zp e;

    public o32(zp zpVar) {
        this.e = zpVar;
    }

    @Override // defpackage.m21
    public boolean v() {
        return false;
    }

    @Override // defpackage.m21
    public void w(Throwable th) {
        Object objJ0 = u().j0();
        boolean z = objJ0 instanceof gx;
        zp zpVar = this.e;
        if (z) {
            l32.a aVar = l32.b;
            zpVar.resumeWith(l32.b(n32.a(((gx) objJ0).a)));
        } else {
            l32.a aVar2 = l32.b;
            zpVar.resumeWith(l32.b(p21.h(objJ0)));
        }
    }
}
