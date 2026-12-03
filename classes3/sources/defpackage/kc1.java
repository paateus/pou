package defpackage;

import me.pou.app.App;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes3.dex */
public class kc1 extends m2 {
    public qc1 U;

    public kc1(App app, zp2 zp2Var, g33 g33Var, j60 j60Var, ic1 ic1Var, qc1 qc1Var) {
        super(app, zp2Var, g33Var, j60Var, qc1Var.a, ic1Var);
        this.U = qc1Var;
    }

    @Override // defpackage.m2
    public String F() {
        return ((ic1) this.F).v().t();
    }

    @Override // defpackage.m2
    public void P(boolean z) {
        qc1 qc1Var = this.U;
        pc1 pc1Var = qc1Var.e;
        ic1 ic1Var = pc1Var.d;
        j2 j2Var = this.F;
        if (ic1Var != j2Var) {
            pc1Var.d = (ic1) j2Var;
            zp2 zp2Var = ((j60) this).b;
            zp2Var.c = true;
            if (qc1Var.d) {
                zp2Var.d = true;
            }
        }
        if (!z && qc1Var.a()) {
            this.U.b.a();
        }
        super.P(z);
    }

    @Override // defpackage.m2
    public void S() {
        this.U.c.s((ic1) this.F);
    }

    public void i() {
        qc1 qc1Var = this.U;
        qc1Var.c.s(qc1Var.e.d);
        super/*j60*/.i();
    }
}
