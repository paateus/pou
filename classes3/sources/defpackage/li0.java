package defpackage;

import me.pou.app.App;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes3.dex */
public class li0 extends kl2 {
    public int L;

    public li0(App app, zp2 zp2Var, zn1 zn1Var, j60 j60Var, hi0 hi0Var, int i) {
        super(app, zp2Var, zn1Var, j60Var, hi0Var);
        this.L = i;
    }

    @Override // defpackage.kl2
    public void K(gl2 gl2Var, boolean z) {
        hi0 hi0Var = (hi0) gl2Var;
        if (((j60) this).b.g0.z(this.L) != hi0Var) {
            ((j60) this).b.g0.C(this.L, hi0Var);
            ((j60) this).b.c = true;
        }
        ((j60) this).e.G0.a();
        super.K(gl2Var, z);
    }

    @Override // defpackage.kl2
    public String L(gl2 gl2Var) {
        ((j60) this).e.z0((hi0) gl2Var, this.L);
        return "";
    }

    public void i() {
        ((j60) this).e.z0(((j60) this).b.g0.z(this.L), this.L);
        super/*j60*/.i();
    }
}
