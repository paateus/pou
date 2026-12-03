package defpackage;

import java.util.ArrayList;
import me.pou.app.App;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes3.dex */
public class hr extends m2 {
    public fq U;

    public hr(App app, zp2 zp2Var, g33 g33Var, j60 j60Var, ArrayList arrayList, j2 j2Var, fq fqVar) {
        super(app, zp2Var, g33Var, j60Var, arrayList, j2Var);
        this.U = fqVar;
    }

    @Override // defpackage.m2
    public String F() {
        return ((cr) this.F.a).s();
    }

    @Override // defpackage.m2
    public void P(boolean z) {
        jr jrVarX = ((j60) this).b.l0.d.x();
        j2 j2Var = jrVarX.d;
        j2 j2Var2 = this.F;
        if (j2Var != j2Var2) {
            jrVarX.d = j2Var2;
            ((j60) this).b.c = true;
        }
        zn1 zn1Var = ((j60) this).e;
        if (zn1Var instanceof zn1) {
            zn1Var.G0.a();
        }
        super.P(z);
    }

    @Override // defpackage.m2
    public void S() {
        this.U.j(this.F);
    }

    public void i() {
        this.U.j(((j60) this).b.l0.d.x().d);
        super/*j60*/.i();
    }
}
