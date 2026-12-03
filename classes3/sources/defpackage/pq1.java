package defpackage;

import me.pou.app.App;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes3.dex */
public class pq1 extends m2 {
    public hq1 U;

    public pq1(App app, zp2 zp2Var, g33 g33Var, j60 j60Var, nq1 nq1Var, hq1 hq1Var) {
        super(app, zp2Var, g33Var, j60Var, hq1Var.a, nq1Var);
        this.U = hq1Var;
    }

    @Override // defpackage.m2
    public String F() {
        return ((mq1) this.F.a).p();
    }

    @Override // defpackage.m2
    public void P(boolean z) {
        sq1 sq1VarF = this.U.c.F();
        nq1 nq1Var = sq1VarF.d;
        j2 j2Var = this.F;
        if (nq1Var != j2Var) {
            sq1VarF.d = (nq1) j2Var;
            ((j60) this).b.c = true;
        }
        if (this.U.a()) {
            this.U.b.a();
        }
        super.P(z);
    }

    @Override // defpackage.m2
    public void S() {
        this.U.e.m((nq1) this.F);
    }

    public void i() {
        hq1 hq1Var = this.U;
        hq1Var.e.m(hq1Var.c.F().d);
        super/*j60*/.i();
    }
}
