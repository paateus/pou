package defpackage;

import me.pou.app.App;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes3.dex */
public class wr1 extends m2 {
    public zr1 U;

    public wr1(App app, zp2 zp2Var, g33 g33Var, j60 j60Var, ur1 ur1Var, zr1 zr1Var) {
        super(app, zp2Var, g33Var, j60Var, zr1Var.a, ur1Var);
        this.U = zr1Var;
    }

    @Override // defpackage.m2
    public String F() {
        return ((ur1) this.F).v().t();
    }

    @Override // defpackage.m2
    public void P(boolean z) {
        zr1 zr1Var = this.U;
        yr1 yr1Var = zr1Var.c;
        ur1 ur1Var = yr1Var.d;
        j2 j2Var = this.F;
        if (ur1Var != ((ur1) j2Var)) {
            yr1Var.d = (ur1) j2Var;
            ((j60) this).b.c = true;
        }
        if (!z && zr1Var.a()) {
            this.U.b.a();
        }
        super.P(z);
    }

    @Override // defpackage.m2
    public void S() {
        this.U.d.r0((ur1) this.F);
    }

    public void i() {
        zr1 zr1Var = this.U;
        zr1Var.d.r0(zr1Var.c.d);
        super/*j60*/.i();
    }
}
