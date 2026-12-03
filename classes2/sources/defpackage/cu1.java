package defpackage;

import android.util.SparseArray;
import me.pou.app.App;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes2.dex */
public class cu1 extends t1 {
    public c62 e;

    public cu1(int i, int i2, int i3) {
        super(i, 560, i3);
        this.e = new c62(i2);
    }

    @Override // defpackage.t1
    public void a(zp2 zp2Var, g33 g33Var) {
        if (this.a == 565) {
            SparseArray sparseArray = new SparseArray();
            SparseArray sparseArray2 = new SparseArray();
            zp2Var.W.j(511, sparseArray, sparseArray2).p(zp2Var, g33Var);
            zp2Var.W.j(512, sparseArray, sparseArray2).p(zp2Var, g33Var);
        }
    }

    @Override // defpackage.t1
    public String d() {
        return App.X1(xz1.R6).replace("#", "" + this.e.d()).replace("@", "Pou Sounds");
    }

    @Override // defpackage.t1
    public float e(zp2 zp2Var) {
        return zp2Var.K.g(6).l.d() / this.e.d();
    }

    @Override // defpackage.t1
    public String f(boolean z) {
        if (this.a != 565) {
            return null;
        }
        return App.X1(xz1.m6) + ": " + App.X1(xz1.V3) + " > " + App.X1(xz1.t) + " !";
    }

    @Override // defpackage.t1
    public boolean i(zp2 zp2Var) {
        return zp2Var.K.g(6).l.d() >= this.e.d();
    }
}
