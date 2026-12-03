package defpackage;

import java.util.ArrayList;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes3.dex */
public class yt0 extends fl2 {
    public yt0() {
        super(11);
    }

    @Override // defpackage.fl2
    public int a(int i, int i2, int i3) {
        if (i3 >= 204 || i <= 200 || i > 212) {
            return i;
        }
        int i4 = 6;
        int i5 = 1;
        switch (i) {
            case 201:
                i4 = 1;
                i5 = 18;
                break;
            case 202:
                i5 = 6;
                i4 = 1;
                break;
            case 203:
                i4 = 1;
                i5 = 7;
                break;
            case 204:
                i4 = 1;
                i5 = 9;
                break;
            case 205:
                i4 = 1;
                i5 = 16;
                break;
            case 206:
                i4 = 1;
                i5 = 13;
                break;
            case 207:
                break;
            case 208:
                i4 = 7;
                break;
            case 209:
                i4 = 9;
                break;
            case 210:
                i4 = 16;
                break;
            case 211:
                i4 = 13;
                break;
            case 212:
                i4 = 18;
                break;
            default:
                i4 = 1;
                break;
        }
        return jl2.c(200, i4, i5);
    }

    @Override // defpackage.fl2
    public String g(int i, int i2) {
        return j();
    }

    @Override // defpackage.fl2
    public ArrayList h() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(new ot0(8000));
        arrayList.add(new ot0(100));
        arrayList.add(new ot0(500));
        arrayList.add(new ot0(600));
        arrayList.add(new ot0(620));
        arrayList.add(new ot0(650));
        arrayList.add(new ot0(580));
        arrayList.add(new ot0(740));
        arrayList.add(new ot0(900));
        arrayList.add(new ot0(200));
        arrayList.add(new ot0(210));
        arrayList.add(new ot0(3000));
        arrayList.add(new ot0(400));
        arrayList.add(new ot0(804));
        arrayList.add(new ot0(805));
        arrayList.add(new ot0(7000));
        return arrayList;
    }

    @Override // defpackage.fl2
    public ArrayList i() {
        return null;
    }

    @Override // defpackage.fl2
    public String j() {
        return "hats";
    }

    @Override // defpackage.fl2
    public il2 m(int i) {
        return ot0.o(i);
    }

    @Override // defpackage.fl2
    public boolean q(int i, int i2) {
        return i2 >= 197;
    }

    @Override // defpackage.fl2
    public boolean r() {
        return true;
    }
}
