package defpackage;

import me.pou.app.App;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes3.dex */
public class ft1 extends kl2 {
    public ft1(App app, zp2 zp2Var, zn1 zn1Var, j60 j60Var, bt1 bt1Var) {
        super(app, zp2Var, zn1Var, j60Var, bt1Var);
    }

    @Override // defpackage.kl2
    public void K(gl2 gl2Var, boolean z) {
        gt1 gt1Var = ((j60) this).b.j0;
        bt1 bt1Var = (bt1) gl2Var;
        if (gt1Var.b != bt1Var) {
            gt1Var.b = bt1Var;
        }
        zn1 zn1Var = ((j60) this).e;
        if (zn1Var instanceof zn1) {
            zn1Var.G0.a();
        }
        super.K(gl2Var, z);
    }

    @Override // defpackage.kl2
    public String L(gl2 gl2Var) {
        bt1 bt1Var = (bt1) gl2Var;
        ((j60) this).e.C0(bt1Var);
        return bt1Var.v(((j60) this).a);
    }

    public void i() {
        ((j60) this).e.C0(((j60) this).b.j0.b);
        super/*j60*/.i();
    }
}
