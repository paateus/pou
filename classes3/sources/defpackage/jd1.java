package defpackage;

import me.pou.app.App;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes3.dex */
public class jd1 extends nt1 {
    public jd1() {
        super(8, 99, 1);
    }

    @Override // defpackage.nt1
    public boolean k(zp2 zp2Var, ut1 ut1Var, g33 g33Var) {
        if (zp2Var.k >= 90.0d && zp2Var.p >= 90.0d && zp2Var.u >= 90.0d && zp2Var.x >= 90.0d) {
            return false;
        }
        zp2Var.v(100, ut1Var, g33Var);
        zp2Var.z(100, ut1Var, g33Var);
        zp2Var.w(100, ut1Var, g33Var);
        zp2Var.t(100, ut1Var, g33Var);
        zp2Var.a(50, g33Var);
        return super.k(zp2Var, ut1Var, g33Var);
    }

    @Override // defpackage.nt1
    public String m() {
        return App.X1(xz1.I4);
    }

    @Override // defpackage.nt1
    public String n() {
        return App.X1(xz1.H4);
    }
}
