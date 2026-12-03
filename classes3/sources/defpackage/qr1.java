package defpackage;

import java.util.ArrayList;
import me.pou.app.App;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes3.dex */
public class qr1 extends il2 {
    public qr1(int i) {
        super(i);
    }

    private int e(int i) {
        return 100;
    }

    private int f(int i, int i2) {
        return i2 == 1 ? (i % 1000) - 100 : i2 == 2 ? (i / 1000) % 100 : i / 100000;
    }

    @Override // defpackage.il2
    public ArrayList b() {
        int iA = a();
        if (f(iA, 1) == 0 || f(iA, 2) == 0 || f(iA, 3) != 0) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        for (int i = 1; i <= 20; i++) {
            arrayList.add(new tr1(this, (100000 * i) + iA));
        }
        return arrayList;
    }

    @Override // defpackage.il2
    public ArrayList c() {
        int iA = a();
        int i = 1;
        if (f(iA, 1) == 0) {
            ArrayList arrayList = new ArrayList();
            while (i <= 20) {
                arrayList.add(new qr1(iA + i));
                i++;
            }
            return arrayList;
        }
        if (f(iA, 2) != 0) {
            return null;
        }
        ArrayList arrayList2 = new ArrayList();
        while (i <= 20) {
            arrayList2.add(new qr1((i * 1000) + iA));
            i++;
        }
        return arrayList2;
    }

    public String g() {
        int iA = a();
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

    public int h() {
        int iA = a();
        int iE = e(iA);
        if (iA == 100) {
            return tr1.o(iE, 6, 18, 12);
        }
        int iF = f(iA, 1);
        int iF2 = f(iA, 2);
        if (iF2 == 0) {
            iF2 = iF;
        }
        return tr1.o(iE, iF, iF2, iF);
    }

    public String i() {
        int iA = a();
        int iF = f(iA, 1);
        int iF2 = f(iA, 2);
        if (iF == 0) {
            return App.X1(xz1.n4);
        }
        if (iF == 0 || iF2 == 0) {
            return g();
        }
        return App.Y1(mw.f(iF)) + "-" + App.Y1(mw.f(iF2));
    }
}
