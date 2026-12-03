package defpackage;

import java.util.ArrayList;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes3.dex */
public class lu0 extends fl2 {
    public lu0() {
        super(10);
    }

    @Override // defpackage.fl2
    public String g(int i, int i2) {
        return j();
    }

    @Override // defpackage.fl2
    public ArrayList h() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(new bu0(1));
        arrayList.add(new bu0(2));
        arrayList.add(new bu0(3));
        arrayList.add(new bu0(4));
        arrayList.add(new bu0(5));
        return arrayList;
    }

    @Override // defpackage.fl2
    public ArrayList i() {
        return null;
    }

    @Override // defpackage.fl2
    public String j() {
        return "hedban";
    }

    @Override // defpackage.fl2
    public il2 m(int i) {
        return new bu0(i % 1000);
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
