package defpackage;

import me.pou.app.App;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes3.dex */
public class sm2 extends m2 {
    public xm2 U;

    public sm2(App app, zp2 zp2Var, g33 g33Var, j60 j60Var, qm2 qm2Var, xm2 xm2Var) {
        super(app, zp2Var, g33Var, j60Var, xm2Var.a, qm2Var);
        this.U = xm2Var;
    }

    @Override // defpackage.m2
    public String F() {
        return ((qm2) this.F).v().w();
    }

    @Override // defpackage.m2
    public void P(boolean z) {
        xm2 xm2Var = this.U;
        wm2 wm2Var = xm2Var.c;
        qm2 qm2Var = wm2Var.d;
        j2 j2Var = this.F;
        if (qm2Var != j2Var) {
            wm2Var.d = (qm2) j2Var;
            ((j60) this).b.c = true;
        }
        if (!z && xm2Var.a()) {
            this.U.b.a();
        }
        super.P(z);
    }

    @Override // defpackage.m2
    public void S() {
        this.U.d.I((qm2) this.F);
    }

    public void i() {
        xm2 xm2Var = this.U;
        xm2Var.d.I(xm2Var.c.d);
        super/*j60*/.i();
    }
}
