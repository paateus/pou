package defpackage;

import android.graphics.Bitmap;
import android.util.SparseArray;
import java.util.ArrayList;
import me.pou.app.App;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes3.dex */
public class ot0 extends il2 {
    public ot0(int i) {
        super(i);
    }

    private int e(int i) {
        int i2 = i % 1000;
        if (i2 != 200 && i2 != 210 && i2 != 650 && i2 != 900) {
            switch (i2) {
                case 801:
                case 802:
                case 803:
                case 804:
                case 805:
                    break;
                default:
                    return i;
            }
        }
        return i2;
    }

    private int g(int i, int i2) {
        return i2 == 1 ? (i / 1000) % 100 : i2 == 2 ? (i / 100000) % 100 : i / 10000000;
    }

    public static boolean m(int i, int i2) {
        return i >= i2 + 1 && i <= i2 + 20;
    }

    public static boolean n(int i, int i2, int i3) {
        return i >= i2 && i <= i3;
    }

    public static final ot0 o(int i) {
        if (m(i, 600)) {
            return new ot0(600);
        }
        if (m(i, 620)) {
            return new ot0(620);
        }
        if (m(i, 580)) {
            return new ot0(580);
        }
        if (m(i, 740)) {
            return new ot0(740);
        }
        if (m(i, 760)) {
            return new ot0(760);
        }
        if (m(i, 780)) {
            return new ot0(780);
        }
        if (n(i, 101, 115)) {
            return new ot0(100);
        }
        if (n(i, 300, 318)) {
            return new ot0(3000);
        }
        if (n(i, 401, 409)) {
            return new ot0(400);
        }
        if (n(i, 501, 506)) {
            return new ot0(500);
        }
        if (n(i, 701, 702)) {
            return new ot0(700);
        }
        int i2 = i % 1000;
        if (i2 != 200) {
            if (i2 != 210) {
                if (i2 != 650 && i2 != 900) {
                    switch (i2) {
                        case 802:
                        case 803:
                            break;
                        case 804:
                            break;
                        default:
                            return new ot0(i2);
                    }
                }
            }
            return new ot0(i % 10000000);
        }
        return new ot0(i % 100000);
    }

    @Override // defpackage.il2
    public ArrayList b() {
        int iA = a();
        int i = 1;
        switch (iA) {
            case 100:
                ArrayList arrayList = new ArrayList();
                arrayList.add(new rt0(this, 101, "black-white"));
                arrayList.add(new rt0(this, 102, "black-red"));
                arrayList.add(new rt0(this, 103, "black-pink"));
                arrayList.add(new rt0(this, 104, "black-purple"));
                arrayList.add(new rt0(this, 113, "green-black"));
                arrayList.add(new rt0(this, 112, "blue-black"));
                arrayList.add(new rt0(this, 114, "orange-black"));
                arrayList.add(new rt0(this, 115, "rose-black"));
                arrayList.add(new rt0(this, 105, "purple-black"));
                arrayList.add(new rt0(this, 106, "purple-yellow"));
                arrayList.add(new rt0(this, 107, "yellow-black"));
                arrayList.add(new rt0(this, 108, "white-black"));
                arrayList.add(new rt0(this, 109, "white-red"));
                arrayList.add(new rt0(this, 110, "red-black"));
                arrayList.add(new rt0(this, 111, "gold-black"));
                return arrayList;
            case 300:
                ArrayList arrayList2 = new ArrayList();
                arrayList2.add(new rt0(this, 301, "white-1"));
                arrayList2.add(new rt0(this, 302, "white-2"));
                arrayList2.add(new rt0(this, 303, "white-3"));
                arrayList2.add(new rt0(this, 304, "white-4"));
                arrayList2.add(new rt0(this, 305, "white-5"));
                arrayList2.add(new rt0(this, 306, "white-6"));
                arrayList2.add(new rt0(this, 307, "white-7"));
                arrayList2.add(new rt0(this, 308, "white-8"));
                arrayList2.add(new rt0(this, 309, "white-9"));
                return arrayList2;
            case 310:
                ArrayList arrayList3 = new ArrayList();
                arrayList3.add(new rt0(this, 311, "red"));
                arrayList3.add(new rt0(this, 312, "green"));
                arrayList3.add(new rt0(this, 313, "blue"));
                arrayList3.add(new rt0(this, 314, "yellow"));
                arrayList3.add(new rt0(this, 315, "orange"));
                arrayList3.add(new rt0(this, 317, "purple"));
                arrayList3.add(new rt0(this, 316, "rose"));
                arrayList3.add(new rt0(this, 318, "black"));
                return arrayList3;
            case 400:
                ArrayList arrayList4 = new ArrayList();
                arrayList4.add(new rt0(this, 401, "white"));
                arrayList4.add(new rt0(this, 402, "red"));
                arrayList4.add(new rt0(this, 403, "green"));
                arrayList4.add(new rt0(this, 404, "orange"));
                arrayList4.add(new rt0(this, 405, "blue"));
                arrayList4.add(new rt0(this, 406, "yellow"));
                arrayList4.add(new rt0(this, 407, "pink"));
                arrayList4.add(new rt0(this, 408, "violet"));
                arrayList4.add(new rt0(this, 409, "black"));
                return arrayList4;
            case 500:
                ArrayList arrayList5 = new ArrayList();
                arrayList5.add(new rt0(this, 501, "white"));
                arrayList5.add(new rt0(this, 502, "yellow"));
                arrayList5.add(new rt0(this, 503, "green"));
                arrayList5.add(new rt0(this, 504, "blue"));
                arrayList5.add(new rt0(this, 505, "red"));
                arrayList5.add(new rt0(this, 506, "purple"));
                return arrayList5;
            case 580:
            case 600:
            case 620:
            case 740:
            case 760:
            case 780:
                ArrayList arrayList6 = new ArrayList();
                while (i <= 20) {
                    arrayList6.add(new rt0(this, iA + i, null));
                    i++;
                }
                return arrayList6;
            case 700:
                ArrayList arrayList7 = new ArrayList();
                arrayList7.add(new rt0(this, 701, "red"));
                arrayList7.add(new rt0(this, 702, "green"));
                return arrayList7;
            default:
                int iE = e(iA);
                int iX = rt0.x(iE);
                if (iX == 1) {
                    ArrayList arrayList8 = new ArrayList();
                    while (i <= 20) {
                        arrayList8.add(new rt0(this, jl2.a(iA, i, 3), null));
                        i++;
                    }
                    return arrayList8;
                }
                if (iX == 2) {
                    int iG = g(iA, 1);
                    boolean zQ = rt0.q(iE);
                    if (iG != 0) {
                        ArrayList arrayList9 = new ArrayList();
                        while (i <= 20) {
                            if (zQ || iG != i) {
                                arrayList9.add(new rt0(this, jl2.a(iA, i, 5), null));
                            }
                            i++;
                        }
                        return arrayList9;
                    }
                } else if (g(iA, 1) != 0 && g(iA, 2) != 0) {
                    ArrayList arrayList10 = new ArrayList();
                    while (i <= 20) {
                        arrayList10.add(new rt0(this, jl2.a(iA, i, 7), null));
                        i++;
                    }
                    return arrayList10;
                }
                return null;
        }
    }

    @Override // defpackage.il2
    public ArrayList c() {
        int iA = a();
        if (iA == 8000) {
            ArrayList arrayList = new ArrayList();
            arrayList.add(new ot0(801));
            arrayList.add(new ot0(802));
            arrayList.add(new ot0(803));
            return arrayList;
        }
        if (iA == 3000) {
            ArrayList arrayList2 = new ArrayList();
            arrayList2.add(new ot0(300));
            arrayList2.add(new ot0(310));
            return arrayList2;
        }
        if (iA == 7000) {
            ArrayList arrayList3 = new ArrayList();
            arrayList3.add(new ot0(700));
            arrayList3.add(new ot0(780));
            arrayList3.add(new ot0(760));
            return arrayList3;
        }
        int iX = rt0.x(e(iA));
        int i = 1;
        if (iX <= 1) {
            return null;
        }
        if (g(iA, 1) == 0) {
            ArrayList arrayList4 = new ArrayList();
            while (i <= 20) {
                arrayList4.add(new ot0(jl2.a(iA, i, 3)));
                i++;
            }
            return arrayList4;
        }
        if (iX <= 2 || g(iA, 2) != 0) {
            return null;
        }
        ArrayList arrayList5 = new ArrayList();
        while (i <= 20) {
            arrayList5.add(new ot0(jl2.a(iA, i, 5)));
            i++;
        }
        return arrayList5;
    }

    public int f() {
        return e(a());
    }

    public Bitmap h(fl2 fl2Var, SparseArray sparseArray, SparseArray sparseArray2) {
        int iC;
        rt0 rt0Var;
        int iA = a();
        int iE = e(iA);
        if (iA == iE || iE == 0) {
            switch (iA) {
                case 100:
                    iC = 110;
                    break;
                case 200:
                    iC = jl2.c(200, 1, 9);
                    break;
                case 210:
                    iC = jl2.d(210, 12, 4, 4);
                    break;
                case 300:
                    iC = 303;
                    break;
                case 310:
                    iC = 317;
                    break;
                case 400:
                    iC = 408;
                    break;
                case 500:
                    iC = 501;
                    break;
                case 580:
                    iC = 582;
                    break;
                case 600:
                    iC = 617;
                    break;
                case 620:
                    iC = 638;
                    break;
                case 650:
                    iC = jl2.c(650, 13, 4);
                    break;
                case 700:
                case 7000:
                    iC = 701;
                    break;
                case 740:
                    iC = 759;
                    break;
                case 760:
                    iC = 766;
                    break;
                case 780:
                    iC = 796;
                    break;
                case 900:
                    iC = jl2.c(900, 6, 20);
                    break;
                case 3000:
                    iC = 315;
                    break;
                case 8000:
                    iC = jl2.b(801, 6);
                    break;
                default:
                    switch (iA) {
                        case 801:
                            iC = jl2.b(801, 16);
                            break;
                        case 802:
                            iC = jl2.c(802, 6, 18);
                            break;
                        case 803:
                            iC = jl2.c(803, 10, 3);
                            break;
                        case 804:
                            iC = jl2.d(804, 4, 6, 14);
                            break;
                        case 805:
                            iC = jl2.b(805, 18);
                            break;
                        default:
                            iC = 0;
                            break;
                    }
            }
        } else {
            int iG = g(iA, 1);
            if (iE == 210) {
                int iG2 = g(iA, 2);
                int iG3 = g(iA, 3);
                if (iG2 == 0) {
                    iG2 = iG == 18 ? 20 : 18;
                }
                if (iG3 == 0) {
                    iG3 = iG != 18 ? 18 : 20;
                }
                iC = jl2.d(iE, iG, iG2, iG3);
            } else if (rt0.x(iE) == 3) {
                int iG4 = g(iA, 2);
                if (iG4 == 0) {
                    iG4 = iG;
                }
                iC = jl2.d(iE, iG, iG4, iG4);
            } else if (iE == 200) {
                iC = jl2.c(iE, iG, iG != 1 ? 1 : 9);
            } else if (iE == 650) {
                iC = jl2.c(iE, iG, iG != 4 ? 4 : 3);
            } else if (iE == 900) {
                iC = jl2.c(iE, iG, iG == 20 ? 18 : 20);
            } else {
                iC = jl2.c(iE, iG, iG == 18 ? 1 : 18);
            }
        }
        if (iC == 0 || (rt0Var = (rt0) fl2Var.c(iC, sparseArray, sparseArray2)) == null) {
            return null;
        }
        return rt0Var.t(true);
    }

    public String i() {
        int iA = a();
        return App.Y1(j(iA, e(iA)));
    }

    public String j(int i, int i2) {
        int iG;
        if (i == i2 || i2 == 0) {
            switch (i) {
                case 801:
                case 802:
                case 803:
                    return "";
            }
        }
        if ((i2 != 210 && i2 != 804) || (iG = g(i, 1)) == 0) {
            return l(i, i2);
        }
        int iG2 = g(i, 2);
        if (iG2 != 0) {
            iG = iG2;
        }
        return mw.f(iG);
    }

    public String k() {
        int iA = a();
        return App.Y1(l(iA, e(iA)));
    }

    public final String l(int i, int i2) {
        if (i == i2 || i2 == 0) {
            switch (i) {
                case 100:
                    return "mafia";
                case 200:
                    return "witch";
                case 210:
                    return "wizard";
                case 300:
                    return "white";
                case 310:
                    return "colors";
                case 400:
                    return "ascot";
                case 500:
                    return "pirate";
                case 580:
                    return "beret";
                case 600:
                    return "cap";
                case 620:
                    return "rap_cap";
                case 650:
                    return "police";
                case 700:
                    return "santa";
                case 740:
                    return "bobble";
                case 760:
                    return "gnome";
                case 780:
                    return "elf";
                case 900:
                    return "headphones";
                case 3000:
                    return "posh";
                case 7000:
                    return "christmas";
                case 8000:
                    return "head_bow";
                default:
                    switch (i) {
                        case 801:
                        case 802:
                        case 803:
                            return "select_color";
                        case 804:
                            return "crown";
                        case 805:
                            return "tiara";
                    }
            }
        }
        if (i2 != 200) {
            if (i2 != 210) {
                if (i2 != 650 && i2 != 900) {
                    switch (i2) {
                        case 802:
                        case 803:
                            break;
                        case 804:
                            break;
                        default:
                            return "";
                    }
                }
            }
            int iG = g(i, 2);
            if (iG == 0) {
                return j(i, i2);
            }
            return mw.e(g(i, 1)) + "-" + mw.e(iG);
        }
        return mw.f(g(i, 1));
    }
}
