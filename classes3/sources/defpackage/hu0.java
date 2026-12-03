package defpackage;

import me.pou.app.App;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes3.dex */
public class hu0 extends m2 {
    public nu0 U;

    public hu0(App app, zp2 zp2Var, g33 g33Var, j60 j60Var, fu0 fu0Var, nu0 nu0Var) {
        super(app, zp2Var, g33Var, j60Var, nu0Var.a, fu0Var);
        this.U = nu0Var;
    }

    @Override // defpackage.m2
    public String F() {
        return ((fu0) this.F).v().t();
    }

    @Override // defpackage.m2
    public void P(boolean z) {
        if (!R()) {
            mu0 mu0Var = this.U.c;
            fu0 fu0Var = mu0Var.d;
            j2 j2Var = this.F;
            if (fu0Var != j2Var) {
                mu0Var.d = (fu0) j2Var;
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
        this.U.b.c0((fu0) this.F);
    }

    public void i() {
        nu0 nu0Var = this.U;
        nu0Var.b.c0(nu0Var.c.d);
        super/*j60*/.i();
    }
}
