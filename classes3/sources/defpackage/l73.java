package defpackage;

import android.graphics.Bitmap;
import android.util.SparseArray;
import java.util.ArrayList;
import me.pou.app.App;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes3.dex */
public class l73 extends il2 {
    public l73(int i) {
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
        int iA = a();
        int i = 1;
        if (e(iA) != 100) {
            ArrayList arrayList = new ArrayList();
            while (i <= 20) {
                arrayList.add(new o73(this, jl2.a(iA, i, 3)));
                i++;
            }
            return arrayList;
        }
        if (f(iA, 1) == 0 || f(iA, 2) == 0 || f(iA, 3) != 0) {
            return null;
        }
        ArrayList arrayList2 = new ArrayList();
        while (i <= 20) {
            arrayList2.add(new o73(this, jl2.a(iA, i, 7)));
            i++;
        }
        return arrayList2;
    }

    @Override // defpackage.il2
    public ArrayList c() {
        int iA = a();
        if (e(iA) != 100) {
            return null;
        }
        int i = 1;
        if (f(iA, 1) == 0) {
            ArrayList arrayList = new ArrayList();
            while (i <= 20) {
                arrayList.add(new l73(jl2.a(iA, i, 3)));
                i++;
            }
            return arrayList;
        }
        if (f(iA, 2) != 0) {
            return null;
        }
        ArrayList arrayList2 = new ArrayList();
        while (i <= 20) {
            arrayList2.add(new l73(jl2.a(iA, i, 5)));
            i++;
        }
        return arrayList2;
    }

    public Bitmap g(fl2 fl2Var, SparseArray sparseArray, SparseArray sparseArray2) {
        int iA = a();
        int iE = e(iA);
        if (iA == iE) {
            return n23.t("wigs/c" + iE + ".png");
        }
        int iF = f(iA, 1);
        int iF2 = f(iA, 2);
        if (iF2 == 0) {
            iF2 = iF;
        }
        o73 o73Var = (o73) fl2Var.c((10000000 * iF) + (iF2 * 100000) + (iF * 1000) + iE, sparseArray, sparseArray2);
        if (o73Var != null) {
            return o73Var.q(true);
        }
        return null;
    }

    public String h() {
        int iA = a();
        if (iA == 10) {
            return "Punk";
        }
        if (iA == 20) {
            return "Zoufy";
        }
        if (iA == 30) {
            return "Ooga";
        }
        if (iA == 40) {
            return "Bieber";
        }
        if (iA == 50) {
            return "Pretty";
        }
        if (iA == 60) {
            return "Wavy";
        }
        if (iA == 70) {
            return "Afro";
        }
        if (iA == 80) {
            return "Mohawk";
        }
        if (iA == 90) {
            return "Sasuke";
        }
        if (iA == 100) {
            return "Ponytail";
        }
        int iF = f(iA, 1);
        int iF2 = f(iA, 2);
        if (iF == 0) {
            return "";
        }
        if (iF2 != 0) {
            iF = iF2;
        }
        return App.Y1(mw.f(iF));
    }

    public String i() {
        int iA = a();
        int iF = f(iA, 1);
        int iF2 = f(iA, 2);
        if (iF == 0 || iF2 == 0) {
            return h();
        }
        return mw.e(iF) + "-" + mw.e(iF2);
    }
}
