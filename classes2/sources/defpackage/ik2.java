package defpackage;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes2.dex */
public final class ik2 extends l0 {
    public long a = -1;
    public r10 b;

    @Override // defpackage.l0
    /* renamed from: c, reason: merged with bridge method [inline-methods] */
    public boolean a(gk2 gk2Var) {
        if (this.a >= 0) {
            return false;
        }
        this.a = gk2Var.X();
        return true;
    }

    @Override // defpackage.l0
    /* renamed from: d, reason: merged with bridge method [inline-methods] */
    public r10[] b(gk2 gk2Var) {
        long j = this.a;
        this.a = -1L;
        this.b = null;
        return gk2Var.W(j);
    }
}
