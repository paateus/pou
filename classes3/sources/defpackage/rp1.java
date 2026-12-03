package defpackage;

import me.pou.app.App;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes3.dex */
public class rp1 extends m2 {
    public hq1 U;

    public rp1(App app, zp2 zp2Var, g33 g33Var, j60 j60Var, pp1 pp1Var, hq1 hq1Var) {
        super(app, zp2Var, g33Var, j60Var, hq1Var.a, pp1Var);
        this.U = hq1Var;
    }

    @Override // defpackage.m2
    public String F() {
        return ((op1) this.F.a).p();
    }

    @Override // defpackage.m2
    public void P(boolean z) {
        up1 up1VarC = this.U.c.C();
        pp1 pp1Var = up1VarC.d;
        j2 j2Var = this.F;
        if (pp1Var != j2Var) {
            up1VarC.d = (pp1) j2Var;
            ((j60) this).b.c = true;
        }
        if (this.U.a()) {
            this.U.b.a();
        }
        super.P(z);
    }

    @Override // defpackage.m2
    public void S() {
        this.U.e.i((pp1) this.F);
    }

    public void i() {
        hq1 hq1Var = this.U;
        hq1Var.e.i(hq1Var.c.C().d);
        super/*j60*/.i();
    }
}
