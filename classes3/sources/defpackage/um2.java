package defpackage;

import me.pou.app.App;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes3.dex */
public class um2 extends ol2 {
    public lm2 l;
    public ut1 m;

    public um2(fn1 fn1Var, lm2 lm2Var, ut1 ut1Var) {
        super(fn1Var, "skateboard_deck");
        this.l = lm2Var;
        this.m = ut1Var;
    }

    @Override // defpackage.l60
    public void c(float f, float f2) {
        this.b.m.d(ap2.B);
        g33 g33Var = this.d;
        App app = this.b;
        zp2 zp2Var = this.c;
        g33Var.I(new tm2(app, zp2Var, g33Var, this.a, null, null, new xm2(zp2Var.p0, this.l, this.m)));
    }
}
