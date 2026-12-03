package defpackage;

import java.util.ArrayList;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes2.dex */
public class rs2 {
    public int[] a = new int[81];

    public final boolean a() {
        if (g()) {
            return true;
        }
        rs2 rs2VarB = b();
        while (!rs2VarB.g()) {
            boolean z = false;
            for (int i = 0; i < 9; i++) {
                for (int i2 = 0; i2 < 9; i2++) {
                    if (rs2VarB.h(i, i2) == 0) {
                        ArrayList arrayListF = rs2VarB.f(i, i2);
                        if (arrayListF.size() == 1) {
                            rs2VarB.o(((Integer) arrayListF.get((int) (Math.random() * arrayListF.size()))).intValue(), i, i2);
                            z = true;
                        }
                    }
                }
            }
            if (!z) {
                return false;
            }
        }
        return true;
    }

    public rs2 b() {
        rs2 rs2Var = new rs2();
        for (int i = 0; i < 9; i++) {
            for (int i2 = 0; i2 < 9; i2++) {
                rs2Var.o(h(i, i2), i, i2);
            }
        }
        return rs2Var;
    }

    public final void c() {
        for (int i = 0; i < 9; i++) {
            for (int i2 = 0; i2 < 9; i2++) {
                if (h(i, i2) == 0) {
                    ArrayList arrayListF = f(i, i2);
                    if (arrayListF.size() < 1) {
                        n();
                        c();
                        return;
                    }
                    o(((Integer) arrayListF.get((int) (Math.random() * arrayListF.size()))).intValue(), i, i2);
                }
            }
        }
    }

    public void d(float f) {
        c();
        m(1.0f - f);
    }

    public int e() {
        int i = 0;
        for (int i2 = 0; i2 < 9; i2++) {
            for (int i3 = 0; i3 < 9; i3++) {
                if (h(i2, i3) == 0) {
                    i++;
                }
            }
        }
        return i;
    }

    public final ArrayList f(int i, int i2) {
        if (i < 0 || i > 8 || i2 < 0 || i2 > 8) {
            return null;
        }
        int i3 = ((i2 / 3) * 3) + (i / 3);
        ArrayList arrayListK = k(i);
        ArrayList arrayListJ = j(i2);
        ArrayList arrayListI = i(i3);
        ArrayList arrayList = new ArrayList();
        for (int i4 = 1; i4 < 10; i4++) {
            if (!arrayListK.contains(Integer.valueOf(i4)) && !arrayListJ.contains(Integer.valueOf(i4)) && !arrayListI.contains(Integer.valueOf(i4))) {
                arrayList.add(Integer.valueOf(i4));
            }
        }
        arrayList.size();
        return arrayList;
    }

    public final boolean g() {
        for (int i = 0; i < 9; i++) {
            for (int i2 = 0; i2 < 9; i2++) {
                if (h(i, i2) == 0) {
                    return false;
                }
            }
        }
        return true;
    }

    public final int h(int i, int i2) {
        if (i < 0 || i > 9 || i2 < 0 || i2 > 9) {
            return 0;
        }
        return this.a[(i2 * 9) + i];
    }

    public final ArrayList i(int i) {
        if (i < 0 || i > 8) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        int i2 = (i % 3) * 3;
        int i3 = (i / 3) * 3;
        for (int i4 = 0; i4 < 3; i4++) {
            for (int i5 = 0; i5 < 3; i5++) {
                int i6 = i2 + i4;
                int i7 = i3 + i5;
                if (h(i6, i7) != 0) {
                    arrayList.add(Integer.valueOf(h(i6, i7)));
                }
            }
        }
        return arrayList;
    }

    public final ArrayList j(int i) {
        if (i < 0 || i > 8) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        for (int i2 = 0; i2 < 9; i2++) {
            if (h(i2, i) != 0) {
                arrayList.add(Integer.valueOf(h(i2, i)));
            }
        }
        return arrayList;
    }

    public final ArrayList k(int i) {
        if (i < 0 || i > 8) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        for (int i2 = 0; i2 < 9; i2++) {
            if (h(i, i2) != 0) {
                arrayList.add(Integer.valueOf(h(i, i2)));
            }
        }
        return arrayList;
    }

    public float l() {
        return (81 - e()) / 81.0f;
    }

    public final void m(float f) {
        while (true) {
            int i = 0;
            while (f > 1.0f - l() && i < 81) {
                i++;
                int iRandom = (int) (Math.random() * 9.0d);
                int iRandom2 = (int) (Math.random() * 9.0d);
                int iH = h(iRandom, iRandom2);
                if (iH != 0) {
                    o(0, iRandom, iRandom2);
                    if (!a()) {
                        o(iH, iRandom, iRandom2);
                    }
                }
            }
            return;
        }
    }

    public void n() {
        for (int i = 0; i < 9; i++) {
            for (int i2 = 0; i2 < 9; i2++) {
                o(0, i, i2);
            }
        }
    }

    public final void o(int i, int i2, int i3) {
        if (i2 < 0 || i2 > 8 || i3 < 0 || i3 > 8 || i < 0 || i > 9) {
            return;
        }
        this.a[(i3 * 9) + i2] = i;
    }

    public void p() {
        while (!g()) {
            boolean z = false;
            for (int i = 0; i < 9; i++) {
                for (int i2 = 0; i2 < 9; i2++) {
                    if (h(i, i2) == 0) {
                        ArrayList arrayListF = f(i, i2);
                        if (arrayListF.size() == 1) {
                            o(((Integer) arrayListF.get((int) (Math.random() * arrayListF.size()))).intValue(), i, i2);
                            z = true;
                        }
                    }
                }
            }
            if (!z) {
                return;
            }
        }
    }
}
