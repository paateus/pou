package defpackage;

import java.util.ArrayList;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes3.dex */
public class ud0 extends il2 {
    public ud0(int i) {
        super(i);
    }

    public static boolean i(int i) {
        return i == 31;
    }

    @Override // defpackage.il2
    public ArrayList b() {
        int iA = a();
        if (iA != 31) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        for (int i = 1; i <= 20; i++) {
            arrayList.add(new xd0(this, (i * 1000) + iA));
        }
        return arrayList;
    }

    @Override // defpackage.il2
    public ArrayList c() {
        int iA = a();
        if (i(iA)) {
            return null;
        }
        if (iA == 3000) {
            ArrayList arrayList = new ArrayList();
            arrayList.add(new ud0(30));
            arrayList.add(new ud0(31));
            return arrayList;
        }
        ArrayList arrayList2 = new ArrayList();
        for (int i = 1; i <= 20; i++) {
            arrayList2.add(new he0((i * 1000) + iA));
        }
        return arrayList2;
    }

    public String e() {
        int iA = a();
        return iA != 10 ? iA != 20 ? iA != 40 ? iA != 50 ? iA != 60 ? iA != 3000 ? iA != 30 ? iA != 31 ? "" : "Grills" : "Regular" : "Flashy" : "Lovely" : "Smarty" : "Nerdy" : "Sporty" : "Classy";
    }

    public int f() {
        int iA = a();
        if (iA == 10) {
            return 13;
        }
        if (iA == 20) {
            return 3;
        }
        if (iA == 40) {
            return 16;
        }
        if (iA == 50) {
            return 5;
        }
        if (iA == 60) {
            return 6;
        }
        if (iA == 3000) {
            return 8;
        }
        if (iA != 30) {
            return iA != 31 ? 1 : 4;
        }
        return 12;
    }

    public int g() {
        int iA = a();
        int iF = f() * 1000;
        return iA != 3000 ? iF + iA : iF + 30;
    }

    public int h() {
        int iA = a() % 1000;
        if (iA != 20) {
            return (iA == 30 || iA == 31) ? 130 : 110;
        }
        return 120;
    }
}
