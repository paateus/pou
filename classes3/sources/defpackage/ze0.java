package defpackage;

import me.pou.app.App;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes3.dex */
public class ze0 extends jl2 {
    public ze0(il2 il2Var, int i) {
        super(il2Var, il2Var.a() + i);
    }

    private int o() {
        return f() - this.a.a();
    }

    @Override // defpackage.jl2
    public int j() {
        return 7;
    }

    @Override // defpackage.jl2
    public int k(j2 j2Var) {
        int iA = this.a.a();
        if (iA != 100) {
            return iA != 200 ? 0 : 499;
        }
        return 299;
    }

    @Override // defpackage.jl2
    public int l(j2 j2Var) {
        int iA = this.a.a();
        if (iA != 100) {
            return iA != 200 ? 1 : 40;
        }
        return 20;
    }

    public int n() {
        int iO = o();
        if (iO == 1) {
            return -15658735;
        }
        if (iO != 18) {
            return mw.c(iO);
        }
        return -1118482;
    }

    public String p() {
        return App.Y1(mw.f(o()));
    }

    public int q() {
        int iA = this.a.a();
        if (iA != 100) {
            return iA != 200 ? 0 : 6;
        }
        return 3;
    }
}
