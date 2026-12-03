package defpackage;

import me.pou.app.App;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes2.dex */
public class fw extends t1 {
    public c62 e;

    public fw(int i, int i2, int i3) {
        super(i, 530, i3);
        this.e = new c62(i2);
    }

    @Override // defpackage.t1
    public void a(zp2 zp2Var, g33 g33Var) {
        if (this.a == 535) {
            zp2Var.N.i(8).p(zp2Var, g33Var);
        }
    }

    @Override // defpackage.t1
    public String d() {
        return App.X1(xz1.j5).replace("#", "" + this.e.d()).replace("@", "Color Match");
    }

    @Override // defpackage.t1
    public float e(zp2 zp2Var) {
        return zp2Var.K.g(4).l.d() / this.e.d();
    }

    @Override // defpackage.t1
    public String f(boolean z) {
        if (this.a != 535) {
            return null;
        }
        return App.X1(xz1.m6) + ": " + App.X1(xz1.E) + " > " + App.X1(xz1.E6) + " !";
    }

    @Override // defpackage.t1
    public boolean i(zp2 zp2Var) {
        return zp2Var.K.g(4).l.d() >= this.e.d();
    }
}
