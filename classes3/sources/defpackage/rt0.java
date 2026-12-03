package defpackage;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.text.TextUtils;
import me.pou.app.App;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes3.dex */
public class rt0 extends jl2 {
    public String c;

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    public class a implements bm {
        public final /* synthetic */ Bitmap a;
        public final /* synthetic */ int b;
        public final /* synthetic */ int c;
        public final /* synthetic */ boolean d;
        public final /* synthetic */ int e;
        public final /* synthetic */ int f;
        public final /* synthetic */ rt0 g;

        public a(rt0 rt0Var, Bitmap bitmap, int i, int i2, boolean z, int i3, int i4) {
            this.a = bitmap;
            this.b = i;
            this.c = i2;
            this.d = z;
            this.e = i3;
            this.f = i4;
            this.g = rt0Var;
        }

        public void a(Canvas canvas) {
            new ez2(this.a).f(canvas);
            rt0 rt0Var = this.g;
            new ez2(rt0Var.v(this.b, 2, rt0Var.u(this.c, 2), this.d)).f(canvas);
            if (this.e > 2) {
                rt0 rt0Var2 = this.g;
                new ez2(rt0Var2.v(this.b, 3, rt0Var2.u(this.c, 3), this.d)).f(canvas);
                return;
            }
            int i = this.b;
            if (i == 803) {
                new ez2(this.g.v(i, 3, this.f, this.d)).f(canvas);
            } else if (i == 200) {
                new ez2(this.g.v(i, 3, 6, this.d)).f(canvas);
            }
        }
    }

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    public class b implements bm {
        public final /* synthetic */ Bitmap a;
        public final /* synthetic */ int b;
        public final /* synthetic */ boolean c;
        public final /* synthetic */ rt0 d;

        public b(rt0 rt0Var, Bitmap bitmap, int i, boolean z) {
            this.a = bitmap;
            this.b = i;
            this.c = z;
            this.d = rt0Var;
        }

        public void a(Canvas canvas) {
            new ez2(this.a).f(canvas);
            new ez2(this.d.r(this.b + "/o", this.c)).f(canvas);
        }
    }

    public rt0(il2 il2Var, int i, String str) {
        super(il2Var, i);
        this.c = str;
    }

    public static boolean q(int i) {
        return i == 650 || i == 900;
    }

    private int s() {
        return ((ot0) this.a).f();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public int u(int i, int i2) {
        int iS = s();
        return (iS == 580 || iS == 600 || iS == 620 || iS == 740 || iS == 760 || iS == 780) ? i - iS : i2 == 1 ? (i / 1000) % 100 : i2 == 2 ? (i / 100000) % 100 : i / 10000000;
    }

    public static int x(int i) {
        if (i == 200) {
            return 2;
        }
        if (i == 210) {
            return 3;
        }
        if (i == 650 || i == 900) {
            return 2;
        }
        switch (i) {
            case 802:
            case 803:
                return 2;
            case 804:
                return 3;
            default:
                return 1;
        }
    }

    @Override // defpackage.jl2
    public int j() {
        return 11;
    }

    @Override // defpackage.jl2
    public int k(j2 j2Var) {
        int iF = f();
        int iS = s();
        switch (iS) {
            case 100:
                switch (iF) {
                    case 101:
                        return 499;
                    case 102:
                    case 103:
                    case 104:
                        return 999;
                    case 105:
                    case 106:
                    case 112:
                    case 113:
                    case 114:
                    case 115:
                        return 1499;
                    case 107:
                        return 1999;
                    case 108:
                        return 2499;
                    case 109:
                        return 2999;
                    case 110:
                        return 3499;
                    case 111:
                        return 3999;
                    default:
                        return 0;
                }
            case 200:
            case 210:
                return 1999;
            case 300:
                return 2499;
            case 310:
                return 2999;
            case 400:
                return 3999;
            case 500:
                return iF == 501 ? 999 : 1499;
            case 580:
                return 2499;
            case 600:
                return 1499;
            case 620:
                return 2999;
            case 650:
                return 2499;
            case 700:
                return 3999;
            case 740:
                return 1499;
            case 760:
            case 780:
                return 3499;
            case 900:
                return 2999;
            default:
                switch (iS) {
                    case 801:
                        return 499;
                    case 802:
                        return 599;
                    case 803:
                        return 699;
                    case 804:
                        return 2999;
                    case 805:
                        return 4999;
                    default:
                        return 0;
                }
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Removed duplicated region for block: B:22:0x003a A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:34:0x0049 A[RETURN] */
    @Override // defpackage.jl2
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public int l(j2 j2Var) {
        int iF = f();
        int iD = zp2.w0.d() + 1;
        int iS = s();
        switch (iS) {
            case 100:
                switch (iF) {
                    case 101:
                        return 1;
                    case 102:
                    case 103:
                    case 104:
                        return 5;
                    case 105:
                    case 106:
                    case 112:
                    case 113:
                    case 114:
                    case 115:
                        return iD;
                    case 107:
                        return 10;
                    case 108:
                        return 15;
                    case 109:
                    case 110:
                        return 20;
                    case 111:
                        return 40;
                    default:
                        return 0;
                }
            case 200:
                return 15;
            case 210:
            case 300:
                return 20;
            case 310:
                return 25;
            case 400:
                return 35;
            case 500:
                if (iF == 501) {
                    return 30;
                }
                break;
            case 580:
            case 620:
                return 80;
            case 600:
            case 740:
                return 40;
            case 650:
                return 60;
            case 700:
                break;
            case 760:
                return 45;
            case 780:
                return 50;
            case 900:
                return 40;
            default:
                switch (iS) {
                    case 801:
                        return 20;
                    case 802:
                        return 25;
                    case 803:
                        return 30;
                    case 804:
                    case 805:
                        return 60;
                    default:
                        return 0;
                }
        }
    }

    public final Bitmap r(String str, boolean z) {
        if (!z) {
            return n23.t("hats/" + str + ".png");
        }
        String str2 = "hats/previews/" + str;
        Bitmap bitmapW1 = App.W1(str2, "6");
        if (bitmapW1 != null) {
            return bitmapW1;
        }
        Bitmap bitmapF = n23.f(n23.t("hats/" + str + ".png"), 315.0f, 247.5f);
        App.C3(bitmapF, str2, "6");
        return bitmapF;
    }

    public Bitmap t(boolean z) {
        Bitmap bitmapV;
        int iF = f();
        int iS = s();
        String strConcat = "hats".concat(z ? "/options" : "");
        String str = "" + iF;
        Bitmap bitmapW1 = App.W1(strConcat, str);
        if (bitmapW1 != null) {
            return bitmapW1;
        }
        if (this.c == null) {
            int iU = u(iF, 1);
            int iX = x(iS);
            if (iS == 620 && iU == 1) {
                bitmapV = r(iS + "/black", z);
            } else {
                bitmapV = v(iS, 1, iU, z);
            }
            if (iX <= 1) {
                bitmapW1 = iS == 780 ? n23.j(bitmapV.getWidth(), bitmapV.getHeight(), new b(this, bitmapV, iS, z)) : bitmapV;
            } else if (bitmapV != null) {
                bitmapW1 = n23.j(bitmapV.getWidth(), bitmapV.getHeight(), new a(this, bitmapV, iS, iF, z, iX, iU));
            }
        } else if (iF == 702) {
            bitmapW1 = mw.a(r(iS + "/red", z), 16);
        } else {
            bitmapW1 = r(iS + "/" + this.c, z);
        }
        App.C3(bitmapW1, strConcat, str);
        return bitmapW1;
    }

    public final Bitmap v(int i, int i2, int i3, boolean z) {
        String str = i + "/l" + i2;
        if (i3 == 6) {
            return r(str, z);
        }
        StringBuilder sb = new StringBuilder("hats/");
        sb.append(z ? "previews/" : "");
        sb.append(str);
        String string = sb.toString();
        String str2 = "" + i3;
        Bitmap bitmapW1 = App.W1(string, str2);
        if (bitmapW1 != null) {
            return bitmapW1;
        }
        Bitmap bitmapA = mw.a(r(str, z), i3);
        App.C3(bitmapA, string, str2);
        return bitmapA;
    }

    public String w() {
        String str = this.c;
        if (str != null) {
            boolean zContains = str.contains("-");
            String str2 = this.c;
            if (!zContains) {
                return App.Y1(str2);
            }
            String[] strArrSplit = str2.split("-");
            String[] strArr = new String[strArrSplit.length];
            for (int i = 0; i < strArrSplit.length; i++) {
                strArr[i] = App.Y1(strArrSplit[i]);
            }
            return TextUtils.join("-", strArr);
        }
        int iF = f();
        int iF2 = ((ot0) this.a).f();
        if (iF2 == 580 || iF2 == 600 || iF2 == 620 || iF2 == 740 || iF2 == 760 || iF2 == 780) {
            return mw.e(iF - iF2);
        }
        int i2 = iF / 1000;
        int i3 = i2 % 100;
        if (i3 == 0) {
            return "";
        }
        String strE = mw.e(i3);
        int i4 = (i2 / 100) % 100;
        if (i4 == 0) {
            return strE;
        }
        int i5 = (i2 / 10000) % 100;
        if (i5 != 0) {
            return mw.e(i5);
        }
        return strE + "-" + mw.e(i4);
    }

    public int y() {
        int iS = s();
        if (iS == 300 || iS == 310) {
            return 40;
        }
        if (iS == 400) {
            return 25;
        }
        if (iS == 580) {
            return 11;
        }
        if (iS == 600) {
            return -20;
        }
        if (iS == 620) {
            return -30;
        }
        if (iS == 700) {
            return 20;
        }
        if (iS == 760) {
            return 5;
        }
        if (iS == 780) {
            return 1;
        }
        switch (iS) {
            case 801:
            case 802:
            case 803:
                return -50;
            default:
                return 0;
        }
    }

    public int z() {
        int iS = s();
        switch (iS) {
            case 100:
            case 500:
                return -160;
            case 200:
            case 210:
                return -187;
            case 300:
            case 310:
            case 400:
                return -150;
            case 580:
                return -135;
            case 600:
                return -147;
            case 620:
                return -156;
            case 650:
                return -158;
            case 700:
                return -170;
            case 740:
                return -180;
            case 760:
                return -205;
            case 780:
                return -210;
            case 900:
                return -122;
            default:
                switch (iS) {
                    case 801:
                    case 802:
                    case 803:
                        return -130;
                    case 804:
                        return -153;
                    case 805:
                        return -145;
                    default:
                        return 0;
                }
        }
    }
}
