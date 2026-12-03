package defpackage;

import android.graphics.Bitmap;
import android.util.SparseArray;
import java.util.ArrayList;
import java.util.Iterator;
import me.pou.app.App;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes3.dex */
public class jq2 extends il2 {
    public jq2(int i) {
        super(i);
    }

    private int e(int i) {
        return i % 1000;
    }

    private int f(int i, int i2) {
        int i3 = i / 1000;
        return i2 == 1 ? i3 % 100 : i2 == 2 ? (i3 / 1000) % 100 : i3 / 100000;
    }

    private String i(int i, int i2) {
        return (i2 == i || i2 == 0) ? i != 1000 ? (i == 3000 || i == 4000 || i == 5000) ? "countries" : "" : "shapes" : "";
    }

    public static boolean k(int i) {
        return i < 900;
    }

    @Override // defpackage.il2
    public ArrayList b() {
        ArrayList arrayList;
        int iA = a();
        int iE = e(iA);
        if (iE != 0 && k(iE) && f(iA, 1) == 0) {
            arrayList = new ArrayList();
            for (int i = 1; i <= 20; i++) {
                arrayList.add(new mq2(this, mq2.n(iA, i)));
            }
        } else {
            arrayList = null;
        }
        if (iA != 3000 && iA != 4000 && iA != 5000) {
            return arrayList;
        }
        ArrayList arrayList2 = new ArrayList();
        Iterator it = w20.b(iA != 4000 ? iA == 5000 ? 2 : 0 : 1).iterator();
        while (it.hasNext()) {
            arrayList2.add(new mq2(this, mq2.o(900, ((Integer) it.next()).intValue())));
        }
        return arrayList2;
    }

    @Override // defpackage.il2
    public ArrayList c() {
        if (a() != 1000) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        for (int i = 101; i <= 147; i++) {
            arrayList.add(new jq2(i));
        }
        return arrayList;
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x001f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public Bitmap g(fl2 fl2Var, SparseArray sparseArray, SparseArray sparseArray2) {
        int iO;
        int iA = a();
        int iE = e(iA);
        if (iE == iA || iE == 0) {
            iO = iA != 1000 ? iA != 3000 ? iA != 4000 ? iA != 5000 ? 0 : mq2.o(900, 2) : mq2.o(900, 23) : mq2.o(900, 7) : mq2.n(108, 1);
        }
        if (iO == 0) {
            iO = mq2.n(iE, 1);
        }
        mq2 mq2Var = (mq2) fl2Var.c(iO, sparseArray, sparseArray2);
        if (mq2Var != null) {
            return mq2Var.q();
        }
        return null;
    }

    public String h() {
        int iA = a();
        String strY1 = App.Y1(i(iA, e(iA)));
        if (iA == 3000) {
            return strY1 + " 1";
        }
        if (iA == 4000) {
            return strY1 + " 2";
        }
        if (iA != 5000) {
            return strY1;
        }
        return strY1 + " 3";
    }

    public String j() {
        String strH = h();
        return !strH.equals("") ? strH : App.X1(xz1.q5);
    }
}
