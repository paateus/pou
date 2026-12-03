package defpackage;

import java.util.ArrayList;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes3.dex */
public class jn2 extends fl2 {
    public jn2() {
        super(47);
    }

    @Override // defpackage.fl2
    public String g(int i, int i2) {
        return j();
    }

    @Override // defpackage.fl2
    public ArrayList h() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(new an2(1));
        arrayList.add(new an2(2));
        arrayList.add(new an2(3));
        arrayList.add(new an2(4));
        arrayList.add(new an2(5));
        return arrayList;
    }

    @Override // defpackage.fl2
    public ArrayList i() {
        return null;
    }

    @Override // defpackage.fl2
    public String j() {
        return "sktbWl";
    }

    @Override // defpackage.fl2
    public il2 m(int i) {
        int i2 = i % 1000;
        return (i2 == 2 || i2 == 3 || i2 == 4 || i2 == 5) ? new an2(i % 100000) : new an2(i2);
    }

    @Override // defpackage.fl2
    public boolean q(int i, int i2) {
        return r();
    }

    @Override // defpackage.fl2
    public boolean r() {
        return true;
    }
}
