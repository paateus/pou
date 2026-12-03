package defpackage;

import me.pou.app.App;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes2.dex */
public class ac0 extends t1 {
    public c62 e;

    public ac0(int i, int i2, int i3) {
        super(i, 400, i3);
        this.e = new c62(i2);
    }

    @Override // defpackage.t1
    public String d() {
        boolean z = this.a == 401;
        String strX1 = App.X1(z ? xz1.I0 : xz1.J0);
        if (z) {
            return strX1;
        }
        return strX1.replace("#", "" + this.e.d());
    }

    @Override // defpackage.t1
    public float e(zp2 zp2Var) {
        return (zp2Var.u0.g.d() + zp2Var.u0.f.d()) / this.e.d();
    }

    @Override // defpackage.t1
    public String f(boolean z) {
        return null;
    }

    @Override // defpackage.t1
    public boolean i(zp2 zp2Var) {
        return zp2Var.u0.g.d() + zp2Var.u0.f.d() >= this.e.d();
    }

    @Override // defpackage.t1
    public void a(zp2 zp2Var, g33 g33Var) {
    }
}
