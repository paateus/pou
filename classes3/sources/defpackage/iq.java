package defpackage;

import java.util.ArrayList;
import me.pou.app.App;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes3.dex */
public class iq extends m2 {
    public fq U;
    public boolean V;
    public j2 W;

    public iq(App app, zp2 zp2Var, g33 g33Var, j60 j60Var, ArrayList arrayList, j2 j2Var, fq fqVar, boolean z) {
        super(app, zp2Var, g33Var, j60Var, arrayList, j2Var);
        this.U = fqVar;
        this.V = z;
    }

    @Override // defpackage.m2
    public String F() {
        return ((gq) this.F.a).p();
    }

    @Override // defpackage.m2
    public void P(boolean z) {
        if (this.V) {
            h2 h2Var = (h2) this.F.b.b;
            h2Var.o(((j60) this).a, ((j60) this).b, ((j60) this).e, true);
            this.W.o(((j60) this).a, ((j60) this).b, ((j60) this).e, false);
            ((j60) this).b.l0.d = h2Var;
        }
        lq lqVarW = ((j60) this).b.l0.d.w();
        j2 j2Var = lqVarW.d;
        j2 j2Var2 = this.F;
        if (j2Var != j2Var2) {
            lqVarW.d = j2Var2;
            ((j60) this).b.c = true;
        }
        zn1 zn1Var = ((j60) this).e;
        if (zn1Var instanceof zn1) {
            zn1Var.G0.a();
        }
        super.P(z);
    }

    @Override // defpackage.m2
    public void Q() {
        if (this.V) {
            ((h2) this.F.b.b).q(((j60) this).a, ((j60) this).b, ((j60) this).e);
        }
        super.Q();
    }

    @Override // defpackage.m2
    public void S() {
        j2 j2Var = this.F;
        if (!this.V) {
            this.U.g(j2Var);
            return;
        }
        h2 h2Var = (h2) j2Var.b.b;
        h2Var.w().d = this.F;
        jr jrVarX = h2Var.x();
        j2 j2VarH = jrVarX.h(jrVarX.a.b(cr.n(h2Var.v().u(), ((gq) j2Var.a).o())));
        this.W = j2VarH;
        jrVarX.d = j2VarH;
        this.U.h(h2Var);
        zn1 zn1Var = ((j60) this).e;
        if (zn1Var instanceof zn1) {
            zn1Var.K0();
        }
    }

    public void i() {
        boolean z = this.V;
        fq fqVar = this.U;
        if (z) {
            fqVar.h(((j60) this).b.l0.d);
            zn1 zn1Var = ((j60) this).e;
            if (zn1Var instanceof zn1) {
                zn1Var.K0();
            }
        } else {
            fqVar.g(((j60) this).b.l0.d.w().d);
        }
        super/*j60*/.i();
    }
}
