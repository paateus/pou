package defpackage;

import me.pou.app.App;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes3.dex */
public class nd0 extends m2 {
    public td0 U;

    public nd0(App app, zp2 zp2Var, g33 g33Var, j60 j60Var, ld0 ld0Var, td0 td0Var) {
        super(app, zp2Var, g33Var, j60Var, td0Var.a, ld0Var);
        this.U = td0Var;
    }

    @Override // defpackage.m2
    public String F() {
        return ((ld0) this.F).v().p();
    }

    @Override // defpackage.m2
    public void P(boolean z) {
        td0 td0Var = this.U;
        sd0 sd0Var = td0Var.e;
        ld0 ld0Var = sd0Var.d;
        j2 j2Var = this.F;
        if (ld0Var != j2Var) {
            sd0Var.d = (ld0) j2Var;
            zp2 zp2Var = ((j60) this).b;
            zp2Var.c = true;
            if (td0Var.d) {
                zp2Var.d = true;
            }
        }
        if (!z && td0Var.a()) {
            this.U.b.a();
        }
        super.P(z);
    }

    @Override // defpackage.m2
    public void S() {
        this.U.c.m((ld0) this.F);
    }

    public void i() {
        td0 td0Var = this.U;
        td0Var.c.m(td0Var.e.d);
        super/*j60*/.i();
    }
}
