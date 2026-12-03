package defpackage;

import java.util.ArrayList;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes3.dex */
public class yd0 extends fl2 {
    public yd0() {
        super(5);
    }

    @Override // defpackage.fl2
    public int a(int i, int i2, int i3) {
        if (i3 < 166) {
            int i4 = i % 1000;
            int i5 = i / 1000;
            if (i4 <= 111) {
                int i6 = i5 * 100000;
                switch (i4) {
                    case 101:
                        return i6 + 3010;
                    case 102:
                        return i6 + 6010;
                    case 103:
                        return i6 + 16010;
                    case 104:
                        return i6 + 5010;
                    case 105:
                        return i6 + 8010;
                    case 106:
                        return i6 + 4010;
                    case 107:
                        return i6 + 10010;
                    case 108:
                        return i6 + 12010;
                    case 109:
                        return i6 + 1010;
                    case 110:
                        return i6 + 18010;
                    case 111:
                        return i6 + 19010;
                }
            }
            if (i4 <= 210) {
                int i7 = i5 * 100000;
                switch (i4) {
                    case 201:
                        return i7 + 13020;
                    case 202:
                        return i7 + 16020;
                    case 203:
                        return i7 + 6020;
                    case 204:
                        return i7 + 3020;
                    case 205:
                        return i7 + 9020;
                    case 206:
                        return i7 + 1020;
                    case 207:
                        return i7 + 18020;
                    case 208:
                        return i7 + 4020;
                    case 209:
                        return i7 + 10020;
                    case 210:
                        return i7 + 8020;
                }
            }
            if (i4 <= 311) {
                int i8 = i5 * 100000;
                switch (i4) {
                    case 301:
                        return i8 + 13030;
                    case 302:
                        return i8 + 16030;
                    case 303:
                        return i8 + 6030;
                    case 304:
                        return i8 + 3030;
                    case 305:
                        return i8 + 9030;
                    case 306:
                        return i8 + 1030;
                    case 307:
                        return i8 + 15030;
                    case 308:
                        return i8 + 4030;
                    case 309:
                        return i8 + 10030;
                    case 310:
                        return i8 + 8030;
                    case 311:
                        return i8 + 18030;
                }
            }
            if (i4 <= 331) {
                switch (i4) {
                    case 321:
                        return 13031;
                    case 322:
                        return 18031;
                    case 323:
                        return 4031;
                    case 324:
                        return 16031;
                    case 325:
                        return 6031;
                    case 326:
                        return 3031;
                    case 327:
                        return 5031;
                    case 328:
                        return 8031;
                    case 329:
                        return 9031;
                    case 330:
                        return 10031;
                    case 331:
                        return 1031;
                }
            }
            if (i4 <= 411) {
                int i9 = i5 * 100000;
                switch (i4) {
                    case 401:
                        return i9 + 13040;
                    case 402:
                        return i9 + 16040;
                    case 403:
                        return i9 + 6040;
                    case 404:
                        return i9 + 3040;
                    case 405:
                        return i9 + 5040;
                    case 406:
                        return i9 + 8040;
                    case 407:
                        return i9 + 9040;
                    case 408:
                        return i9 + 10040;
                    case 409:
                        return i9 + 1040;
                    case 410:
                        return i9 + 18040;
                    case 411:
                        return i9 + 4040;
                }
            }
            if (i4 <= 511) {
                int i10 = i5 * 100000;
                switch (i4) {
                    case 501:
                        return i10 + 13050;
                    case 502:
                        return i10 + 16050;
                    case 503:
                        return i10 + 6050;
                    case 504:
                        return i10 + 3050;
                    case 505:
                        return i10 + 5050;
                    case 506:
                        return i10 + 8050;
                    case 507:
                        return i10 + 9050;
                    case 508:
                        return i10 + 10050;
                    case 509:
                        return i10 + 1050;
                    case 510:
                        return i10 + 18050;
                    case 511:
                        return i10 + 4050;
                }
            }
        }
        return i;
    }

    @Override // defpackage.fl2
    public String g(int i, int i2) {
        return j();
    }

    @Override // defpackage.fl2
    public ArrayList h() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(new ud0(40));
        arrayList.add(new ud0(10));
        arrayList.add(new ud0(20));
        arrayList.add(new ud0(50));
        arrayList.add(new ud0(60));
        arrayList.add(new ud0(3000));
        return arrayList;
    }

    @Override // defpackage.fl2
    public ArrayList i() {
        return null;
    }

    @Override // defpackage.fl2
    public String j() {
        return "eyeglasses";
    }

    @Override // defpackage.fl2
    public il2 m(int i) {
        int i2 = i % 1000;
        return ud0.i(i2) ? new ud0(i2) : new he0(i2);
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
