package defpackage;

import me.pou.app.App;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes3.dex */
public class kr1 extends kl2 {
    public kr1(App app, zp2 zp2Var, zn1 zn1Var, j60 j60Var, cr1 cr1Var) {
        super(app, zp2Var, zn1Var, j60Var, cr1Var);
    }

    @Override // defpackage.kl2
    public void K(gl2 gl2Var, boolean z) {
        lr1 lr1Var = ((j60) this).b.M;
        cr1 cr1Var = (cr1) gl2Var;
        if (lr1Var.b != cr1Var) {
            lr1Var.b = cr1Var;
        }
        ((j60) this).e.G0.a();
        super.K(gl2Var, z);
    }

    @Override // defpackage.kl2
    public String L(gl2 gl2Var) {
        cr1 cr1Var = (cr1) gl2Var;
        ((j60) this).e.B0(cr1Var);
        return cr1Var.m(((j60) this).a);
    }

    public void i() {
        ((j60) this).e.B0(((j60) this).b.M.b);
        super/*j60*/.i();
    }
}
