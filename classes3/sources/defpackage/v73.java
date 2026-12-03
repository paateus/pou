package defpackage;

import java.util.ArrayList;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes3.dex */
public class v73 extends fl2 {
    public v73() {
        super(18);
    }

    @Override // defpackage.fl2
    public int a(int i, int i2, int i3) {
        if (i3 >= 172) {
            return i;
        }
        int i4 = (i / 100) * 100;
        return ((i - i4) * 1000) + (i4 / 10);
    }

    @Override // defpackage.fl2
    public String g(int i, int i2) {
        return j();
    }

    @Override // defpackage.fl2
    public ArrayList h() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(new l73(10));
        arrayList.add(new l73(20));
        arrayList.add(new l73(30));
        arrayList.add(new l73(100));
        arrayList.add(new l73(40));
        arrayList.add(new l73(50));
        arrayList.add(new l73(60));
        arrayList.add(new l73(70));
        arrayList.add(new l73(80));
        arrayList.add(new l73(90));
        return arrayList;
    }

    @Override // defpackage.fl2
    public ArrayList i() {
        return null;
    }

    @Override // defpackage.fl2
    public String j() {
        return "wigs";
    }

    @Override // defpackage.fl2
    public il2 m(int i) {
        return new l73(i % 1000);
    }

    @Override // defpackage.fl2
    public boolean q(int i, int i2) {
        return i2 >= 172;
    }

    @Override // defpackage.fl2
    public boolean r() {
        return true;
    }
}
