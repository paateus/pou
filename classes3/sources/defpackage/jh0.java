package defpackage;

import me.pou.app.App;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes3.dex */
public class jh0 extends kl2 {
    public jh0(App app, zp2 zp2Var, zn1 zn1Var, j60 j60Var, gh0 gh0Var) {
        super(app, zp2Var, zn1Var, j60Var, gh0Var);
    }

    @Override // defpackage.kl2
    public void K(gl2 gl2Var, boolean z) {
        kh0 kh0Var = ((j60) this).b.k0;
        gh0 gh0Var = (gh0) gl2Var;
        if (kh0Var.b != gh0Var) {
            kh0Var.b = gh0Var;
        }
        zn1 zn1Var = ((j60) this).e;
        if (zn1Var instanceof zn1) {
            zn1Var.G0.a();
        }
        super.K(gl2Var, z);
    }

    @Override // defpackage.kl2
    public String L(gl2 gl2Var) {
        gh0 gh0Var = (gh0) gl2Var;
        ((j60) this).e.y0(gh0Var);
        return gh0Var.n(((j60) this).a);
    }

    public void i() {
        ((j60) this).e.y0(((j60) this).b.k0.b);
        super/*j60*/.i();
    }
}
