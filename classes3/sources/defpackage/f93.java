package defpackage;

import java.util.ArrayList;
import me.pou.app.App;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes3.dex */
public class f93 extends m2 {
    public bw0 U;

    public f93(App app, zp2 zp2Var, g33 g33Var, j60 j60Var, ArrayList arrayList, r2 r2Var, bw0 bw0Var) {
        super(app, zp2Var, g33Var, j60Var, arrayList, r2Var);
        this.U = bw0Var;
    }

    @Override // defpackage.m2
    public String F() {
        return ((a83) this.F.a).t();
    }

    @Override // defpackage.m2
    public void P(boolean z) {
        zp2 zp2Var = ((j60) this).b;
        j93 j93Var = zp2Var.f0;
        r2 r2Var = j93Var.d;
        j2 j2Var = this.F;
        if (r2Var != j2Var) {
            j93Var.d = (r2) j2Var;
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
        this.U.f((r2) this.F);
    }

    public void i() {
        this.U.f(((j60) this).b.f0.d);
        super/*j60*/.i();
    }
}
