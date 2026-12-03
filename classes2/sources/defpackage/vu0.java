package defpackage;

import me.pou.app.App;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes2.dex */
public class vu0 extends t1 {
    public c62 e;

    public vu0(int i, int i2, int i3) {
        super(i, 690, i3);
        this.e = new c62(i2);
    }

    @Override // defpackage.t1
    public void a(zp2 zp2Var, g33 g33Var) {
        int i = this.a;
        if (i == 691) {
            zp2Var.K.g(21).w().i(2).p(zp2Var, g33Var);
        } else if (i == 692) {
            zp2Var.K.g(21).w().i(3).p(zp2Var, g33Var);
        } else if (i == 693) {
            zp2Var.c0.f(702).k = false;
        }
    }

    @Override // defpackage.t1
    public String d() {
        return App.X1(xz1.S4).replace("#", "" + this.e.d()).replace("@", "Hill Drive");
    }

    @Override // defpackage.t1
    public float e(zp2 zp2Var) {
        return zp2Var.K.g(21).l.d() / this.e.d();
    }

    @Override // defpackage.t1
    public String f(boolean z) {
        int i = this.a;
        if (i == 691) {
            return App.X1(xz1.m6) + ": " + App.X1(xz1.Z5) + " > " + App.X1(xz1.b6) + " !";
        }
        if (i == 692) {
            return App.X1(xz1.m6) + ": " + App.X1(xz1.Z5) + " > " + App.X1(xz1.a6) + " !";
        }
        if (i != 693) {
            return null;
        }
        return App.X1(xz1.m6) + ": " + App.X1(xz1.g5) + " > " + App.X1(xz1.q0) + " !";
    }

    @Override // defpackage.t1
    public boolean i(zp2 zp2Var) {
        return zp2Var.K.g(21).l.d() >= this.e.d();
    }
}
