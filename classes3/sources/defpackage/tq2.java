package defpackage;

import java.util.ArrayList;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes3.dex */
public class tq2 extends fl2 {
    public tq2() {
        super(21);
    }

    @Override // defpackage.fl2
    public String g(int i, int i2) {
        return j();
    }

    @Override // defpackage.fl2
    public ArrayList h() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(new jq2(1000));
        arrayList.add(new jq2(3000));
        arrayList.add(new jq2(4000));
        arrayList.add(new jq2(5000));
        return arrayList;
    }

    @Override // defpackage.fl2
    public ArrayList i() {
        return null;
    }

    @Override // defpackage.fl2
    public String j() {
        return "stickers";
    }

    @Override // defpackage.fl2
    public il2 m(int i) {
        int i2 = i % 1000;
        if (i2 == 900) {
            int iC = w20.c(i / 1000);
            i2 = iC != 0 ? iC != 1 ? 5000 : 4000 : 3000;
        }
        return new jq2(i2);
    }

    @Override // defpackage.fl2
    public boolean q(int i, int i2) {
        return i2 >= 187;
    }

    @Override // defpackage.fl2
    public boolean r() {
        return true;
    }
}
