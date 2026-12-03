package defpackage;

import me.pou.app.App;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes3.dex */
public class y71 extends kl2 {
    public y71(App app, zp2 zp2Var, g33 g33Var, j60 j60Var, u71 u71Var) {
        super(app, zp2Var, g33Var, j60Var, u71Var);
    }

    @Override // defpackage.kl2
    public void K(gl2 gl2Var, boolean z) {
        z71 z71Var = ((j60) this).b.L;
        u71 u71Var = (u71) gl2Var;
        if (z71Var.b != u71Var) {
            z71Var.b = u71Var;
        }
        m42 m42Var = ((j60) this).e;
        if (m42Var instanceof m42) {
            m42Var.x0.a();
        }
        super.K(gl2Var, z);
    }

    @Override // defpackage.kl2
    public String L(gl2 gl2Var) {
        u71 u71Var = (u71) gl2Var;
        ((j60) this).e.q0(u71Var);
        return u71Var.n(((j60) this).a);
    }

    public void i() {
        ((j60) this).e.q0(((j60) this).b.L.b);
        super/*j60*/.i();
    }
}
