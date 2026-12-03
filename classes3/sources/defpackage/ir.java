package defpackage;

import java.util.ArrayList;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes3.dex */
public class ir extends fl2 {
    public ir() {
        super(35);
    }

    @Override // defpackage.fl2
    public String g(int i, int i2) {
        return j();
    }

    @Override // defpackage.fl2
    public ArrayList h() {
        ArrayList arrayList = new ArrayList();
        for (int i = 101; i <= 108; i++) {
            arrayList.add(new dr(i));
        }
        for (int i2 = 201; i2 <= 208; i2++) {
            arrayList.add(new dr(i2));
        }
        return arrayList;
    }

    @Override // defpackage.fl2
    public ArrayList i() {
        return null;
    }

    @Override // defpackage.fl2
    public String j() {
        return "carWhl";
    }

    @Override // defpackage.fl2
    public il2 m(int i) {
        return new dr(cr.u(i));
    }

    @Override // defpackage.fl2
    public boolean q(int i, int i2) {
        return i2 >= 158;
    }

    @Override // defpackage.fl2
    public boolean r() {
        return true;
    }
}
