package defpackage;

import me.pou.app.App;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes3.dex */
public class ce0 extends m2 {
    public de0 U;

    public ce0(App app, zp2 zp2Var, g33 g33Var, j60 j60Var, zd0 zd0Var, de0 de0Var) {
        super(app, zp2Var, g33Var, j60Var, de0Var.a, zd0Var);
        this.U = de0Var;
    }

    @Override // defpackage.m2
    public String F() {
        return ((zd0) this.F).v().t();
    }

    @Override // defpackage.m2
    public void P(boolean z) {
        de0 de0Var = this.U;
        ae0 ae0Var = de0Var.e;
        zd0 zd0Var = ae0Var.d;
        j2 j2Var = this.F;
        if (zd0Var != j2Var) {
            ae0Var.d = (zd0) j2Var;
            zp2 zp2Var = ((j60) this).b;
            zp2Var.c = true;
            if (de0Var.d) {
                zp2Var.d = true;
            }
        }
        if (!z && de0Var.a()) {
            this.U.b.a();
        }
        super.P(z);
    }

    @Override // defpackage.m2
    public void S() {
        this.U.c.n((zd0) this.F);
    }

    public void i() {
        de0 de0Var = this.U;
        de0Var.c.n(de0Var.e.d);
        super/*j60*/.i();
    }
}
