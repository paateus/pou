package defpackage;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes3.dex */
public class cj0 extends wx0 {
    public aj0 l;

    public cj0(fn1 fn1Var, aj0 aj0Var) {
        super(fn1Var, n23.t("food/" + aj0Var.e() + ".png"), aj0Var.f());
        this.l = aj0Var;
    }

    @Override // defpackage.l60
    public void c(float f, float f2) {
        this.b.m.d(ap2.B);
        g33 g33Var = this.d;
        g33Var.I(new bj0(this.b, this.c, g33Var, this.a, this.l));
    }
}
