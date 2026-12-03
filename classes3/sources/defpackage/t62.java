package defpackage;

import me.pou.app.App;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes3.dex */
public class t62 extends kl2 {
    public t62(App app, zp2 zp2Var, zn1 zn1Var, j60 j60Var, p62 p62Var) {
        super(app, zp2Var, zn1Var, j60Var, p62Var);
    }

    @Override // defpackage.kl2
    public void K(gl2 gl2Var, boolean z) {
        zp2 zp2Var = ((j60) this).b;
        u62 u62Var = zp2Var.c0;
        p62 p62Var = (p62) gl2Var;
        if (u62Var.b != p62Var) {
            u62Var.b = p62Var;
            zp2Var.c = true;
        }
        ((j60) this).e.G0.a();
        super.K(gl2Var, z);
    }

    @Override // defpackage.kl2
    public String L(gl2 gl2Var) {
        p62 p62Var = (p62) gl2Var;
        ((j60) this).e.D0(p62Var);
        return p62Var.p();
    }

    public void i() {
        ((j60) this).e.D0(((j60) this).b.c0.b);
        super/*j60*/.i();
    }
}
