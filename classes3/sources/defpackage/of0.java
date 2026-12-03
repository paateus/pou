package defpackage;

import me.pou.app.App;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes3.dex */
public class of0 extends m2 {
    public uf0 U;

    public of0(App app, zp2 zp2Var, g33 g33Var, j60 j60Var, mf0 mf0Var, uf0 uf0Var) {
        super(app, zp2Var, g33Var, j60Var, uf0Var.a, mf0Var);
        this.U = uf0Var;
    }

    @Override // defpackage.m2
    public String F() {
        return ((mf0) this.F).v().p();
    }

    @Override // defpackage.m2
    public void P(boolean z) {
        uf0 uf0Var = this.U;
        tf0 tf0Var = uf0Var.e;
        mf0 mf0Var = tf0Var.d;
        j2 j2Var = this.F;
        if (mf0Var != j2Var) {
            tf0Var.d = (mf0) j2Var;
            zp2 zp2Var = ((j60) this).b;
            zp2Var.c = true;
            if (uf0Var.d) {
                zp2Var.d = true;
            }
        }
        if (!z && uf0Var.a()) {
            this.U.b.a();
        }
        super.P(z);
    }

    @Override // defpackage.m2
    public void S() {
        this.U.c.q((mf0) this.F);
    }

    public void i() {
        uf0 uf0Var = this.U;
        uf0Var.c.q(uf0Var.e.d);
        super/*j60*/.i();
    }
}
