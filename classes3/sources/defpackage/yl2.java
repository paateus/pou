package defpackage;

import me.pou.app.App;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes3.dex */
public class yl2 extends kl2 {
    public yl2(App app, zp2 zp2Var, g33 g33Var, j60 j60Var, vl2 vl2Var) {
        super(app, zp2Var, g33Var, j60Var, vl2Var);
        ((j60) this).h = false;
    }

    @Override // defpackage.kl2
    public void K(gl2 gl2Var, boolean z) {
        zl2 zl2Var = ((j60) this).b.H;
        vl2 vl2Var = (vl2) gl2Var;
        if (zl2Var.b != vl2Var) {
            zl2Var.b = vl2Var;
        }
        m42 m42Var = ((j60) this).e;
        if (m42Var instanceof m42) {
            m42Var.x0.a();
        }
        super.K(gl2Var, z);
    }

    @Override // defpackage.kl2
    public String L(gl2 gl2Var) {
        vl2 vl2Var = (vl2) gl2Var;
        ((j60) this).e.s0(vl2Var);
        return vl2Var.m(((j60) this).a);
    }

    public void i() {
        ((j60) this).e.s0(((j60) this).b.H.b);
        super/*j60*/.i();
    }
}
