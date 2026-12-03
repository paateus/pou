package defpackage;

import android.util.SparseArray;
import java.util.ArrayList;
import me.pou.app.App;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes2.dex */
public class j90 extends t1 {
    public c62 e;

    public j90(int i, int i2, int i3) {
        super(i, 120, i3);
        this.e = new c62(i2);
    }

    @Override // defpackage.t1
    public void a(zp2 zp2Var, g33 g33Var) {
        if (this.a != 121) {
            return;
        }
        SparseArray sparseArray = new SparseArray();
        SparseArray sparseArray2 = new SparseArray();
        zp2Var.F.j(421, sparseArray, sparseArray2).p(zp2Var, g33Var);
        zp2Var.F.j(422, sparseArray, sparseArray2).p(zp2Var, g33Var);
        zp2Var.F.j(423, sparseArray, sparseArray2).p(zp2Var, g33Var);
    }

    @Override // defpackage.t1
    public String d() {
        boolean z = this.a == 121;
        String strReplace = App.X1(z ? xz1.C0 : xz1.D0).replace("@", App.X1(xz1.v1));
        if (z) {
            return strReplace;
        }
        return strReplace.replace("#", this.e.d() + "");
    }

    @Override // defpackage.t1
    public float e(zp2 zp2Var) {
        int iD = this.e.d();
        ArrayList arrayListB = new aj0(300).b();
        int size = arrayListB.size();
        int iMin = 0;
        int i = 0;
        while (i < size) {
            Object obj = arrayListB.get(i);
            i++;
            iMin += Math.min(((i2) zp2Var.F.h((jl2) obj)).h.d(), iD);
        }
        return iMin / (iD * arrayListB.size());
    }

    @Override // defpackage.t1
    public String f(boolean z) {
        if (this.a != 121) {
            return null;
        }
        return App.X1(xz1.m6) + ": " + App.X1(xz1.m1) + " > " + App.X1(xz1.X5) + " !";
    }

    @Override // defpackage.t1
    public boolean i(zp2 zp2Var) {
        int iD = this.e.d();
        ArrayList arrayListB = new aj0(300).b();
        int size = arrayListB.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayListB.get(i);
            i++;
            if (((i2) zp2Var.F.h((jl2) obj)).h.d() < iD) {
                return false;
            }
        }
        return true;
    }
}
