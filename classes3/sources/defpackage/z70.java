package defpackage;

import java.util.ArrayList;
import me.pou.app.App;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes3.dex */
public class z70 extends m2 {
    public bw0 U;

    public z70(App app, zp2 zp2Var, g33 g33Var, j60 j60Var, ArrayList arrayList, x70 x70Var, bw0 bw0Var) {
        super(app, zp2Var, g33Var, j60Var, arrayList, x70Var);
        this.U = bw0Var;
    }

    @Override // defpackage.m2
    public String F() {
        return ((t70) this.F.a).t();
    }

    @Override // defpackage.m2
    public void P(boolean z) {
        zp2 zp2Var = ((j60) this).b;
        d80 d80Var = zp2Var.e0;
        x70 x70Var = d80Var.d;
        j2 j2Var = this.F;
        if (x70Var != j2Var) {
            d80Var.d = (x70) j2Var;
            zp2Var.c = true;
        }
        if (!z) {
            zn1 zn1Var = ((j60) this).e;
            if (zn1Var instanceof zn1) {
                zn1Var.G0.a();
            }
        }
        super.P(z);
    }

    @Override // defpackage.m2
    public void S() {
        this.U.b((x70) this.F);
    }

    public void i() {
        this.U.b(((j60) this).b.e0.d);
        super/*j60*/.i();
    }
}
