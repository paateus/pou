package defpackage;

import java.util.ArrayList;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes3.dex */
public class c80 extends fl2 {
    public c80() {
        super(37);
    }

    @Override // defpackage.fl2
    public String g(int i, int i2) {
        return j();
    }

    @Override // defpackage.fl2
    public ArrayList h() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(new u70(10));
        arrayList.add(new u70(11));
        arrayList.add(new u70(20));
        arrayList.add(new u70(21));
        arrayList.add(new u70(30));
        arrayList.add(new u70(31));
        arrayList.add(new u70(40));
        return arrayList;
    }

    @Override // defpackage.fl2
    public ArrayList i() {
        return null;
    }

    @Override // defpackage.fl2
    public String j() {
        return "doors";
    }

    @Override // defpackage.fl2
    public il2 m(int i) {
        return new u70(t70.u(i));
    }

    @Override // defpackage.fl2
    public boolean q(int i, int i2) {
        return i2 >= 160;
    }

    @Override // defpackage.fl2
    public boolean r() {
        return true;
    }
}
