package defpackage;

import java.util.ArrayList;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes3.dex */
public class gj0 extends fl2 {
    public gj0() {
        super(8);
    }

    @Override // defpackage.fl2
    public int a(int i, int i2, int i3) {
        if (i3 < 202) {
            if (i == 161) {
                return 156;
            }
            if (i == 144) {
                return 157;
            }
            if (i == 202) {
                return 154;
            }
            if (i == 203) {
                return 155;
            }
        }
        return i;
    }

    @Override // defpackage.fl2
    public String g(int i, int i2) {
        return j();
    }

    @Override // defpackage.fl2
    public ArrayList h() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(new aj0(600));
        arrayList.add(new aj0(100));
        arrayList.add(new aj0(150));
        arrayList.add(new aj0(200));
        arrayList.add(new aj0(300));
        arrayList.add(new aj0(350));
        arrayList.add(new aj0(700));
        arrayList.add(new aj0(400));
        arrayList.add(new aj0(450));
        arrayList.add(new aj0(120));
        arrayList.add(new aj0(500));
        return arrayList;
    }

    @Override // defpackage.fl2
    public ArrayList i() {
        return null;
    }

    @Override // defpackage.fl2
    public String j() {
        return "food";
    }

    @Override // defpackage.fl2
    public il2 m(int i) {
        int i2 = 700;
        if (i <= 700) {
            i2 = 600;
            if (i <= 600) {
                i2 = 500;
                if (i <= 500) {
                    i2 = 450;
                    if (i <= 450) {
                        i2 = 400;
                        if (i <= 400) {
                            i2 = 350;
                            if (i <= 350) {
                                i2 = 300;
                                if (i <= 300) {
                                    i2 = 200;
                                    if (i <= 200) {
                                        i2 = 150;
                                        if (i <= 150) {
                                            i2 = 120;
                                            if (i <= 120) {
                                                i2 = 100;
                                                if (i <= 100) {
                                                    i2 = 0;
                                                }
                                            }
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
            }
        }
        return new aj0(i2);
    }
}
