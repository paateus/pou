package defpackage;

import me.pou.app.App;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes3.dex */
public class r73 extends m2 {
    public x73 U;

    public r73(App app, zp2 zp2Var, g33 g33Var, j60 j60Var, p73 p73Var, x73 x73Var) {
        super(app, zp2Var, g33Var, j60Var, x73Var.a, p73Var);
        this.U = x73Var;
    }

    @Override // defpackage.m2
    public String F() {
        return ((p73) this.F).v().u();
    }

    @Override // defpackage.m2
    public void P(boolean z) {
        if (!R()) {
            w73 w73Var = this.U.c;
            p73 p73Var = w73Var.d;
            j2 j2Var = this.F;
            if (p73Var != j2Var) {
                w73Var.d = (p73) j2Var;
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
        this.U.b.k0((p73) this.F);
    }

    public void i() {
        x73 x73Var = this.U;
        x73Var.b.k0(x73Var.c.d);
        super/*j60*/.i();
    }
}
