package defpackage;

import java.util.ArrayList;
import me.pou.app.App;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes2.dex */
public class f90 extends t1 {
    public c62 e;

    public f90(int i, int i2, int i3) {
        super(i, 170, i3);
        this.e = new c62(i2);
    }

    @Override // defpackage.t1
    public void a(zp2 zp2Var, g33 g33Var) {
        if (this.a == 173) {
            zp2Var.c0.f(401).k = false;
        }
    }

    @Override // defpackage.t1
    public String d() {
        boolean z = this.a == 171;
        String strReplace = App.X1(z ? xz1.C0 : xz1.D0).replace("@", App.X1(xz1.K));
        if (z) {
            return strReplace;
        }
        return strReplace.replace("#", this.e.d() + "");
    }

    @Override // defpackage.t1
    public float e(zp2 zp2Var) {
        int iD = this.e.d();
        ArrayList arrayListB = new aj0(100).b();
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
        if (this.a != 173) {
            return null;
        }
        return App.X1(xz1.m6) + ": " + App.X1(xz1.g5) + " > " + App.X1(xz1.K) + " !";
    }

    @Override // defpackage.t1
    public boolean i(zp2 zp2Var) {
        int iD = this.e.d();
        ArrayList arrayListB = new aj0(100).b();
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
