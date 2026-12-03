package defpackage;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes2.dex */
public final class uz2 extends dx1 implements y61 {
    public static final uz2 c = new uz2();

    public uz2() {
        super(co.G(rz2.b));
    }

    @Override // defpackage.f
    public /* bridge */ /* synthetic */ int e(Object obj) {
        return v(((sz2) obj).x());
    }

    @Override // defpackage.f
    public /* bridge */ /* synthetic */ Object k(Object obj) {
        return y(((sz2) obj).x());
    }

    @Override // defpackage.dx1
    public /* bridge */ /* synthetic */ Object r() {
        return sz2.a(w());
    }

    @Override // defpackage.dx1
    public /* bridge */ /* synthetic */ void u(yx yxVar, Object obj, int i) {
        z(yxVar, ((sz2) obj).x(), i);
    }

    public int v(short[] sArr) {
        sArr.getClass();
        return sz2.q(sArr);
    }

    public short[] w() {
        return sz2.d(0);
    }

    @Override // defpackage.pv, defpackage.f
    /* renamed from: x, reason: merged with bridge method [inline-methods] */
    public void h(xx xxVar, int i, tz2 tz2Var, boolean z) {
        xxVar.getClass();
        tz2Var.getClass();
        tz2Var.e(rz2.c(xxVar.l(getDescriptor(), i).E()));
    }

    public tz2 y(short[] sArr) {
        sArr.getClass();
        return new tz2(sArr, null);
    }

    public void z(yx yxVar, short[] sArr, int i) {
        yxVar.getClass();
        sArr.getClass();
        for (int i2 = 0; i2 < i; i2++) {
            yxVar.y(getDescriptor(), i2).h(sz2.k(sArr, i2));
        }
    }
}
