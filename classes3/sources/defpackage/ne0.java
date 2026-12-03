package defpackage;

import java.util.ArrayList;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes3.dex */
public class ne0 extends fl2 {
    public ne0() {
        super(6);
    }

    @Override // defpackage.fl2
    public String g(int i, int i2) {
        return j();
    }

    @Override // defpackage.fl2
    public ArrayList h() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(new je0(100));
        arrayList.add(new je0(200));
        arrayList.add(new je0(300));
        return arrayList;
    }

    @Override // defpackage.fl2
    public ArrayList i() {
        return null;
    }

    @Override // defpackage.fl2
    public String j() {
        return "eyelashes";
    }

    @Override // defpackage.fl2
    public il2 m(int i) {
        return new je0((i / 100) * 100);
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
