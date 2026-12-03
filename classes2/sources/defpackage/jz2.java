package defpackage;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes2.dex */
public final class jz2 extends dx1 implements y61 {
    public static final jz2 c = new jz2();

    public jz2() {
        super(co.E(gz2.b));
    }

    @Override // defpackage.f
    public /* bridge */ /* synthetic */ int e(Object obj) {
        return v(((hz2) obj).x());
    }

    @Override // defpackage.f
    public /* bridge */ /* synthetic */ Object k(Object obj) {
        return y(((hz2) obj).x());
    }

    @Override // defpackage.dx1
    public /* bridge */ /* synthetic */ Object r() {
        return hz2.a(w());
    }

    @Override // defpackage.dx1
    public /* bridge */ /* synthetic */ void u(yx yxVar, Object obj, int i) {
        z(yxVar, ((hz2) obj).x(), i);
    }

    public int v(int[] iArr) {
        iArr.getClass();
        return hz2.q(iArr);
    }

    public int[] w() {
        return hz2.d(0);
    }

    @Override // defpackage.pv, defpackage.f
    /* renamed from: x, reason: merged with bridge method [inline-methods] */
    public void h(xx xxVar, int i, iz2 iz2Var, boolean z) {
        xxVar.getClass();
        iz2Var.getClass();
        iz2Var.e(gz2.c(xxVar.l(getDescriptor(), i).m()));
    }

    public iz2 y(int[] iArr) {
        iArr.getClass();
        return new iz2(iArr, null);
    }

    public void z(yx yxVar, int[] iArr, int i) {
        yxVar.getClass();
        iArr.getClass();
        for (int i2 = 0; i2 < i; i2++) {
            yxVar.y(getDescriptor(), i2).w(hz2.k(iArr, i2));
        }
    }
}
