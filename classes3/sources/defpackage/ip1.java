package defpackage;

import me.pou.app.App;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes3.dex */
public class ip1 extends m2 {
    public hq1 U;
    public j2 V;
    public j2 W;
    public j2 X;

    public ip1(App app, zp2 zp2Var, g33 g33Var, j60 j60Var, gp1 gp1Var, hq1 hq1Var) {
        super(app, zp2Var, g33Var, j60Var, hq1Var.a, gp1Var);
        this.U = hq1Var;
    }

    @Override // defpackage.m2
    public String F() {
        return ((fp1) this.F.a).p();
    }

    @Override // defpackage.m2
    public void P(boolean z) {
        hq1 hq1Var = this.U;
        if (hq1Var.d) {
            fq1 fq1Var = hq1Var.c;
            fq1Var.o(((j60) this).a, ((j60) this).b, ((j60) this).e, true);
            this.V.o(((j60) this).a, ((j60) this).b, ((j60) this).e, false);
            this.W.o(((j60) this).a, ((j60) this).b, ((j60) this).e, false);
            this.X.o(((j60) this).a, ((j60) this).b, ((j60) this).e, false);
            ((j60) this).b.m0.d = fq1Var;
        }
        lp1 lp1VarW = this.U.c.w();
        gp1 gp1Var = lp1VarW.d;
        j2 j2Var = this.F;
        if (gp1Var != j2Var) {
            lp1VarW.d = (gp1) j2Var;
            ((j60) this).b.c = true;
        }
        if (this.U.a()) {
            this.U.b.a();
        }
        super.P(z);
    }

    @Override // defpackage.m2
    public void Q() {
        hq1 hq1Var = this.U;
        if (hq1Var.d) {
            hq1Var.c.q(((j60) this).a, ((j60) this).b, ((j60) this).e);
        }
        super.Q();
    }

    @Override // defpackage.m2
    public void S() {
        gp1 gp1Var = (gp1) this.F;
        hq1 hq1Var = this.U;
        if (!hq1Var.d) {
            hq1Var.e.h(gp1Var);
            return;
        }
        fq1 fq1Var = hq1Var.c;
        fq1Var.w().d = gp1Var;
        int iO = gp1Var.v().o();
        cq1 cq1VarD = fq1Var.D();
        j2 j2VarI = cq1VarD.i(iO);
        this.V = j2VarI;
        cq1VarD.d = (xp1) j2VarI;
        sq1 sq1VarF = fq1Var.F();
        j2 j2VarI2 = sq1VarF.i(iO);
        this.W = j2VarI2;
        sq1VarF.d = (nq1) j2VarI2;
        up1 up1VarC = fq1Var.C();
        j2 j2VarI3 = up1VarC.i(iO);
        this.X = j2VarI3;
        up1VarC.d = (pp1) j2VarI3;
        this.U.e.l(fq1Var);
    }

    public void i() {
        hq1 hq1Var = this.U;
        if (hq1Var.d) {
            hq1Var.e.l(((j60) this).b.m0.d);
        } else {
            hq1Var.e.h(hq1Var.c.w().d);
        }
        super/*j60*/.i();
    }
}
