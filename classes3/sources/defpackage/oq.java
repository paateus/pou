package defpackage;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes3.dex */
public class oq extends wx0 {
    public h2 l;

    public oq(fn1 fn1Var, h2 h2Var) {
        super(fn1Var, n23.t("icons/shops/car_engine.png"), ((j60) fn1Var).a.getString(xz1.O));
        this.l = h2Var;
    }

    @Override // defpackage.l60
    public void c(float f, float f2) {
        this.b.m.d(ap2.B);
        g33 g33Var = this.d;
        g33Var.I(new nq(this.b, this.c, g33Var, this.a, this.l));
    }
}
