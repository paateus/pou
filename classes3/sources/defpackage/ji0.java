package defpackage;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes3.dex */
public class ji0 extends wx0 {
    public int l;
    public int m;

    public ji0(fn1 fn1Var, int i, int i2) {
        super(fn1Var, hi0.l(i, ((j60) fn1Var).c), ((j60) fn1Var).a.b2(hi0.m(i)));
        this.l = i;
        this.m = i2;
        this.k.k += hi0.n(i) * this.e;
        this.k.l += hi0.o(i) * this.e;
    }

    @Override // defpackage.l60
    public void c(float f, float f2) {
        this.b.m.d(ap2.B);
        zn1 zn1Var = this.d;
        zn1Var.I(new ii0(this.b, this.c, zn1Var, this.a, this.l, this.m));
    }
}
