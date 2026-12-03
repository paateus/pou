package defpackage;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes3.dex */
public class qi0 extends q71 {
    public int p;

    public qi0(fn1 fn1Var, int i) {
        super(fn1Var, 440, 100, ((j60) fn1Var).a.b2("flower") + " " + (i + 1), null, true);
        this.p = i;
    }

    @Override // defpackage.l60
    public void c(float f, float f2) {
        this.b.m.d(ap2.B);
        zn1 zn1Var = this.d;
        zn1Var.I(new pi0(this.b, this.c, zn1Var, this.a, this.p));
    }
}
