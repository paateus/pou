package defpackage;

import me.pou.app.App;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes3.dex */
public class fp1 extends jl2 {
    public fp1(int i) {
        super(null, i);
    }

    @Override // defpackage.jl2
    public int j() {
        return 40;
    }

    @Override // defpackage.jl2
    public int k(j2 j2Var) {
        fq1 fq1Var = (fq1) j2Var.b.b;
        int iF = fq1Var.f();
        if (!fq1Var.m()) {
            return iF;
        }
        eq1 eq1VarV = fq1Var.v();
        return iF - ((eq1VarV.u() + eq1VarV.x()) + eq1VarV.s());
    }

    @Override // defpackage.jl2
    public int l(j2 j2Var) {
        return j2Var.b.b.i();
    }

    public int n() {
        return mw.c(o()) - 16777216;
    }

    public int o() {
        return f();
    }

    public String p() {
        return App.Y1(mw.f(o()));
    }
}
