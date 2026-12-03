package defpackage;

import me.pou.app.App;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes3.dex */
public class xp0 extends kl2 {
    public xp0(App app, zp2 zp2Var, zn1 zn1Var, j60 j60Var, tp0 tp0Var) {
        super(app, zp2Var, zn1Var, j60Var, tp0Var);
    }

    @Override // defpackage.kl2
    public void K(gl2 gl2Var, boolean z) {
        yp0 yp0Var = ((j60) this).b.h0;
        tp0 tp0Var = (tp0) gl2Var;
        if (yp0Var.b != tp0Var) {
            yp0Var.b = tp0Var;
        }
        zn1 zn1Var = ((j60) this).e;
        if (zn1Var instanceof zn1) {
            zn1Var.G0.a();
        }
        super.K(gl2Var, z);
    }

    @Override // defpackage.kl2
    public String L(gl2 gl2Var) {
        tp0 tp0Var = (tp0) gl2Var;
        ((j60) this).e.A0(tp0Var);
        return tp0Var.n(((j60) this).a);
    }

    public void i() {
        ((j60) this).e.A0(((j60) this).b.h0.b);
        super/*j60*/.i();
    }
}
