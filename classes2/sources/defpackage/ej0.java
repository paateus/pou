package defpackage;

import me.pou.app.App;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes2.dex */
public class ej0 extends t1 {
    public c62 e;

    public ej0(int i, int i2, int i3) {
        super(i, 510, i3);
        this.e = new c62(i2);
    }

    @Override // defpackage.t1
    public void a(zp2 zp2Var, g33 g33Var) {
        if (this.a == 513) {
            zp2Var.c0.f(704).k = false;
        }
    }

    @Override // defpackage.t1
    public String d() {
        return App.X1(xz1.y0).replace("#", "" + this.e.d()).replace("@", "Food Drop");
    }

    @Override // defpackage.t1
    public float e(zp2 zp2Var) {
        return zp2Var.K.g(1).l.d() / this.e.d();
    }

    @Override // defpackage.t1
    public String f(boolean z) {
        if (this.a != 513) {
            return null;
        }
        return App.X1(xz1.m6) + ": " + App.X1(xz1.g5) + " > " + App.X1(xz1.W) + " !";
    }

    @Override // defpackage.t1
    public boolean i(zp2 zp2Var) {
        return zp2Var.K.g(1).l.d() >= this.e.d();
    }
}
