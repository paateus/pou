package defpackage;

import me.pou.app.App;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes3.dex */
public class b42 extends kl2 {
    public b42(App app, zp2 zp2Var, zn1 zn1Var, j60 j60Var, x32 x32Var) {
        super(app, zp2Var, zn1Var, j60Var, x32Var);
    }

    @Override // defpackage.kl2
    public void K(gl2 gl2Var, boolean z) {
        zp2 zp2Var = ((j60) this).b;
        e42 e42Var = zp2Var.d0;
        x32 x32Var = (x32) gl2Var;
        if (e42Var.b != x32Var) {
            e42Var.b = x32Var;
            zp2Var.c = true;
        }
        if (!z) {
            zn1 zn1Var = ((j60) this).e;
            if (zn1Var instanceof zn1) {
                zn1Var.G0.a();
            }
        }
        super.K(gl2Var, z);
    }

    @Override // defpackage.kl2
    public String L(gl2 gl2Var) {
        x32 x32Var = (x32) gl2Var;
        ((j60) this).e.W0.d(x32Var);
        return x32Var.o(((j60) this).a);
    }

    public void i() {
        ((j60) this).e.W0.d(((j60) this).b.d0.b);
        super/*j60*/.i();
    }
}
