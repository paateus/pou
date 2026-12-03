package defpackage;

import me.pou.app.App;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes3.dex */
public class yf0 extends nt1 {
    public yf0() {
        super(3, 20, 1);
    }

    @Override // defpackage.nt1
    public boolean k(zp2 zp2Var, ut1 ut1Var, g33 g33Var) {
        if (zp2Var.l <= 10.0d) {
            return false;
        }
        zp2Var.l = 0.0d;
        zp2Var.a(25, g33Var);
        return super.k(zp2Var, ut1Var, g33Var);
    }

    @Override // defpackage.nt1
    public String m() {
        return App.X1(xz1.C4);
    }

    @Override // defpackage.nt1
    public String n() {
        return App.X1(xz1.B4);
    }
}
