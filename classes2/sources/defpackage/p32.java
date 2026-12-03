package defpackage;

import defpackage.l32;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes2.dex */
public final class p32 extends m21 {
    public final r10 e;

    public p32(r10 r10Var) {
        this.e = r10Var;
    }

    @Override // defpackage.m21
    public boolean v() {
        return false;
    }

    @Override // defpackage.m21
    public void w(Throwable th) {
        r10 r10Var = this.e;
        l32.a aVar = l32.b;
        r10Var.resumeWith(l32.b(j03.a));
    }
}
