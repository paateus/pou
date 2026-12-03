package defpackage;

import java.util.ArrayList;
import org.chromium.net.NetworkException;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes3.dex */
public class vm2 extends fl2 {
    public vm2() {
        super(46);
    }

    @Override // defpackage.fl2
    public String g(int i, int i2) {
        return j();
    }

    @Override // defpackage.fl2
    public ArrayList h() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(new mm2(1));
        arrayList.add(new mm2(2));
        arrayList.add(new mm2(3));
        arrayList.add(new mm2(4));
        arrayList.add(new mm2(5));
        arrayList.add(new mm2(6));
        arrayList.add(new mm2(7));
        arrayList.add(new mm2(8));
        arrayList.add(new mm2(9));
        return arrayList;
    }

    @Override // defpackage.fl2
    public ArrayList i() {
        return null;
    }

    @Override // defpackage.fl2
    public String j() {
        return "sktbDk";
    }

    @Override // defpackage.fl2
    public il2 m(int i) {
        int i2 = i % 1000;
        switch (i2) {
            case 2:
            case 3:
            case 4:
            case 5:
                return new mm2(i % 100000);
            case NetworkException.ERROR_CONNECTION_TIMED_OUT /* 6 */:
            case NetworkException.ERROR_CONNECTION_REFUSED /* 7 */:
            case NetworkException.ERROR_CONNECTION_RESET /* 8 */:
            case NetworkException.ERROR_ADDRESS_UNREACHABLE /* 9 */:
                return new mm2(i % 10000000);
            default:
                return new mm2(i2);
        }
    }

    @Override // defpackage.fl2
    public boolean q(int i, int i2) {
        return r();
    }

    @Override // defpackage.fl2
    public boolean r() {
        return true;
    }
}
