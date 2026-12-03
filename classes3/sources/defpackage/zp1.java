package defpackage;

import me.pou.app.App;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes3.dex */
public class zp1 extends m2 {
    public hq1 U;

    public zp1(App app, zp2 zp2Var, g33 g33Var, j60 j60Var, xp1 xp1Var, hq1 hq1Var) {
        super(app, zp2Var, g33Var, j60Var, hq1Var.a, xp1Var);
        this.U = hq1Var;
    }

    @Override // defpackage.m2
    public String F() {
        return ((wp1) this.F.a).p();
    }

    @Override // defpackage.m2
    public void P(boolean z) {
        cq1 cq1VarD = this.U.c.D();
        xp1 xp1Var = cq1VarD.d;
        j2 j2Var = this.F;
        if (xp1Var != j2Var) {
            cq1VarD.d = (xp1) j2Var;
            ((j60) this).b.c = true;
        }
        if (this.U.a()) {
            this.U.b.a();
        }
        super.P(z);
    }

    @Override // defpackage.m2
    public void S() {
        this.U.e.k((xp1) this.F);
    }

    public void i() {
        hq1 hq1Var = this.U;
        hq1Var.e.k(hq1Var.c.D().d);
        super/*j60*/.i();
    }
}
