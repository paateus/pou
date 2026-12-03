package defpackage;

import android.graphics.Bitmap;
import android.util.SparseArray;
import java.util.ArrayList;
import me.pou.app.App;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes3.dex */
public class an2 extends il2 {
    public an2(int i) {
        super(i);
    }

    private int e(int i) {
        return i % 1000;
    }

    private int f(int i, int i2) {
        return i2 == 1 ? (i / 1000) % 100 : i2 == 2 ? (i / 100000) % 100 : i / 10000000;
    }

    @Override // defpackage.il2
    public ArrayList b() {
        int iF;
        int iA = a();
        int iE = e(iA);
        int i = 1;
        if (iE == 1) {
            ArrayList arrayList = new ArrayList();
            while (i <= 20) {
                arrayList.add(new dn2(this, jl2.a(iA, i, 3)));
                i++;
            }
            return arrayList;
        }
        if ((iE != 2 && iE != 3 && iE != 4 && iE != 5) || (iF = f(iA, 1)) == 0 || f(iA, 2) != 0) {
            return null;
        }
        ArrayList arrayList2 = new ArrayList();
        while (i <= 20) {
            if (i != iF) {
                arrayList2.add(new dn2(this, jl2.a(iA, i, 5)));
            }
            i++;
        }
        return arrayList2;
    }

    @Override // defpackage.il2
    public ArrayList c() {
        int iA = a();
        if (e(iA) == 1 || f(iA, 1) != 0) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        for (int i = 1; i <= 20; i++) {
            arrayList.add(new an2(jl2.a(iA, i, 3)));
        }
        return arrayList;
    }

    public Bitmap g(fl2 fl2Var, SparseArray sparseArray, SparseArray sparseArray2) {
        int iC;
        dn2 dn2Var;
        int iA = a();
        int iE = e(iA);
        if (iA == iE) {
            iC = iA != 1 ? (iA == 2 || iA == 3 || iA == 4 || iA == 5) ? jl2.c(iA, 6, 3) : 0 : jl2.b(iA, 6);
        } else {
            int iF = f(iA, 1);
            int iF2 = f(iA, 2);
            if (iF2 == 0) {
                iF2 = iF != 18 ? 18 : 1;
            }
            iC = jl2.c(iE, iF, iF2);
        }
        if (iC == 0 || (dn2Var = (dn2) fl2Var.c(iC, sparseArray, sparseArray2)) == null) {
            return null;
        }
        return dn2Var.r(1.0f);
    }

    public String h() {
        int iA = a();
        int iF = f(iA, 1);
        if (iF == 0) {
            return "";
        }
        int iF2 = f(iA, 2);
        if (iF2 != 0) {
            iF = iF2;
        }
        return mw.e(iF);
    }

    public String i() {
        int iA = a();
        int iF = f(iA, 1);
        if (iF == 0) {
            return App.X1(xz1.q5);
        }
        String strE = mw.e(iF);
        int iF2 = f(iA, 2);
        if (iF2 == 0) {
            return strE;
        }
        return strE + "-" + mw.e(iF2);
    }
}
