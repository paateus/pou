package defpackage;

import java.util.ArrayList;
import me.pou.app.App;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes3.dex */
public class pn1 extends m2 {
    public ut1 U;

    public pn1(App app, zp2 zp2Var, g33 g33Var, j60 j60Var, ArrayList arrayList, j2 j2Var, ut1 ut1Var) {
        super(app, zp2Var, g33Var, j60Var, arrayList, j2Var);
        this.U = ut1Var;
    }

    @Override // defpackage.m2
    public String F() {
        return this.F.a.t();
    }

    @Override // defpackage.m2
    public void P(boolean z) {
        if (!R()) {
            zp2 zp2Var = ((j60) this).b;
            un1 un1Var = zp2Var.W;
            nn1 nn1Var = un1Var.d;
            j2 j2Var = this.F;
            if (nn1Var != j2Var) {
                un1Var.d = (nn1) j2Var;
                zp2Var.d = true;
                zp2Var.c = true;
            }
        }
        if (!z) {
            this.U.a();
        }
        super.P(z);
    }

    @Override // defpackage.m2
    public boolean R() {
        return ((j60) this).b.j < ((nn1) this.F).v().d;
    }

    @Override // defpackage.m2
    public void S() {
        this.U.f0((nn1) this.F);
    }

    public void i() {
        this.U.f0(((j60) this).b.W.d);
        super/*j60*/.i();
    }
}
