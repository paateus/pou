package defpackage;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes2.dex */
public final class oz2 extends dx1 implements y61 {
    public static final oz2 c = new oz2();

    public oz2() {
        super(co.F(lz2.b));
    }

    @Override // defpackage.f
    public /* bridge */ /* synthetic */ int e(Object obj) {
        return v(((mz2) obj).x());
    }

    @Override // defpackage.f
    public /* bridge */ /* synthetic */ Object k(Object obj) {
        return y(((mz2) obj).x());
    }

    @Override // defpackage.dx1
    public /* bridge */ /* synthetic */ Object r() {
        return mz2.a(w());
    }

    @Override // defpackage.dx1
    public /* bridge */ /* synthetic */ void u(yx yxVar, Object obj, int i) {
        z(yxVar, ((mz2) obj).x(), i);
    }

    public int v(long[] jArr) {
        jArr.getClass();
        return mz2.q(jArr);
    }

    public long[] w() {
        return mz2.d(0);
    }

    @Override // defpackage.pv, defpackage.f
    /* renamed from: x, reason: merged with bridge method [inline-methods] */
    public void h(xx xxVar, int i, nz2 nz2Var, boolean z) {
        xxVar.getClass();
        nz2Var.getClass();
        nz2Var.e(lz2.c(xxVar.l(getDescriptor(), i).w()));
    }

    public nz2 y(long[] jArr) {
        jArr.getClass();
        return new nz2(jArr, null);
    }

    public void z(yx yxVar, long[] jArr, int i) {
        yxVar.getClass();
        jArr.getClass();
        for (int i2 = 0; i2 < i; i2++) {
            yxVar.y(getDescriptor(), i2).A(mz2.k(jArr, i2));
        }
    }
}
