package defpackage;

import java.util.ArrayList;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes3.dex */
public class rj1 extends fl2 {
    public rj1() {
        super(30);
    }

    @Override // defpackage.fl2
    public String g(int i, int i2) {
        return j();
    }

    @Override // defpackage.fl2
    public ArrayList h() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(new hj1(300));
        arrayList.add(new hj1(4000));
        arrayList.add(new hj1(200));
        arrayList.add(new hj1(100));
        return arrayList;
    }

    @Override // defpackage.fl2
    public ArrayList i() {
        return null;
    }

    @Override // defpackage.fl2
    public String j() {
        return "neckwears";
    }

    @Override // defpackage.fl2
    public il2 m(int i) {
        int i2 = i % 1000;
        if (i2 < 400) {
            return new hj1((i / 100) * 100);
        }
        switch (i2) {
            case 400:
                return new hj1(i2);
            case 401:
            case 402:
            case 403:
                return new hj1(i % 100000);
            default:
                return null;
        }
    }

    @Override // defpackage.fl2
    public boolean q(int i, int i2) {
        return i2 >= 186;
    }

    @Override // defpackage.fl2
    public boolean r() {
        return true;
    }
}
