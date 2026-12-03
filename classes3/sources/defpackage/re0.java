package defpackage;

import me.pou.app.App;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes3.dex */
public class re0 extends m2 {
    public se0 U;

    public re0(App app, zp2 zp2Var, g33 g33Var, j60 j60Var, oe0 oe0Var, se0 se0Var) {
        super(app, zp2Var, g33Var, j60Var, se0Var.a, oe0Var);
        this.U = se0Var;
    }

    @Override // defpackage.m2
    public String F() {
        return ((oe0) this.F).v().q();
    }

    @Override // defpackage.m2
    public void P(boolean z) {
        se0 se0Var = this.U;
        pe0 pe0Var = se0Var.e;
        oe0 oe0Var = pe0Var.d;
        j2 j2Var = this.F;
        if (oe0Var != j2Var) {
            pe0Var.d = (oe0) j2Var;
            zp2 zp2Var = ((j60) this).b;
            zp2Var.c = true;
            if (se0Var.d) {
                zp2Var.d = true;
            }
        }
        if (!z && se0Var.a()) {
            this.U.b.a();
        }
        super.P(z);
    }

    @Override // defpackage.m2
    public void S() {
        this.U.c.o((oe0) this.F);
    }

    public void i() {
        se0 se0Var = this.U;
        se0Var.c.o(se0Var.e.d);
        super/*j60*/.i();
    }
}
