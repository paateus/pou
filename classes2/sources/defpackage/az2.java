package defpackage;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes2.dex */
public final class az2 extends dx1 implements y61 {
    public static final az2 c = new az2();

    public az2() {
        super(co.D(xy2.b));
    }

    @Override // defpackage.f
    public /* bridge */ /* synthetic */ int e(Object obj) {
        return v(((yy2) obj).x());
    }

    @Override // defpackage.f
    public /* bridge */ /* synthetic */ Object k(Object obj) {
        return y(((yy2) obj).x());
    }

    @Override // defpackage.dx1
    public /* bridge */ /* synthetic */ Object r() {
        return yy2.a(w());
    }

    @Override // defpackage.dx1
    public /* bridge */ /* synthetic */ void u(yx yxVar, Object obj, int i) {
        z(yxVar, ((yy2) obj).x(), i);
    }

    public int v(byte[] bArr) {
        bArr.getClass();
        return yy2.q(bArr);
    }

    public byte[] w() {
        return yy2.d(0);
    }

    @Override // defpackage.pv, defpackage.f
    /* renamed from: x, reason: merged with bridge method [inline-methods] */
    public void h(xx xxVar, int i, zy2 zy2Var, boolean z) {
        xxVar.getClass();
        zy2Var.getClass();
        zy2Var.e(xy2.c(xxVar.l(getDescriptor(), i).A()));
    }

    public zy2 y(byte[] bArr) {
        bArr.getClass();
        return new zy2(bArr, null);
    }

    public void z(yx yxVar, byte[] bArr, int i) {
        yxVar.getClass();
        bArr.getClass();
        for (int i2 = 0; i2 < i; i2++) {
            yxVar.y(getDescriptor(), i2).k(yy2.k(bArr, i2));
        }
    }
}
