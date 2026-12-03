package defpackage;

import java.util.ArrayList;
import me.pou.app.App;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes3.dex */
public class om extends m2 {
    public ut1 U;

    public om(App app, zp2 zp2Var, g33 g33Var, j60 j60Var, ArrayList arrayList, mm mmVar, ut1 ut1Var) {
        super(app, zp2Var, g33Var, j60Var, arrayList, mmVar);
        this.U = ut1Var;
    }

    @Override // defpackage.m2
    public String F() {
        return ((mm) this.F).v().n();
    }

    @Override // defpackage.m2
    public void P(boolean z) {
        zp2 zp2Var = ((j60) this).b;
        tm tmVar = zp2Var.N;
        mm mmVar = tmVar.d;
        j2 j2Var = this.F;
        if (mmVar != j2Var) {
            tmVar.d = (mm) j2Var;
            zp2Var.d = true;
            zp2Var.c = true;
        }
        if (!z) {
            this.U.a();
        }
        super.P(z);
    }

    @Override // defpackage.m2
    public void S() {
        this.U.a0((mm) this.F);
    }

    public void i() {
        this.U.a0(((j60) this).b.N.d);
        super/*j60*/.i();
    }
}
