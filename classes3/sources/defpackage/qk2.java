package defpackage;

import java.util.ArrayList;
import me.pou.app.App;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes3.dex */
public class qk2 extends il2 {
    public qk2(int i) {
        super(i);
    }

    private int e(int i) {
        return i % 1000;
    }

    @Override // defpackage.il2
    public ArrayList b() {
        int iA = a();
        int iG = tk2.G(e(iA));
        int i = 1;
        if (iG == 2) {
            if (g(iA) == 0 || h(iA) != 0) {
                return null;
            }
            ArrayList arrayList = new ArrayList();
            while (i <= 20) {
                arrayList.add(new tk2(this, (100000 * i) + iA));
                i++;
            }
            return arrayList;
        }
        if (iG != 3 || g(iA) == 0 || h(iA) == 0 || f(iA) != 0) {
            return null;
        }
        ArrayList arrayList2 = new ArrayList();
        arrayList2.add(new tk2(this, 180000000 + iA));
        while (i <= 20) {
            if (i != 18) {
                arrayList2.add(new tk2(this, (10000000 * i) + iA));
            }
            i++;
        }
        return arrayList2;
    }

    @Override // defpackage.il2
    public ArrayList c() {
        int iA = a();
        int iE = e(iA);
        int i = 1;
        if (g(iA) == 0) {
            ArrayList arrayList = new ArrayList();
            while (i <= 20) {
                arrayList.add(new qk2((i * 1000) + iA));
                i++;
            }
            return arrayList;
        }
        if (h(iA) != 0 || tk2.G(iE) <= 2) {
            return null;
        }
        ArrayList arrayList2 = new ArrayList();
        while (i <= 20) {
            arrayList2.add(new qk2((100000 * i) + iA));
            i++;
        }
        return arrayList2;
    }

    public final int f(int i) {
        return i / 10000000;
    }

    public final int g(int i) {
        return (i / 1000) % 100;
    }

    public final int h(int i) {
        return (i / 100000) % 100;
    }

    public String i() {
        int iA = a();
        int iG = g(iA);
        int iH = h(iA);
        if (iG == 0) {
            return "";
        }
        if (iH != 0) {
            iG = iH;
        }
        return App.Y1(mw.f(iG));
    }

    public int j() {
        int iA = a();
        int iE = e(iA);
        if (iA == 10) {
            return tk2.u(iE, 18, 6, 18);
        }
        if (iA == 20) {
            return tk2.u(iE, 5, 18, 3);
        }
        if (iA == 30) {
            return tk2.u(iE, 2, 16, 16);
        }
        if (iA == 40) {
            return tk2.t(iE, 15, 12);
        }
        if (iA == 50) {
            return tk2.t(iE, 18, 19);
        }
        if (iA == 70) {
            return tk2.t(iE, 3, 8);
        }
        if (iA == 60) {
            return tk2.u(iE, 6, 18, 18);
        }
        if (iA == 61) {
            return tk2.u(iE, 16, 3, 13);
        }
        int iG = g(iA);
        int iH = h(iA);
        if (iH == 0) {
            iH = iG;
        }
        return tk2.G(iE) == 2 ? tk2.t(iE, iG, iH) : tk2.u(iE, iG, iH, 18);
    }

    public String k() {
        int iA = a();
        int iG = g(iA);
        int iH = h(iA);
        if (iG == 0) {
            return App.X1(xz1.q5);
        }
        if (iG == 0 || iH == 0) {
            return i();
        }
        return App.Y1(mw.f(iG)) + "-" + App.Y1(mw.f(iH));
    }
}
