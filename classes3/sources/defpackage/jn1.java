package defpackage;

import java.util.ArrayList;
import java.util.Iterator;
import me.pou.app.App;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes3.dex */
public class jn1 extends il2 {
    public jn1(int i) {
        super(i);
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    public static int e(int i, int i2, int i3) {
        if (i3 < 165 && i > 800 && i < 820) {
            return ((i - 800) * 1000) + 800;
        }
        int i4 = 19;
        int i5 = 3;
        if (i3 < 181) {
            if (i == 301) {
                return mn1.b(300, 13);
            }
            if (i == 302) {
                return mn1.b(300, 3);
            }
            if (i == 303) {
                return mn1.b(300, 19);
            }
        }
        if (i3 < 184) {
            if (i == 211) {
                i = mn1.b(230, 9);
            } else if (i >= 201 && i <= 212) {
                switch (i) {
                    case 202:
                        i4 = 3;
                        break;
                    case 203:
                        i4 = 12;
                        break;
                    case 204:
                        i4 = 16;
                        break;
                    case 205:
                        i4 = 8;
                        break;
                    case 206:
                        i4 = 10;
                        break;
                    case 207:
                        i4 = 1;
                        break;
                    case 208:
                        i4 = 15;
                        break;
                    case 209:
                        i4 = 18;
                        break;
                    case 210:
                        i4 = 5;
                        break;
                    case 211:
                    default:
                        i4 = 6;
                        break;
                    case 212:
                        break;
                }
                i = mn1.b(201, i4);
            } else if (i >= 231 && i <= 244) {
                switch (i) {
                    case 232:
                        i4 = 12;
                        i5 = 18;
                        break;
                    case 233:
                        i4 = 16;
                        i5 = 18;
                        break;
                    case 234:
                        i4 = 5;
                        i5 = 18;
                        break;
                    case 235:
                        i4 = 15;
                        i5 = 18;
                        break;
                    case 236:
                        i5 = 18;
                        break;
                    case 237:
                        i4 = 8;
                        i5 = 18;
                        break;
                    case 238:
                        i4 = 10;
                        i5 = 18;
                        break;
                    case 239:
                        i4 = 10;
                        break;
                    case 240:
                        i4 = 1;
                        i5 = 10;
                        break;
                    case 241:
                        i4 = 1;
                        i5 = 18;
                        break;
                    case 242:
                        i5 = 6;
                        i4 = 18;
                        break;
                    case 243:
                        i5 = 10;
                        i4 = 18;
                        break;
                    case 244:
                        i5 = 1;
                        i4 = 18;
                        break;
                    default:
                        i4 = 6;
                        i5 = 18;
                        break;
                }
                i = mn1.c(203, i4, i5);
            }
        }
        if (i3 < 188 && i >= 841 && i <= 860) {
            i = ((i - 840) * 1000) + 1800841;
        }
        if (i3 >= 204 || i != 9230) {
            return i;
        }
        return 901230;
    }

    /* JADX WARN: Removed duplicated region for block: B:18:0x0024 A[FALL_THROUGH, RETURN] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private int f(int i) {
        int i2 = i % 1000;
        if (i2 != 230 && i2 != 515 && i2 != 524 && i2 != 527 && i2 != 802 && i2 != 803) {
            switch (i2) {
                default:
                    switch (i2) {
                        default:
                            switch (i2) {
                                case 840:
                                case 841:
                                case 842:
                                    break;
                                default:
                                    return i;
                            }
                        case 529:
                        case 530:
                        case 531:
                            return i2;
                    }
                case 203:
                case 204:
                case 205:
                case 206:
                case 207:
                case 208:
                    break;
            }
        }
        return i2;
    }

    private int h(int i, int i2) {
        int i3 = i / 1000;
        return i2 == 1 ? i3 % 100 : i2 == 2 ? (i3 / 100) % 100 : i3 / 10000;
    }

    private String o(int i, int i2) {
        if (i == i2 || i2 == 0) {
            if (i2 == 5001 || i2 == 5002) {
                return "costumes";
            }
            switch (i2) {
                case 100:
                    return "suits";
                case 120:
                    return "military";
                case 230:
                    return "witch";
                case 300:
                    return "bunny";
                case 400:
                    return "hamster";
                case 410:
                    return "mouse";
                case 500:
                    return "ninja";
                case 560:
                    return "elf";
                case 580:
                    return "mummy";
                case 600:
                    return "cow";
                case 610:
                    return "panda";
                case 650:
                    return "cat";
                case 660:
                    return "tiger";
                case 674:
                    return "labrador";
                case 677:
                    return "dalmatian";
                case 700:
                    return "frog";
                case 820:
                    return "coats";
                case 860:
                    return "swim_shorts";
                case 2000:
                    return "dresses";
                case 3000:
                    return "animals";
                case 8000:
                    return "shirts";
                case 48000:
                    return "jerseys";
                default:
                    switch (i2) {
                        case 201:
                        case 202:
                            return "dresses_plain";
                        case 203:
                        case 204:
                            return "dresses_dots";
                        case 205:
                        case 206:
                            return "dresses_hearts";
                        case 207:
                        case 208:
                            return "flowers";
                        default:
                            switch (i2) {
                                case 503:
                                    return "devil";
                                case 504:
                                    return "frankenpou";
                                case 505:
                                    return "pumpkin";
                                case 506:
                                    return "santa";
                                default:
                                    switch (i2) {
                                        case 508:
                                            return "snowpou";
                                        case 509:
                                            return "reindeer";
                                        case 510:
                                            return "bee";
                                        default:
                                            switch (i2) {
                                                case 513:
                                                    return "ladybug";
                                                case 514:
                                                    return "butterfly";
                                                case 515:
                                                    return "police";
                                                default:
                                                    switch (i2) {
                                                        case 521:
                                                            return "angel";
                                                        case 522:
                                                            return "bat";
                                                        case 523:
                                                            return "skeleton";
                                                        case 524:
                                                            return "egg";
                                                        case 525:
                                                            return "chick";
                                                        case 526:
                                                            return "penguin";
                                                        case 527:
                                                            return "superhero";
                                                        case 528:
                                                            return "ghost";
                                                        case 529:
                                                            return "robot";
                                                        case 530:
                                                            return "pumpkin";
                                                        case 531:
                                                            return "wizard";
                                                        default:
                                                            switch (i2) {
                                                                case 670:
                                                                    return "dog";
                                                                case 671:
                                                                    return "german_shepherd";
                                                                case 672:
                                                                    return "boxer_dog";
                                                                default:
                                                                    switch (i2) {
                                                                        case 800:
                                                                            return "T-Shirt";
                                                                        case 801:
                                                                            return "V-Neck";
                                                                        case 802:
                                                                            return "Polo";
                                                                        case 803:
                                                                            return "Button-Up";
                                                                        default:
                                                                            switch (i2) {
                                                                                case 840:
                                                                                case 841:
                                                                                case 842:
                                                                                    return "select_color";
                                                                            }
                                                                    }
                                                            }
                                                    }
                                            }
                                    }
                            }
                    }
            }
        }
        if (i2 != 230 && i2 != 515) {
            if (i2 != 524 && i2 != 527) {
                if (i2 != 802 && i2 != 803) {
                    switch (i2) {
                        default:
                            switch (i2) {
                                case 529:
                                case 530:
                                    break;
                                case 531:
                                    break;
                                default:
                                    switch (i2) {
                                        case 840:
                                        case 842:
                                            break;
                                        case 841:
                                            break;
                                        default:
                                            return "";
                                    }
                            }
                        case 203:
                        case 204:
                        case 205:
                        case 206:
                        case 207:
                        case 208:
                            return mw.f(h(i, 1));
                    }
                }
            }
            String strE = mw.e(h(i, 1));
            int iH = h(i, 2);
            if (iH == 0) {
                return strE;
            }
            return strE + "-" + mw.e(iH);
        }
        return mw.f(h(i, 1));
    }

    private static boolean p(int i, int i2) {
        return i >= i2 + 1 && i <= i2 + 20;
    }

    private static boolean q(int i, int i2, int i3) {
        return i >= i2 && i <= i3;
    }

    public static il2 r(int i) {
        if (p(i, 820)) {
            return new jn1(820);
        }
        if (p(i, 860)) {
            return new jn1(860);
        }
        if (p(i, 560)) {
            return new jn1(560);
        }
        if (p(i, 841)) {
            return new jn1(841);
        }
        if (p(i, 120)) {
            return new jn1(120);
        }
        if (p(i, 610)) {
            return new jn1(610);
        }
        if (p(i, 580)) {
            return new jn1(580);
        }
        if (q(i, 101, 113)) {
            return new jn1(100);
        }
        if (q(i, 401, 404)) {
            return new jn1(400);
        }
        if (q(i, 411, 413)) {
            return new jn1(410);
        }
        if (q(i, 701, 705)) {
            return new jn1(700);
        }
        if (q(i, 651, 654)) {
            return new jn1(650);
        }
        if (q(i, 674, 676)) {
            return new jn1(674);
        }
        if (q(i, 661, 667)) {
            return new jn1(660);
        }
        if (q(i, 601, 604)) {
            return new jn1(600);
        }
        if (i == 501 || i == 502) {
            return new jn1(500);
        }
        if (i == 511 || i == 512) {
            return new jn1(510);
        }
        if (i == 677 || i == 678) {
            return new jn1(677);
        }
        switch (i) {
            case 504:
            case 505:
            case 508:
            case 509:
                break;
            case 506:
            case 507:
                return new jn1(506);
            default:
                switch (i) {
                    case 671:
                        break;
                    case 672:
                    case 673:
                        return new jn1(672);
                    default:
                        int i2 = i % 1000;
                        if (i2 != 230 && i2 != 515) {
                            if (i2 != 524 && i2 != 527) {
                                if (i2 != 802 && i2 != 803) {
                                    switch (i2) {
                                        default:
                                            switch (i2) {
                                                case 529:
                                                case 530:
                                                    break;
                                                case 531:
                                                    break;
                                                default:
                                                    switch (i2) {
                                                        case 840:
                                                        case 842:
                                                            break;
                                                        case 841:
                                                            break;
                                                        default:
                                                            return new jn1(i2);
                                                    }
                                            }
                                        case 203:
                                        case 204:
                                        case 205:
                                        case 206:
                                        case 207:
                                        case 208:
                                            return new jn1(i % 100000);
                                    }
                                }
                            }
                            return new jn1(i % 10000000);
                        }
                        return new jn1(i % 100000);
                }
        }
        return new jn1(i);
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code restructure failed: missing block: B:205:0x05ef, code lost:
    
        r7 = 1.0f;
     */
    /* JADX WARN: Removed duplicated region for block: B:100:0x028d  */
    /* JADX WARN: Removed duplicated region for block: B:122:0x039c  */
    /* JADX WARN: Removed duplicated region for block: B:18:0x004b  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x017e  */
    /* JADX WARN: Removed duplicated region for block: B:97:0x0284  */
    @Override // defpackage.il2
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public ArrayList b() {
        float f;
        int i;
        ArrayList arrayList;
        int iA = a();
        int iF = f(iA);
        if (iF == 671) {
            ArrayList arrayList2 = new ArrayList();
            arrayList2.add(new mn1(this, 671, "german_shepherd", 1.0f));
            return arrayList2;
        }
        if (iF == 672) {
            ArrayList arrayList3 = new ArrayList();
            arrayList3.add(new mn1(this, 672, "brown", 1.0f));
            arrayList3.add(new mn1(this, 673, "white", 1.0f));
            return arrayList3;
        }
        switch (iF) {
            case 100:
                ArrayList arrayList4 = new ArrayList();
                arrayList4.add(new mn1(this, 101, "black", 0.5f));
                arrayList4.add(new mn1(this, 102, "black-red", 0.5f));
                arrayList4.add(new mn1(this, 103, "black-pink", 0.5f));
                arrayList4.add(new mn1(this, 104, "black-violet", 0.5f));
                arrayList4.add(new mn1(this, 107, "white-red", 0.5f));
                arrayList4.add(new mn1(this, 108, "white-pink", 0.5f));
                arrayList4.add(new mn1(this, 105, "blue", 0.5f));
                arrayList4.add(new mn1(this, 106, "green", 0.5f));
                arrayList4.add(new mn1(this, 113, "orange", 0.5f));
                arrayList4.add(new mn1(this, 109, "red", 0.5f));
                arrayList4.add(new mn1(this, 110, "rose", 0.5f));
                arrayList4.add(new mn1(this, 111, "purple", 0.5f));
                arrayList4.add(new mn1(this, 112, "gold", 0.5f));
                return arrayList4;
            case 120:
            case 560:
            case 820:
            case 860:
                ArrayList arrayList5 = new ArrayList();
                for (int i2 = 1; i2 <= 19; i2++) {
                    if ((iF != 841 || i2 != 18) && (iF != 120 || i2 < 18)) {
                        arrayList5.add(new mn1(this, iF + i2, (String) null, 0.5f));
                    }
                }
                return arrayList5;
            case 230:
                int iH = h(iA, 1);
                if (iH != 0 && h(iA, 2) == 0) {
                    ArrayList arrayList6 = new ArrayList();
                    for (int i3 = 1; i3 <= 20; i3++) {
                        if (iH != i3) {
                            arrayList6.add(new mn1(this, mn1.o(iA, i3), (String) null, 0.5f));
                        }
                    }
                    return arrayList6;
                }
                return null;
            case 300:
                int i4 = 3;
                ArrayList arrayList7 = new ArrayList();
                if (iF != 526) {
                    arrayList7.add(new mn1(this, mn1.b(iF, 18), (String) null, 1.0f));
                }
                if (iF == 300 || iF == 526) {
                    arrayList7.add(new mn1(this, mn1.b(iF, 1), (String) null, 1.0f));
                }
                if (iF == 525 || iF == 300 || iF == 526) {
                    f = 1.0f;
                    arrayList7.add(new mn1(this, mn1.b(iF, 2), (String) null, 1.0f));
                    while (i4 <= 20) {
                        if (i4 != 18) {
                            arrayList7.add(new mn1(this, mn1.b(iF, i4), (String) null, f));
                        }
                        i4++;
                    }
                    return arrayList7;
                }
                f = 1.0f;
            case 400:
                ArrayList arrayList8 = new ArrayList();
                arrayList8.add(new mn1(this, 401, "orange", 1.0f));
                arrayList8.add(new mn1(this, 404, "green", 1.0f));
                arrayList8.add(new mn1(this, 402, "rose", 1.0f));
                arrayList8.add(new mn1(this, 403, "gold", 1.0f));
                return arrayList8;
            case 410:
                ArrayList arrayList9 = new ArrayList();
                arrayList9.add(new mn1(this, 411, "brown", 1.0f));
                arrayList9.add(new mn1(this, 412, "blue", 1.0f));
                arrayList9.add(new mn1(this, 413, "purple", 1.0f));
                return arrayList9;
            case 500:
                ArrayList arrayList10 = new ArrayList();
                arrayList10.add(new mn1(this, 501, "smart", 1.0f));
                arrayList10.add(new mn1(this, 502, "shy", 1.0f));
                return arrayList10;
            case 580:
                ArrayList arrayList11 = new ArrayList();
                arrayList11.add(new mn1(this, 598, (String) null, 1.0f));
                for (int i5 = 3; i5 < 18; i5++) {
                    arrayList11.add(new mn1(this, iF + i5, (String) null, 1.0f));
                }
                return arrayList11;
            case 600:
                ArrayList arrayList12 = new ArrayList();
                arrayList12.add(new mn1(this, 601, "white", 1.0f));
                arrayList12.add(new mn1(this, 602, "yellow", 1.0f));
                arrayList12.add(new mn1(this, 603, "blue", 1.0f));
                arrayList12.add(new mn1(this, 604, "pink", 1.0f));
                return arrayList12;
            case 610:
                ArrayList arrayList13 = new ArrayList();
                arrayList13.add(new mn1(this, iF + 18, (String) null, 1.0f));
                arrayList13.add(new mn1(this, iF + 19, (String) null, 1.0f));
                for (int i6 = 3; i6 < 18; i6++) {
                    arrayList13.add(new mn1(this, iF + i6, (String) null, 1.0f));
                }
                return arrayList13;
            case 650:
                ArrayList arrayList14 = new ArrayList();
                arrayList14.add(new mn1(this, 651, "brown", 1.0f));
                arrayList14.add(new mn1(this, 652, "orange", 1.0f));
                arrayList14.add(new mn1(this, 653, "black", 1.0f));
                arrayList14.add(new mn1(this, 654, "white", 1.0f));
                return arrayList14;
            case 660:
                ArrayList arrayList15 = new ArrayList();
                arrayList15.add(new mn1(this, 661, "orange", 1.0f));
                arrayList15.add(new mn1(this, 662, "yellow", 1.0f));
                arrayList15.add(new mn1(this, 663, "green", 1.0f));
                arrayList15.add(new mn1(this, 664, "blue", 1.0f));
                arrayList15.add(new mn1(this, 665, "pink", 1.0f));
                arrayList15.add(new mn1(this, 666, "purple", 1.0f));
                arrayList15.add(new mn1(this, 667, "white", 1.0f));
                return arrayList15;
            case 674:
                ArrayList arrayList16 = new ArrayList();
                arrayList16.add(new mn1(this, 674, "black", 1.0f));
                arrayList16.add(new mn1(this, 675, "yellow", 1.0f));
                arrayList16.add(new mn1(this, 676, "brown", 1.0f));
                return arrayList16;
            case 677:
                ArrayList arrayList17 = new ArrayList();
                arrayList17.add(new mn1(this, 677, "dalmatian", 1.0f));
                arrayList17.add(new mn1(this, 678, "dalmatian", 1.0f));
                return arrayList17;
            case 700:
                ArrayList arrayList18 = new ArrayList();
                arrayList18.add(new mn1(this, 701, "green", 1.0f));
                arrayList18.add(new mn1(this, 702, "orange", 1.0f));
                arrayList18.add(new mn1(this, 703, "red", 1.0f));
                arrayList18.add(new mn1(this, 704, "purple", 1.0f));
                arrayList18.add(new mn1(this, 705, "blue", 1.0f));
                return arrayList18;
            default:
                switch (iF) {
                    case 201:
                    case 202:
                        ArrayList arrayList19 = new ArrayList();
                        for (int i7 = 1; i7 <= 20; i7++) {
                            arrayList19.add(new mn1(this, mn1.b(iF, i7), (String) null, 0.5f));
                        }
                        return arrayList19;
                    case 203:
                    case 204:
                    case 205:
                    case 206:
                    case 207:
                    case 208:
                        break;
                    default:
                        switch (iF) {
                            case 503:
                                ArrayList arrayList20 = new ArrayList();
                                arrayList20.add(new mn1(this, 503, "devil", 1.0f));
                                arrayList20.add(new mn1(this, mn1.c(iF, 6, 1), (String) null, 1.0f));
                                arrayList20.add(new mn1(this, mn1.b(iF, 1), (String) null, 1.0f));
                                arrayList20.add(new mn1(this, mn1.c(iF, 1, 6), (String) null, 1.0f));
                                arrayList20.add(new mn1(this, mn1.b(iF, 18), (String) null, 1.0f));
                                arrayList20.add(new mn1(this, mn1.c(iF, 18, 6), (String) null, 1.0f));
                                arrayList20.add(new mn1(this, mn1.b(iF, 16), (String) null, 1.0f));
                                arrayList20.add(new mn1(this, mn1.b(iF, 8), (String) null, 1.0f));
                                return arrayList20;
                            case 504:
                                ArrayList arrayList21 = new ArrayList();
                                arrayList21.add(new mn1(this, 504, "Frankenpou", 1.0f));
                                return arrayList21;
                            case 505:
                                ArrayList arrayList22 = new ArrayList();
                                arrayList22.add(new mn1(this, 505, "pumpkin", 0.5f));
                                return arrayList22;
                            case 506:
                                ArrayList arrayList23 = new ArrayList();
                                arrayList23.add(new mn1(this, 506, "red", 0.5f));
                                arrayList23.add(new mn1(this, 507, "green", 0.5f));
                                return arrayList23;
                            default:
                                switch (iF) {
                                    case 508:
                                        ArrayList arrayList24 = new ArrayList();
                                        arrayList24.add(new mn1(this, 508, "Snowpou", 1.0f));
                                        return arrayList24;
                                    case 509:
                                        ArrayList arrayList25 = new ArrayList();
                                        arrayList25.add(new mn1(this, 509, "reindeer", 1.0f));
                                        return arrayList25;
                                    case 510:
                                        ArrayList arrayList26 = new ArrayList();
                                        arrayList26.add(new mn1(this, 511, "black", 1.0f));
                                        arrayList26.add(new mn1(this, 512, "yellow", 1.0f));
                                        return arrayList26;
                                    default:
                                        switch (iF) {
                                            case 513:
                                                i = 3;
                                                arrayList = new ArrayList();
                                                arrayList.add(new mn1(this, mn1.b(iF, 6), (String) null, 1.0f));
                                                if (arrayList == null) {
                                                    arrayList = new ArrayList();
                                                }
                                                while (i <= 20) {
                                                    if (iF == 514 || i != 6) {
                                                        arrayList.add(new mn1(this, mn1.b(iF, i), (String) null, 1.0f));
                                                    }
                                                    i++;
                                                }
                                                return arrayList;
                                            case 514:
                                                i = 3;
                                                arrayList = null;
                                                if (arrayList == null) {
                                                }
                                                while (i <= 20) {
                                                }
                                                return arrayList;
                                            case 515:
                                                if (h(iA, 1) != 0 && h(iA, 2) == 0) {
                                                    ArrayList arrayList27 = new ArrayList();
                                                    for (int i8 = 1; i8 <= 20; i8++) {
                                                        arrayList27.add(new mn1(this, mn1.o(iA, i8), (String) null, 0.5f));
                                                    }
                                                    return arrayList27;
                                                }
                                                return null;
                                            default:
                                                switch (iF) {
                                                    case 521:
                                                        ArrayList arrayList28 = new ArrayList();
                                                        arrayList28.add(new mn1(this, mn1.b(iF, 18), (String) null, 1.0f));
                                                        arrayList28.add(new mn1(this, mn1.c(iF, 18, 19), (String) null, 1.0f));
                                                        arrayList28.add(new mn1(this, mn1.c(iF, 19, 18), (String) null, 1.0f));
                                                        arrayList28.add(new mn1(this, mn1.b(iF, 6), (String) null, 1.0f));
                                                        arrayList28.add(new mn1(this, mn1.c(iF, 18, 6), (String) null, 1.0f));
                                                        arrayList28.add(new mn1(this, mn1.b(iF, 3), (String) null, 1.0f));
                                                        arrayList28.add(new mn1(this, mn1.b(iF, 14), (String) null, 1.0f));
                                                        arrayList28.add(new mn1(this, mn1.b(iF, 16), (String) null, 1.0f));
                                                        arrayList28.add(new mn1(this, mn1.b(iF, 8), (String) null, 1.0f));
                                                        arrayList28.add(new mn1(this, mn1.b(iF, 4), (String) null, 1.0f));
                                                        arrayList28.add(new mn1(this, mn1.c(iF, 18, 4), (String) null, 1.0f));
                                                        arrayList28.add(new mn1(this, mn1.c(iF, 4, 4), (String) null, 1.0f));
                                                        return arrayList28;
                                                    case 522:
                                                        ArrayList arrayList29 = new ArrayList();
                                                        for (int i9 = 1; i9 <= 20; i9++) {
                                                            arrayList29.add(new mn1(this, mn1.b(iF, i9), (String) null, 1.0f));
                                                        }
                                                        return arrayList29;
                                                    case 523:
                                                    case 525:
                                                    case 526:
                                                        break;
                                                    case 524:
                                                    case 531:
                                                        if (h(iA, 1) != 0 && h(iA, 2) != 0 && h(iA, 3) == 0) {
                                                            ArrayList arrayList30 = new ArrayList();
                                                            for (int i10 = 1; i10 <= 20; i10++) {
                                                                arrayList30.add(new mn1(this, mn1.p(iA, i10), (String) null, 0.5f));
                                                            }
                                                            return arrayList30;
                                                        }
                                                        return null;
                                                    case 527:
                                                        if (h(iA, 1) != 0 && h(iA, 2) != 0 && h(iA, 3) == 0) {
                                                            ArrayList arrayList31 = new ArrayList();
                                                            Iterator it = w81.c(true, null).iterator();
                                                            while (it.hasNext()) {
                                                                arrayList31.add(new mn1(this, jl2.a(iA, ((Integer) it.next()).intValue(), 7), (String) null, 1.0f));
                                                            }
                                                            return arrayList31;
                                                        }
                                                        return null;
                                                    case 528:
                                                        ArrayList arrayList32 = new ArrayList();
                                                        float f2 = 1.0f;
                                                        arrayList32.add(new mn1(this, mn1.b(iF, 18), (String) null, 1.0f));
                                                        int i11 = 3;
                                                        while (i11 <= 17) {
                                                            arrayList32.add(new mn1(this, mn1.b(iF, i11), (String) null, f2));
                                                            i11++;
                                                            f2 = 1.0f;
                                                        }
                                                        return arrayList32;
                                                    case 529:
                                                    case 530:
                                                        if (h(iA, 1) != 0 && h(iA, 2) == 0) {
                                                            ArrayList arrayList33 = new ArrayList();
                                                            for (int i12 = 1; i12 <= 20; i12++) {
                                                                arrayList33.add(new mn1(this, mn1.o(iA, i12), (String) null, 1.0f));
                                                            }
                                                            return arrayList33;
                                                        }
                                                        return null;
                                                    default:
                                                        switch (iF) {
                                                            case 800:
                                                            case 801:
                                                                break;
                                                            case 802:
                                                            case 803:
                                                                int iH2 = h(iA, 1);
                                                                if (iH2 != 0 && h(iA, 2) == 0) {
                                                                    ArrayList arrayList34 = new ArrayList();
                                                                    float f3 = 0.5f;
                                                                    arrayList34.add(new mn1(this, iA, (String) null, 0.5f));
                                                                    int i13 = 1;
                                                                    while (i13 <= 20) {
                                                                        if (iH2 != i13) {
                                                                            arrayList34.add(new mn1(this, mn1.o(iA, i13), (String) null, f3));
                                                                        }
                                                                        i13++;
                                                                        f3 = 0.5f;
                                                                    }
                                                                    return arrayList34;
                                                                }
                                                                return null;
                                                            default:
                                                                switch (iF) {
                                                                    case 840:
                                                                    case 842:
                                                                        if (h(iA, 1) != 0 && h(iA, 2) != 0 && h(iA, 3) == 0) {
                                                                            ArrayList arrayList35 = new ArrayList();
                                                                            for (int i14 = 1; i14 <= 25; i14++) {
                                                                                arrayList35.add(new mn1(this, jl2.a(iA, i14, 7), (String) null, 0.5f));
                                                                            }
                                                                            return arrayList35;
                                                                        }
                                                                        return null;
                                                                    case 841:
                                                                        break;
                                                                    default:
                                                                        return null;
                                                                }
                                                        }
                                                }
                                        }
                                }
                        }
                }
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Removed duplicated region for block: B:72:0x02f6  */
    /* JADX WARN: Removed duplicated region for block: B:86:? A[RETURN, SYNTHETIC] */
    @Override // defpackage.il2
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public ArrayList c() {
        int iA = a();
        int iF = f(iA);
        int i = 1;
        if (iF != 230 && iF != 515) {
            if (iF != 524) {
                if (iF != 527) {
                    if (iF == 670) {
                        ArrayList arrayList = new ArrayList();
                        arrayList.add(new jn1(671));
                        arrayList.add(new jn1(672));
                        arrayList.add(new jn1(674));
                        arrayList.add(new jn1(677));
                        return arrayList;
                    }
                    if (iF == 2000) {
                        ArrayList arrayList2 = new ArrayList();
                        arrayList2.add(new jn1(201));
                        arrayList2.add(new jn1(202));
                        arrayList2.add(new jn1(203));
                        arrayList2.add(new jn1(204));
                        arrayList2.add(new jn1(207));
                        arrayList2.add(new jn1(208));
                        arrayList2.add(new jn1(205));
                        arrayList2.add(new jn1(206));
                        return arrayList2;
                    }
                    if (iF == 3000) {
                        ArrayList arrayList3 = new ArrayList();
                        arrayList3.add(new jn1(610));
                        arrayList3.add(new jn1(400));
                        arrayList3.add(new jn1(410));
                        arrayList3.add(new jn1(300));
                        arrayList3.add(new jn1(700));
                        arrayList3.add(new jn1(670));
                        arrayList3.add(new jn1(650));
                        arrayList3.add(new jn1(660));
                        arrayList3.add(new jn1(513));
                        arrayList3.add(new jn1(514));
                        arrayList3.add(new jn1(510));
                        arrayList3.add(new jn1(526));
                        arrayList3.add(new jn1(600));
                        arrayList3.add(new jn1(525));
                        arrayList3.add(new jn1(509));
                        return arrayList3;
                    }
                    if (iF == 8000) {
                        ArrayList arrayList4 = new ArrayList();
                        arrayList4.add(new jn1(800));
                        arrayList4.add(new jn1(801));
                        arrayList4.add(new jn1(802));
                        arrayList4.add(new jn1(803));
                        return arrayList4;
                    }
                    if (iF == 48000) {
                        ArrayList arrayList5 = new ArrayList();
                        arrayList5.add(new jn1(840));
                        arrayList5.add(new jn1(841));
                        arrayList5.add(new jn1(842));
                        return arrayList5;
                    }
                    if (iF != 802 && iF != 803) {
                        if (iF == 5001) {
                            ArrayList arrayList6 = new ArrayList();
                            arrayList6.add(new jn1(528));
                            arrayList6.add(new jn1(580));
                            arrayList6.add(new jn1(504));
                            arrayList6.add(new jn1(505));
                            arrayList6.add(new jn1(530));
                            arrayList6.add(new jn1(521));
                            arrayList6.add(new jn1(503));
                            arrayList6.add(new jn1(523));
                            arrayList6.add(new jn1(522));
                            arrayList6.add(new jn1(500));
                            return arrayList6;
                        }
                        if (iF == 5002) {
                            ArrayList arrayList7 = new ArrayList();
                            arrayList7.add(new jn1(506));
                            arrayList7.add(new jn1(560));
                            arrayList7.add(new jn1(508));
                            arrayList7.add(new jn1(524));
                            arrayList7.add(new jn1(515));
                            arrayList7.add(new jn1(529));
                            arrayList7.add(new jn1(527));
                            arrayList7.add(new jn1(230));
                            arrayList7.add(new jn1(531));
                            return arrayList7;
                        }
                        switch (iF) {
                            default:
                                switch (iF) {
                                    case 529:
                                    case 530:
                                        break;
                                    case 531:
                                        break;
                                    default:
                                        switch (iF) {
                                            case 840:
                                            case 842:
                                                break;
                                            case 841:
                                                break;
                                            default:
                                                return null;
                                        }
                                }
                            case 203:
                            case 204:
                            case 205:
                            case 206:
                            case 207:
                            case 208:
                                if (h(iA, 1) == 0) {
                                    return null;
                                }
                                ArrayList arrayList8 = new ArrayList();
                                while (i <= 20) {
                                    arrayList8.add(new jn1(mn1.b(iF, i)));
                                    i++;
                                }
                                return arrayList8;
                        }
                    }
                }
                int iH = h(iA, 1);
                if (iH == 0) {
                    ArrayList arrayList9 = new ArrayList();
                    while (i <= 20) {
                        arrayList9.add(new jn1(mn1.b(iF, i)));
                        i++;
                    }
                    return arrayList9;
                }
                if (h(iA, 2) != 0) {
                    return null;
                }
                ArrayList arrayList10 = new ArrayList();
                while (i <= 20) {
                    if (i != iH) {
                        arrayList10.add(new jn1(mn1.o(iA, i)));
                    }
                    i++;
                }
                return arrayList10;
            }
            if (h(iA, 1) == 0) {
                ArrayList arrayList11 = new ArrayList();
                while (i <= 20) {
                    arrayList11.add(new jn1(mn1.b(iF, i)));
                    i++;
                }
                return arrayList11;
            }
            if (h(iA, 2) != 0) {
                return null;
            }
            ArrayList arrayList12 = new ArrayList();
            while (i <= 20) {
                arrayList12.add(new jn1(mn1.o(iA, i)));
                i++;
            }
            return arrayList12;
        }
        if (h(iA, 1) == 0) {
        }
    }

    @Override // defpackage.il2
    public boolean d() {
        return false;
    }

    public int g() {
        return f(a());
    }

    public String i() {
        int iA = a();
        return App.Y1(j(iA, f(iA)));
    }

    public String j(int i, int i2) {
        int iH;
        if (i == i2 || i2 == 0) {
            switch (i) {
                case 840:
                case 841:
                case 842:
                    return "";
            }
        }
        if ((i2 != 524 && i2 != 527 && i2 != 531 && i2 != 840 && i2 != 842) || (iH = h(i, 1)) == 0) {
            return o(i, i2);
        }
        int iH2 = h(i, 2);
        if (iH2 != 0) {
            iH = iH2;
        }
        return mw.f(iH);
    }

    public int k() {
        switch (a()) {
            case 400:
            case 410:
            case 500:
            case 508:
            case 528:
            case 600:
            case 650:
            case 660:
            case 670:
            case 671:
            case 672:
            case 674:
            case 677:
            case 700:
                return 8;
            case 510:
            case 513:
            case 529:
            case 580:
            case 610:
            case 3000:
                return 15;
            default:
                return 1;
        }
    }

    public int l() {
        int iA = a();
        if (iA == 300) {
            return 215;
        }
        if (iA == 500) {
            return 205;
        }
        if (iA == 503) {
            return 180;
        }
        if (iA == 521 || iA == 509) {
            return 195;
        }
        if (iA == 510 || iA == 513 || iA == 514) {
            return 190;
        }
        if (iA == 671) {
            return 205;
        }
        if (iA == 672) {
            return 195;
        }
        int iF = f(a());
        return (iF == 529 || iF == 530) ? 180 : 170;
    }

    public int m() {
        char c;
        int iA = a();
        int iF = f(iA);
        if (iA == iF) {
            c = 'P';
            if (iF != 5001) {
                if (iF != 5002) {
                    switch (iF) {
                        case 100:
                            return 102;
                        case 120:
                            return 121;
                        case 230:
                            return mn1.c(iF, 1, 9);
                        case 300:
                            return mn1.b(iF, 18);
                        case 400:
                            return 403;
                        case 410:
                            return 412;
                        case 500:
                            return 501;
                        case 560:
                            return 576;
                        case 580:
                            return 598;
                        case 600:
                            return 601;
                        case 610:
                            return 628;
                        case 650:
                            return 653;
                        case 660:
                            return 661;
                        case 674:
                            return 675;
                        case 677:
                            return 677;
                        case 700:
                            return 701;
                        case 820:
                            return 822;
                        case 860:
                            return 866;
                        case 2000:
                            return mn1.b(201, 8);
                        case 3000:
                            return 628;
                        case 8000:
                            return mn1.c(803, 13, 12);
                        case 48000:
                            return mn1.q(840, 12, 18, 10);
                        default:
                            switch (iF) {
                                case 201:
                                    return mn1.b(iF, 16);
                                case 202:
                                    return mn1.b(iF, 3);
                                case 203:
                                    return mn1.c(iF, 8, 18);
                                case 204:
                                    return mn1.c(iF, 12, 18);
                                case 205:
                                    return mn1.c(iF, 18, 6);
                                case 206:
                                    return mn1.c(iF, 6, 18);
                                case 207:
                                    return mn1.c(iF, 5, 18);
                                case 208:
                                    return mn1.c(iF, 3, 9);
                                default:
                                    switch (iF) {
                                        case 503:
                                            return 503;
                                        case 504:
                                            return 504;
                                        case 505:
                                            return 505;
                                        case 506:
                                            return 506;
                                        default:
                                            switch (iF) {
                                                case 508:
                                                    return 508;
                                                case 509:
                                                    return 509;
                                                case 510:
                                                    return 512;
                                                default:
                                                    switch (iF) {
                                                        case 513:
                                                            return 6513;
                                                        case 514:
                                                            return 5514;
                                                        case 515:
                                                            return mn1.c(iF, 13, 4);
                                                        default:
                                                            switch (iF) {
                                                                case 521:
                                                                    return 18521;
                                                                case 522:
                                                                    return 1522;
                                                                case 523:
                                                                    return 18523;
                                                                case 524:
                                                                    return mn1.d(iF, 13, 18, 10);
                                                                case 525:
                                                                    return mn1.b(iF, 3);
                                                                case 526:
                                                                    return mn1.b(iF, 1);
                                                                case 527:
                                                                    return mn1.d(527, 6, 3, w81.b('P'));
                                                                case 528:
                                                                    return mn1.b(iF, 18);
                                                                case 529:
                                                                    break;
                                                                case 530:
                                                                    break;
                                                                case 531:
                                                                    return mn1.d(531, 13, 18, 4);
                                                                default:
                                                                    switch (iF) {
                                                                        case 670:
                                                                        case 671:
                                                                            return 671;
                                                                        case 672:
                                                                            return 673;
                                                                        default:
                                                                            switch (iF) {
                                                                                case 800:
                                                                                    return mn1.b(iF, 13);
                                                                                case 801:
                                                                                    return mn1.b(iF, 5);
                                                                                case 802:
                                                                                    return mn1.c(iF, 6, 1);
                                                                                case 803:
                                                                                    return mn1.c(iF, 4, 18);
                                                                                default:
                                                                                    switch (iF) {
                                                                                        case 840:
                                                                                            return mn1.q(840, 5, 16, 7);
                                                                                        case 841:
                                                                                            return mn1.c(841, 18, 6);
                                                                                        case 842:
                                                                                            return mn1.q(842, 12, 18, 22);
                                                                                    }
                                                                            }
                                                                    }
                                                            }
                                                    }
                                            }
                                    }
                            }
                    }
                }
                return mn1.c(529, 13, 7);
            }
            return mn1.c(530, 5, 16);
        }
        c = 'P';
        if (iF != 230) {
            if (iF == 515) {
                int iH = h(iA, 1);
                int iH2 = h(iA, 2);
                if (iH2 == 0) {
                    iH2 = iH == 4 ? 3 : 4;
                }
                return mn1.c(iF, iH, iH2);
            }
            if (iF != 524) {
                if (iF == 527) {
                    int iH3 = h(iA, 1);
                    int iH4 = h(iA, 2);
                    if (iH4 == 0) {
                        iH4 = iH3 != 1 ? 1 : 3;
                    }
                    return mn1.q(iF, iH3, iH4, w81.b(c));
                }
                if (iF == 802 || iF == 803) {
                    return iA;
                }
                switch (iF) {
                    case 203:
                    case 205:
                    case 207:
                        return mn1.b(201, h(iA, 1));
                    case 204:
                    case 206:
                    case 208:
                        return mn1.b(202, h(iA, 1));
                    default:
                        switch (iF) {
                            case 529:
                                int iH5 = h(iA, 1);
                                int iH6 = h(iA, 2);
                                if (iH6 == 0) {
                                    iH6 = iH5 != 6 ? 6 : 4;
                                }
                                return mn1.c(iF, iH5, iH6);
                            case 530:
                                int iH7 = h(iA, 1);
                                int iH8 = h(iA, 2);
                                return mn1.c(iF, iH7, iH8 != 0 ? iH8 : 16);
                            case 531:
                                break;
                            default:
                                switch (iF) {
                                    case 840:
                                    case 842:
                                        int iH9 = h(iA, 1);
                                        int iH10 = h(iA, 2);
                                        if (iH10 == 0) {
                                            iH10 = iH9 == 1 ? 18 : 1;
                                        }
                                        return mn1.q(iF, iH9, iH10, 10);
                                    case 841:
                                        break;
                                    default:
                                        return 0;
                                }
                        }
                }
            }
            int iH11 = h(iA, 1);
            int iH12 = h(iA, 2);
            int iH13 = h(iA, 3);
            if (iH12 == 0) {
                iH12 = iH11 == 18 ? 20 : 18;
            }
            if (iH13 == 0) {
                iH13 = iH11 == 18 ? 20 : 18;
            }
            return mn1.d(iF, iH11, iH12, iH13);
        }
        int iH14 = h(iA, 1);
        int iH15 = h(iA, 2);
        if (iH15 == 0) {
            iH15 = iH14 == 1 ? iF == 230 ? 9 : 18 : 1;
        }
        return mn1.c(iF, iH14, iH15);
    }

    public String n() {
        int iA = a();
        return App.Y1(o(iA, f(iA)));
    }
}
