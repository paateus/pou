package defpackage;

import me.pou.app.App;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes3.dex */
public class yj extends nt1 {
    public yj() {
        super(6, App.A0 ? 1999 : -1, 1);
        if (App.A0) {
            return;
        }
        this.m = "0.99";
        this.n = "me.pou.potion.baby";
    }

    @Override // defpackage.gl2
    public String b() {
        return App.X1(xz1.x4);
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
        if (zp2Var.j <= 0.75f) {
            return false;
        }
        zp2Var.J(0.5f, ut1Var, g33Var);
        ut1Var.a();
        nn1 nn1Var = zp2Var.W.d;
        if (nn1Var != null && nn1Var.v().d > 0.5f) {
            zp2Var.W.d = null;
            ut1Var.f0((nn1) null);
        }
        zp2Var.X.d = null;
        ut1Var.k0((p73) null);
        zp2Var.Y.d = null;
        ut1Var.c0((fu0) null);
        zp2Var.Z.d = null;
        ut1Var.b0((st0) null);
        zp2Var.a0.d = null;
        ut1Var.j0((nq2) null);
        zp2Var.b0.d = null;
        ut1Var.e0((lj1) null);
        zp2Var.U.d = null;
        ut1Var.Z((j2) null);
        zp2Var.a(100, g33Var);
        zp2Var.d = true;
        zp2Var.c = true;
        return super.k(zp2Var, ut1Var, g33Var);
    }

    @Override // defpackage.nt1
    public String m() {
        return App.X1(xz1.y4);
    }

    @Override // defpackage.nt1
    public String n() {
        return App.X1(xz1.x4);
    }
}
