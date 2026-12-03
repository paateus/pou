package defpackage;

import me.pou.app.App;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes3.dex */
public class gn2 extends m2 {
    public ln2 U;

    public gn2(App app, zp2 zp2Var, g33 g33Var, j60 j60Var, en2 en2Var, ln2 ln2Var) {
        super(app, zp2Var, g33Var, j60Var, ln2Var.a, en2Var);
        this.U = ln2Var;
    }

    @Override // defpackage.m2
    public String F() {
        return ((en2) this.F).v().t();
    }

    @Override // defpackage.m2
    public void P(boolean z) {
        ln2 ln2Var = this.U;
        kn2 kn2Var = ln2Var.c;
        en2 en2Var = kn2Var.d;
        j2 j2Var = this.F;
        if (en2Var != j2Var) {
            kn2Var.d = (en2) j2Var;
            ((j60) this).b.c = true;
        }
        if (!z && ln2Var.a()) {
            this.U.b.a();
        }
        super.P(z);
    }

    @Override // defpackage.m2
    public void S() {
        this.U.d.J((en2) this.F);
    }

    public void i() {
        ln2 ln2Var = this.U;
        ln2Var.d.J(ln2Var.c.d);
        super/*j60*/.i();
    }
}
