package defpackage;

import android.graphics.Bitmap;
import android.util.SparseArray;
import java.util.ArrayList;
import me.pou.app.App;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes3.dex */
public class ec1 extends il2 {
    public ec1(int i) {
        super(i);
    }

    private int e(int i) {
        return i % 1000;
    }

    public static il2 k(int i) {
        int i2 = i % 1000;
        return (i2 == 4 || i2 == 5) ? new ec1(i % 100000) : new ec1(i2);
    }

    @Override // defpackage.il2
    public ArrayList b() {
        int iA = a();
        int iG = g(e(iA));
        int i = 1;
        if (iG == 1) {
            ArrayList arrayList = new ArrayList();
            while (i <= 20) {
                arrayList.add(new hc1(this, jl2.a(iA, i, 3)));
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
                arrayList2.add(new hc1(this, jl2.a(iA, i, 5)));
                i++;
            }
            return arrayList2;
        }
        if (f(iA, 1) == 0 || f(iA, 2) == 0) {
            return null;
        }
        ArrayList arrayList3 = new ArrayList();
        while (i <= 20) {
            arrayList3.add(new hc1(this, jl2.a(iA, i, 7)));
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
                arrayList.add(new ec1(jl2.a(iA, i, 3)));
                i++;
            }
            return arrayList;
        }
        if (iG <= 2 || f(iA, 2) != 0) {
            return null;
        }
        ArrayList arrayList2 = new ArrayList();
        while (i <= 20) {
            arrayList2.add(new ec1(jl2.a(iA, i, 5)));
            i++;
        }
        return arrayList2;
    }

    public final int f(int i, int i2) {
        return i2 == 1 ? (i / 1000) % 100 : i2 == 2 ? (i / 100000) % 100 : i / 10000000;
    }

    public final int g(int i) {
        return (i == 4 || i == 5) ? 2 : 1;
    }

    public Bitmap h(fl2 fl2Var, SparseArray sparseArray, SparseArray sparseArray2) {
        int iC;
        hc1 hc1Var;
        int iA = a();
        int iE = e(iA);
        if (iA == iE) {
            iC = iA != 1 ? iA != 2 ? iA != 3 ? iA != 4 ? iA != 5 ? 0 : jl2.c(iA, 10, 14) : jl2.c(iA, 18, 1) : jl2.b(iA, 6) : jl2.b(iA, 16) : jl2.b(iA, 1);
        } else {
            int iF = f(iA, 1);
            int iF2 = f(iA, 2);
            if (iF2 == 0) {
                iF2 = iF == 1 ? 20 : 1;
            }
            if (g(iE) == 3) {
                int iF3 = f(iA, 3);
                if (iF3 == 0) {
                    iF3 = iF == 1 ? 20 : 1;
                }
                iC = jl2.d(iE, iF, iF2, iF3);
            } else {
                iC = jl2.c(iE, iF, iF2);
            }
        }
        if (iC == 0 || (hc1Var = (hc1) fl2Var.c(iC, sparseArray, sparseArray2)) == null) {
            return null;
        }
        return hc1Var.q(0.7f);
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
            return App.Y1("masks");
        }
        String strE = mw.e(iF);
        int iF2 = f(iA, 2);
        if (iF2 == 0) {
            return strE;
        }
        return strE + "-" + mw.e(iF2);
    }
}
