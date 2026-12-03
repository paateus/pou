package defpackage;

import me.pou.app.App;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes3.dex */
public class vf1 extends kl2 {
    public ut1 L;

    public vf1(App app, zp2 zp2Var, g33 g33Var, j60 j60Var, rf1 rf1Var, ut1 ut1Var) {
        super(app, zp2Var, g33Var, j60Var, rf1Var);
        this.L = ut1Var;
    }

    @Override // defpackage.kl2
    public void K(gl2 gl2Var, boolean z) {
        zp2 zp2Var = ((j60) this).b;
        wf1 wf1Var = zp2Var.T;
        rf1 rf1Var = (rf1) gl2Var;
        if (wf1Var.b != rf1Var) {
            wf1Var.b = rf1Var;
            zp2Var.d = true;
            zp2Var.c = true;
        }
        this.L.a();
        super.K(gl2Var, z);
    }

    @Override // defpackage.kl2
    public String L(gl2 gl2Var) {
        rf1 rf1Var = (rf1) gl2Var;
        this.L.d0(rf1Var);
        return rf1Var.o(((j60) this).a);
    }

    public void i() {
        this.L.d0(((j60) this).b.T.b);
        super/*j60*/.i();
    }
}
