package defpackage;

import java.util.ArrayList;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes3.dex */
public class uk2 extends fl2 {
    public uk2() {
        super(44);
    }

    @Override // defpackage.fl2
    public String g(int i, int i2) {
        return j();
    }

    @Override // defpackage.fl2
    public ArrayList h() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(new qk2(60));
        arrayList.add(new qk2(61));
        arrayList.add(new qk2(40));
        arrayList.add(new qk2(10));
        arrayList.add(new qk2(50));
        arrayList.add(new qk2(20));
        arrayList.add(new qk2(70));
        arrayList.add(new qk2(30));
        return arrayList;
    }

    @Override // defpackage.fl2
    public ArrayList i() {
        return null;
    }

    @Override // defpackage.fl2
    public String j() {
        return "shoes";
    }

    @Override // defpackage.fl2
    public il2 m(int i) {
        return tk2.G(i % 1000) == 2 ? new qk2(i % 100000) : new qk2(i % 10000000);
    }

    @Override // defpackage.fl2
    public boolean q(int i, int i2) {
        return true;
    }

    @Override // defpackage.fl2
    public boolean r() {
        return true;
    }
}
