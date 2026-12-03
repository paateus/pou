package defpackage;

import me.pou.app.App;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes3.dex */
public class su extends kl2 {
    public su(App app, zp2 zp2Var, zn1 zn1Var, j60 j60Var, nu nuVar) {
        super(app, zp2Var, zn1Var, j60Var, nuVar);
        ((j60) this).h = false;
    }

    @Override // defpackage.kl2
    public void K(gl2 gl2Var, boolean z) {
        tu tuVar = ((j60) this).b.i0;
        nu nuVar = (nu) gl2Var;
        if (tuVar.b != nuVar) {
            tuVar.b = nuVar;
        }
        zn1 zn1Var = ((j60) this).e;
        if (zn1Var instanceof zn1) {
            zn1Var.G0.a();
        }
        super.K(gl2Var, z);
    }

    @Override // defpackage.kl2
    public String L(gl2 gl2Var) {
        nu nuVar = (nu) gl2Var;
        ((j60) this).e.x0(nuVar);
        return nuVar.n(((j60) this).a);
    }

    public void i() {
        ((j60) this).e.x0(((j60) this).b.i0.b);
        super/*j60*/.i();
    }
}
