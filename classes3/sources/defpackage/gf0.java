package defpackage;

import java.util.ArrayList;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes3.dex */
public class gf0 extends fl2 {
    public gf0() {
        super(7);
    }

    @Override // defpackage.fl2
    public String g(int i, int i2) {
        return j();
    }

    @Override // defpackage.fl2
    public ArrayList h() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(new we0(100));
        arrayList.add(new we0(200));
        return arrayList;
    }

    @Override // defpackage.fl2
    public ArrayList i() {
        return null;
    }

    @Override // defpackage.fl2
    public String j() {
        return "eyeliners";
    }

    @Override // defpackage.fl2
    public il2 m(int i) {
        return new we0((i / 100) * 100);
    }

    @Override // defpackage.fl2
    public boolean q(int i, int i2) {
        return i2 >= 166;
    }

    @Override // defpackage.fl2
    public boolean r() {
        return true;
    }
}
