package defpackage;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes3.dex */
public class r72 extends q71 {
    public a23 p;
    public boolean q;

    public r72(fn1 fn1Var, a23 a23Var, boolean z) {
        super(fn1Var, 440, 100, ((j60) fn1Var).a.getString(xz1.n5), n23.t("dialog/search.png"), true);
        this.p = a23Var;
        this.q = z;
    }

    @Override // defpackage.l60
    public void c(float f, float f2) {
        this.b.m.d(ap2.B);
        g33 g33Var = this.d;
        g33Var.I(new q72(this.b, this.c, g33Var, this.a, this.p, this.q));
    }
}
