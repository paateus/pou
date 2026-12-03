package defpackage;

import me.pou.app.App;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes3.dex */
public class v91 extends kl2 {
    public ut1 L;

    public v91(App app, zp2 zp2Var, g33 g33Var, j60 j60Var, r91 r91Var, ut1 ut1Var) {
        super(app, zp2Var, g33Var, j60Var, r91Var);
        this.L = ut1Var;
    }

    @Override // defpackage.kl2
    public void K(gl2 gl2Var, boolean z) {
        zp2 zp2Var = ((j60) this).b;
        w91 w91Var = zp2Var.V;
        r91 r91Var = (r91) gl2Var;
        if (w91Var.b != r91Var) {
            w91Var.b = r91Var;
            zp2Var.d = true;
            zp2Var.c = true;
        }
        this.L.a();
        super.K(gl2Var, z);
    }

    @Override // defpackage.kl2
    public String L(gl2 gl2Var) {
        r91 r91Var = (r91) gl2Var;
        this.L.Y.n(r91Var);
        return r91Var.m(((j60) this).a);
    }

    public void i() {
        this.L.Y.n(((j60) this).b.V.b);
        super/*j60*/.i();
    }
}
