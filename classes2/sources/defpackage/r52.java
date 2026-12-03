package defpackage;

import me.pou.app.App;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes2.dex */
public class r52 extends t1 {
    public c62 e;

    public r52(int i, int i2, int i3) {
        super(i, 550, i3);
        this.e = new c62(i2);
    }

    @Override // defpackage.t1
    public void a(zp2 zp2Var, g33 g33Var) {
        if (this.a == 555) {
            zp2Var.N.i(15).p(zp2Var, g33Var);
        }
    }

    @Override // defpackage.t1
    public String d() {
        return App.X1(xz1.Y5).replace("#", "" + this.e.d()).replace("@", "Sad Tap");
    }

    @Override // defpackage.t1
    public float e(zp2 zp2Var) {
        return zp2Var.K.g(5).l.d() / this.e.d();
    }

    @Override // defpackage.t1
    public String f(boolean z) {
        if (this.a != 555) {
            return null;
        }
        return App.X1(xz1.m6) + ": " + App.X1(xz1.E) + " > " + App.X1(xz1.x) + " !";
    }

    @Override // defpackage.t1
    public boolean i(zp2 zp2Var) {
        return zp2Var.K.g(5).l.d() >= this.e.d();
    }
}
