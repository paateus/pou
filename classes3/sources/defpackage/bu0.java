package defpackage;

import android.graphics.Bitmap;
import android.util.SparseArray;
import java.util.ArrayList;
import me.pou.app.App;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes3.dex */
public class bu0 extends il2 {
    public bu0(int i) {
        super(i);
    }

    private int e(int i) {
        return i % 1000;
    }

    private int f(int i, int i2) {
        return i2 == 1 ? (i / 1000) % 100 : i2 == 2 ? (i / 100000) % 100 : i / 10000000;
    }

    private int g(int i) {
        return (i == 3 || i == 4 || i == 5) ? 2 : 1;
    }

    @Override // defpackage.il2
    public ArrayList b() {
        int iA = a();
        int iG = g(e(iA));
        int i = 1;
        if (iG == 1) {
            ArrayList arrayList = new ArrayList();
            while (i <= 20) {
                arrayList.add(new eu0(this, jl2.a(iA, i, 3)));
                i++;
            }
            return arrayList;
        }
        if (iG == 2) {
            if (f(iA, 1) == 0) {
                return null;
            }
            ArrayList arrayList2 = new ArrayList();
            while (i <= 20) {
                arrayList2.add(new eu0(this, jl2.a(iA, i, 5)));
                i++;
            }
            return arrayList2;
        }
        if (f(iA, 1) == 0 || f(iA, 2) == 0) {
            return null;
        }
        ArrayList arrayList3 = new ArrayList();
        while (i <= 20) {
            arrayList3.add(new eu0(this, jl2.a(iA, i, 7)));
            i++;
        }
        return arrayList3;
    }

    @Override // defpackage.il2
    public ArrayList c() {
        int iA = a();
        int iG = g(e(iA));
        int i = 1;
        if (iG <= 1) {
            return null;
        }
        if (f(iA, 1) == 0) {
            ArrayList arrayList = new ArrayList();
            while (i <= 20) {
                arrayList.add(new bu0(jl2.a(iA, i, 3)));
                i++;
            }
            return arrayList;
        }
        if (iG <= 2 || f(iA, 2) != 0) {
            return null;
        }
        ArrayList arrayList2 = new ArrayList();
        while (i <= 20) {
            arrayList2.add(new bu0(jl2.a(iA, i, 5)));
            i++;
        }
        return arrayList2;
    }

    public Bitmap h(fl2 fl2Var, SparseArray sparseArray, SparseArray sparseArray2) {
        int iD;
        eu0 eu0Var;
        int iA = a();
        int iE = e(iA);
        if (iA == iE) {
            iD = iA != 1 ? iA != 2 ? iA != 3 ? iA != 4 ? iA != 5 ? 0 : jl2.c(iA, 12, 8) : jl2.c(iA, 4, 7) : jl2.c(iA, 12, 14) : jl2.b(iA, 5) : jl2.b(iA, 6);
        } else {
            int iF = f(iA, 1);
            int iF2 = f(iA, 2);
            if (iF2 == 0) {
                iF2 = iF;
            }
            iD = g(iE) == 3 ? jl2.d(iE, iF, iF2, iF2) : jl2.c(iE, iF, iF2);
        }
        if (iD == 0 || (eu0Var = (eu0) fl2Var.c(iD, sparseArray, sparseArray2)) == null) {
            return null;
        }
        return eu0Var.q(true);
    }

    public String i() {
        int iA = a();
        if (iA == e(iA)) {
            return "";
        }
        int iF = f(iA, 1);
        int iF2 = f(iA, 2);
        if (iF == 0) {
            return "";
        }
        if (iF2 != 0) {
            iF = iF2;
        }
        return mw.e(iF);
    }

    public String j() {
        int iA = a();
        int iF = f(iA, 1);
        if (iF == 0) {
            return App.Y1("select_color");
        }
        String strE = mw.e(iF);
        int iF2 = f(iA, 2);
        if (iF2 == 0) {
            return strE;
        }
        return strE + "-" + mw.e(iF2);
    }
}
