package defpackage;

import me.pou.app.App;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes3.dex */
public class nj1 extends m2 {
    public tj1 U;

    public nj1(App app, zp2 zp2Var, g33 g33Var, j60 j60Var, lj1 lj1Var, tj1 tj1Var) {
        super(app, zp2Var, g33Var, j60Var, tj1Var.a, lj1Var);
        this.U = tj1Var;
    }

    @Override // defpackage.m2
    public String F() {
        return ((lj1) this.F).v().r();
    }

    @Override // defpackage.m2
    public void P(boolean z) {
        if (!R()) {
            sj1 sj1Var = this.U.c;
            lj1 lj1Var = sj1Var.d;
            j2 j2Var = this.F;
            if (lj1Var != j2Var) {
                sj1Var.d = (lj1) j2Var;
                zp2 zp2Var = ((j60) this).b;
                zp2Var.d = true;
                zp2Var.c = true;
            }
        }
        if (!z) {
            this.U.b.a();
        }
        super.P(z);
    }

    @Override // defpackage.m2
    public boolean R() {
        return ((j60) this).b.j < 1.0f;
    }

    @Override // defpackage.m2
    public void S() {
        this.U.b.e0((lj1) this.F);
    }

    public void i() {
        tj1 tj1Var = this.U;
        tj1Var.b.e0(tj1Var.c.d);
        super/*j60*/.i();
    }
}
