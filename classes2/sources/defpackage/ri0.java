package defpackage;

import me.pou.app.App;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes2.dex */
public class ri0 extends t1 {
    public c62 e;

    public ri0(int i, int i2, int i3) {
        super(i, 800, i3);
        this.e = new c62(i2);
    }

    @Override // defpackage.t1
    public void a(zp2 zp2Var, g33 g33Var) {
        switch (this.a) {
            case 802:
                zp2Var.g0.f(2).k = false;
                zp2Var.g0.f(3).k = false;
                zp2Var.g0.f(4).k = false;
                break;
            case 803:
                zp2Var.g0.f(5).k = false;
                zp2Var.g0.f(6).k = false;
                zp2Var.g0.f(7).k = false;
                break;
            case 804:
                zp2Var.g0.f(8).k = false;
                zp2Var.g0.f(9).k = false;
                zp2Var.g0.f(10).k = false;
                break;
            case 805:
                zp2Var.g0.f(11).k = false;
                zp2Var.g0.f(12).k = false;
                zp2Var.g0.f(13).k = false;
                break;
            case 806:
                zp2Var.g0.f(14).k = false;
                zp2Var.g0.f(15).k = false;
                zp2Var.g0.f(16).k = false;
                break;
        }
    }

    @Override // defpackage.t1
    public String d() {
        boolean z = this.a == 801;
        String strX1 = App.X1(z ? xz1.z6 : xz1.A6);
        if (z) {
            return strX1;
        }
        return strX1.replace("#", "" + this.e.d());
    }

    @Override // defpackage.t1
    public float e(zp2 zp2Var) {
        return zp2Var.u0.b() / this.e.d();
    }

    @Override // defpackage.t1
    public String f(boolean z) {
        switch (this.a) {
            case 802:
            case 803:
            case 804:
            case 805:
            case 806:
                return App.X1(xz1.m6) + ": " + App.X1(xz1.k1) + " !";
            default:
                return null;
        }
    }

    @Override // defpackage.t1
    public boolean i(zp2 zp2Var) {
        return zp2Var.u0.b() >= this.e.d();
    }
}
