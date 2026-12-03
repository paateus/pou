package defpackage;

import java.util.ArrayList;
import me.pou.app.App;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes3.dex */
public class nl extends m2 {
    public ut1 U;

    public nl(App app, zp2 zp2Var, g33 g33Var, j60 j60Var, ArrayList arrayList, j2 j2Var, ut1 ut1Var) {
        super(app, zp2Var, g33Var, j60Var, arrayList, j2Var);
        this.U = ut1Var;
    }

    @Override // defpackage.m2
    public String F() {
        return ((il) this.F.a).t();
    }

    @Override // defpackage.m2
    public void P(boolean z) {
        if (!R()) {
            zp2 zp2Var = ((j60) this).b;
            sl slVar = zp2Var.U;
            j2 j2Var = slVar.d;
            j2 j2Var2 = this.F;
            if (j2Var != j2Var2) {
                slVar.d = j2Var2;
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
        return ((j60) this).b.j < 1.0f;
    }

    @Override // defpackage.m2
    public void S() {
        this.U.Z(this.F);
    }

    public void i() {
        this.U.Z(((j60) this).b.U.d);
        super/*j60*/.i();
    }
}
