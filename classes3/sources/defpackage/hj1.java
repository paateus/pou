package defpackage;

import java.util.ArrayList;
import me.pou.app.App;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes3.dex */
public class hj1 extends il2 {
    public hj1(int i) {
        super(i);
    }

    private String h(int i, int i2) {
        if (i == i2 || i2 == 0) {
            if (i == 4000) {
                return "chains";
            }
            switch (i) {
                case 400:
                case 401:
                case 402:
                case 403:
                    return "";
            }
        }
        return k(i, i2);
    }

    private String k(int i, int i2) {
        if (i == i2 || i2 == 0) {
            if (i == 100) {
                return "pearls";
            }
            if (i == 200) {
                return "Leis";
            }
            if (i == 300) {
                return "scarves";
            }
            if (i == 4000) {
                return "select_design";
            }
            switch (i) {
                case 400:
                case 401:
                case 402:
                case 403:
                    return "select_color";
            }
        }
        return mw.f(f(1, i));
    }

    @Override // defpackage.il2
    public ArrayList b() {
        int iA = a();
        int iE = e(iA);
        int i = 1;
        if (iE == 100) {
            ArrayList arrayList = new ArrayList();
            arrayList.add(new kj1(this, iE + 18));
            while (i <= 20) {
                if (i != 18) {
                    arrayList.add(new kj1(this, iE + i));
                }
                i++;
            }
            return arrayList;
        }
        if (iE == 200) {
            ArrayList arrayList2 = new ArrayList();
            while (i <= 6) {
                arrayList2.add(new kj1(this, iE + i));
                i++;
            }
            return arrayList2;
        }
        if (iE == 300) {
            int iF = f(1, iA);
            if (iF <= 0) {
                return null;
            }
            ArrayList arrayList3 = new ArrayList();
            arrayList3.add(new kj1(this, iA));
            while (i <= 20) {
                if (i != iF) {
                    arrayList3.add(new kj1(this, iA + i));
                }
                i++;
            }
            return arrayList3;
        }
        switch (iE) {
            case 400:
                ArrayList arrayList4 = new ArrayList();
                while (i <= 20) {
                    arrayList4.add(new kj1(this, (i * 1000) + iA));
                    i++;
                }
                return arrayList4;
            case 401:
            case 402:
            case 403:
                if (f(1, iA) <= 0) {
                    return null;
                }
                ArrayList arrayList5 = new ArrayList();
                while (i <= 20) {
                    arrayList5.add(new kj1(this, (100000 * i) + iA));
                    i++;
                }
                return arrayList5;
            default:
                return null;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x0047  */
    @Override // defpackage.il2
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public ArrayList c() {
        ArrayList arrayList;
        int iA = a();
        int iE = e(iA);
        if ((iA == iE || iE == 0) && iA == 4000) {
            arrayList = new ArrayList();
            arrayList.add(new hj1(400));
            arrayList.add(new hj1(401));
            arrayList.add(new hj1(402));
            arrayList.add(new hj1(403));
        } else {
            arrayList = null;
        }
        if (iE != 300) {
            switch (iE) {
                case 401:
                case 402:
                case 403:
                    if (f(1, iA) == 0) {
                        ArrayList arrayList2 = new ArrayList();
                        for (int i = 1; i <= 20; i++) {
                            arrayList2.add(new hj1((i * 1000) + iA));
                        }
                        return arrayList2;
                    }
                default:
                    return arrayList;
            }
        }
        return arrayList;
    }

    public int e(int i) {
        int i2 = i % 1000;
        return i2 < 400 ? (i2 / 100) * 100 : i2;
    }

    public int f(int i, int i2) {
        int i3 = i2 % 1000;
        if (i3 < 400) {
            if (i3 >= 300) {
                return i == 1 ? i2 / 1000 : i2 % 100;
            }
            if (i == 1) {
                return i2 % 100;
            }
        }
        return i == 1 ? (i2 / 1000) % 100 : i == 2 ? (i2 / 100000) % 100 : i2 / 10000000;
    }

    public String g() {
        int iA = a();
        return App.Y1(h(iA, e(iA)));
    }

    public int i() {
        int iA = a();
        int iE = e(iA);
        if (iA == iE || iE == 0) {
            if (iA == 100) {
                return iE + 18;
            }
            if (iA == 200) {
                return iE + 3;
            }
            if (iA == 300) {
                return kj1.c(iE, 6, 18);
            }
            if (iA == 4000) {
                return kj1.c(401, 3, 18);
            }
            switch (iA) {
                case 400:
                    return kj1.b(400, 15);
                case 401:
                    return kj1.c(iE, 10, 3);
                case 402:
                    return kj1.c(iE, 18, 8);
                case 403:
                    return kj1.c(iE, 4, 4);
            }
        }
        if (iE == 300) {
            return iA;
        }
        int iF = f(1, iA);
        return kj1.c(iE, iF, iF);
    }

    public String j() {
        int iA = a();
        return App.Y1(k(iA, e(iA)));
    }
}
