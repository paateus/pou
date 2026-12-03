package defpackage;

import me.pou.app.App;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes3.dex */
public class ut0 extends m2 {
    public au0 U;

    public ut0(App app, zp2 zp2Var, g33 g33Var, j60 j60Var, st0 st0Var, au0 au0Var) {
        super(app, zp2Var, g33Var, j60Var, au0Var.a, st0Var);
        this.U = au0Var;
    }

    @Override // defpackage.m2
    public String F() {
        return ((st0) this.F).v().w();
    }

    @Override // defpackage.m2
    public void P(boolean z) {
        if (!R()) {
            zt0 zt0Var = this.U.c;
            st0 st0Var = zt0Var.d;
            j2 j2Var = this.F;
            if (st0Var != j2Var) {
                zt0Var.d = (st0) j2Var;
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
        this.U.b.b0((st0) this.F);
    }

    public void i() {
        au0 au0Var = this.U;
        au0Var.b.b0(au0Var.c.d);
        super/*j60*/.i();
    }
}
