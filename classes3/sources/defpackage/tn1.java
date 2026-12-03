package defpackage;

import java.util.ArrayList;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes3.dex */
public class tn1 extends fl2 {
    public tn1() {
        super(15);
    }

    @Override // defpackage.fl2
    public int a(int i, int i2, int i3) {
        return jn1.e(i, i2, i3);
    }

    @Override // defpackage.fl2
    public String g(int i, int i2) {
        return i < 2 ? "costumes" : j();
    }

    @Override // defpackage.fl2
    public ArrayList h() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(new jn1(8000));
        arrayList.add(new jn1(820));
        arrayList.add(new jn1(2000));
        arrayList.add(new jn1(100));
        arrayList.add(new jn1(48000));
        arrayList.add(new jn1(120));
        arrayList.add(new jn1(860));
        arrayList.add(new jn1(3000));
        arrayList.add(new jn1(5001));
        arrayList.add(new jn1(5002));
        return arrayList;
    }

    @Override // defpackage.fl2
    public ArrayList i() {
        return null;
    }

    @Override // defpackage.fl2
    public String j() {
        return "outfits";
    }

    @Override // defpackage.fl2
    public il2 m(int i) {
        return jn1.r(i);
    }

    @Override // defpackage.fl2
    public boolean q(int i, int i2) {
        return i2 >= 159;
    }

    @Override // defpackage.fl2
    public boolean r() {
        return true;
    }
}
