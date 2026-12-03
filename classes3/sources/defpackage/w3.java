package defpackage;

import me.pou.app.App;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes3.dex */
public class w3 extends nt1 {
    public w3() {
        super(7, App.A0 ? 3999 : -1, 1);
        if (App.A0) {
            return;
        }
        this.m = "0.99";
        this.n = "me.pou.potion.adult";
    }

    @Override // defpackage.gl2
    public String b() {
        return App.X1(xz1.v4);
    }

    @Override // defpackage.nt1, defpackage.gl2
    public void h(App app, zp2 zp2Var, g33 g33Var, boolean z) {
        super.h(app, zp2Var, g33Var, z);
        if (!z || app.J) {
            return;
        }
        app.J = true;
    }

    @Override // defpackage.nt1
    public boolean k(zp2 zp2Var, ut1 ut1Var, g33 g33Var) {
        if (zp2Var.j >= 1.0f) {
            return false;
        }
        zp2Var.J(1.0f, ut1Var, g33Var);
        ut1Var.a();
        nn1 nn1Var = zp2Var.W.d;
        if (nn1Var != null) {
            ut1Var.f0(nn1Var);
        }
        zp2Var.a(100, g33Var);
        zp2Var.d = true;
        zp2Var.c = true;
        return super.k(zp2Var, ut1Var, g33Var);
    }

    @Override // defpackage.nt1
    public String m() {
        return App.X1(xz1.w4);
    }

    @Override // defpackage.nt1
    public String n() {
        return App.X1(xz1.v4);
    }
}
