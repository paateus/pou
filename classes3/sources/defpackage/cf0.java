package defpackage;

import me.pou.app.App;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes3.dex */
public class cf0 extends m2 {
    public if0 U;

    public cf0(App app, zp2 zp2Var, g33 g33Var, j60 j60Var, af0 af0Var, if0 if0Var) {
        super(app, zp2Var, g33Var, j60Var, if0Var.a, af0Var);
        this.U = if0Var;
    }

    @Override // defpackage.m2
    public String F() {
        return ((af0) this.F).v().p();
    }

    @Override // defpackage.m2
    public void P(boolean z) {
        if0 if0Var = this.U;
        hf0 hf0Var = if0Var.e;
        af0 af0Var = hf0Var.d;
        j2 j2Var = this.F;
        if (af0Var != j2Var) {
            hf0Var.d = (af0) j2Var;
            zp2 zp2Var = ((j60) this).b;
            zp2Var.c = true;
            if (if0Var.d) {
                zp2Var.d = true;
            }
        }
        if (!z && if0Var.a()) {
            this.U.b.a();
        }
        super.P(z);
    }

    @Override // defpackage.m2
    public void S() {
        this.U.c.p((af0) this.F);
    }

    public void i() {
        if0 if0Var = this.U;
        if0Var.c.p(if0Var.e.d);
        super/*j60*/.i();
    }
}
