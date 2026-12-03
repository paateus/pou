package defpackage;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import me.pou.app.App;
import org.chromium.net.NetworkException;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes3.dex */
public class kj1 extends jl2 {

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    public class a implements bm {
        public final /* synthetic */ Bitmap a;
        public final /* synthetic */ Bitmap b;
        public final /* synthetic */ kj1 c;

        public a(kj1 kj1Var, Bitmap bitmap, Bitmap bitmap2) {
            this.a = bitmap;
            this.b = bitmap2;
            this.c = kj1Var;
        }

        public void a(Canvas canvas) {
            new ez2(this.a).f(canvas);
            new ez2(this.b).f(canvas);
        }
    }

    public kj1(il2 il2Var, int i) {
        super(il2Var, i);
    }

    public static int b(int i, int i2) {
        return (i2 * 1000) + i;
    }

    public static int c(int i, int i2, int i3) {
        return i == 300 ? (i2 * 1000) + i + i3 : (i3 * 100000) + (i2 * 1000) + i;
    }

    private Bitmap u(String str, float f) {
        if (f == 1.0f) {
            return n23.t("neckwears/" + str + ".png");
        }
        String str2 = "neckwears/" + f + "/" + str;
        Bitmap bitmapW1 = App.W1(str2, "6");
        if (bitmapW1 != null) {
            return bitmapW1;
        }
        Bitmap bitmapH = n23.h(n23.t("neckwears/" + str + ".png"), f);
        App.C3(bitmapH, str2, "6");
        return bitmapH;
    }

    @Override // defpackage.jl2
    public int j() {
        return 30;
    }

    @Override // defpackage.jl2
    public int k(j2 j2Var) {
        int iF = f();
        int iN = n(iF);
        if (iN == 100) {
            return 4999;
        }
        if (iN == 200) {
            switch (iF - 200) {
                case 1:
                case 2:
                    return 3999;
                case 3:
                case 4:
                    return 4499;
                case 5:
                case NetworkException.ERROR_CONNECTION_TIMED_OUT /* 6 */:
                    return 4999;
                default:
                    return 0;
            }
        }
        if (iN == 300) {
            return q(2, iF) == 0 ? 1499 : 2999;
        }
        switch (iN) {
            case 400:
                return 1999;
            case 401:
                return 2499;
            case 402:
                return 2999;
            case 403:
                return 3999;
            default:
                return 0;
        }
    }

    @Override // defpackage.jl2
    public int l(j2 j2Var) {
        int iN = n(f());
        if (iN == 100) {
            return 80;
        }
        if (iN == 200) {
            return 60;
        }
        if (iN == 300) {
            return 20;
        }
        switch (iN) {
        }
        return 60;
    }

    public int n(int i) {
        int i2 = i % 1000;
        return i2 < 400 ? (i2 / 100) * 100 : i2;
    }

    public Bitmap o(float f) {
        int iF = f();
        int iN = n(iF);
        if (iN == 200) {
            Bitmap bitmapT = n23.t("neckwears/" + iN + "/" + (iF - iN) + ".png");
            return f == 1.0f ? bitmapT : n23.h(bitmapT, f);
        }
        String str = "neckwears/" + f;
        String str2 = "" + iF;
        Bitmap bitmapW1 = App.W1(str, str2);
        if (bitmapW1 != null) {
            return bitmapW1;
        }
        Bitmap bitmapP = p(iF, iN, 1, q(1, iF), f);
        int iQ = q(2, iF);
        if (iQ > 0 && bitmapP != null) {
            Bitmap bitmapP2 = p(iF, iN, 2, iQ, f);
            bitmapP = n23.j(bitmapP2.getWidth(), bitmapP2.getHeight(), new a(this, bitmapP, bitmapP2));
        }
        App.C3(bitmapP, str, str2);
        return bitmapP;
    }

    public final Bitmap p(int i, int i2, int i3, int i4, float f) {
        if (i3 == 1) {
            switch (i2) {
                case 401:
                case 402:
                case 403:
                    i2 = 400;
                    break;
            }
        }
        String strConcat = i2 + "/l" + i3;
        if (i3 == 2) {
            switch (i2) {
                case 401:
                case 402:
                case 403:
                    strConcat = "400/".concat(strConcat);
                    break;
            }
        }
        if (i4 == 6) {
            return u(strConcat, f);
        }
        String str = "neckwears/" + f + "/" + strConcat;
        String str2 = "" + i4;
        Bitmap bitmapW1 = App.W1(str, str2);
        if (bitmapW1 != null) {
            return bitmapW1;
        }
        Bitmap bitmapB = mw.b(u(strConcat, f), i4, i2 == 100);
        App.C3(bitmapB, str, str2);
        return bitmapB;
    }

    public int q(int i, int i2) {
        int i3 = i2 % 1000;
        if (i3 < 400) {
            if (i3 >= 300) {
                if (i == 1) {
                    return i2 / 1000;
                }
                if (i == 2) {
                    return i2 % 100;
                }
            }
            if (i == 1) {
                return i2 % 100;
            }
        }
        return i == 1 ? (i2 / 1000) % 100 : i == 2 ? (i2 / 100000) % 100 : i2 / 10000000;
    }

    public String r() {
        int iF = f();
        int iN = n(iF);
        if (iN == 200) {
            return "Lei " + (iF - iN);
        }
        int iQ = q(1, iF);
        if (iQ == 0) {
            return "";
        }
        String strE = mw.e(iQ);
        int iQ2 = q(2, iF);
        if (iQ2 == 0) {
            return strE;
        }
        int iQ3 = q(3, iF);
        if (iQ3 != 0) {
            return mw.e(iQ3);
        }
        return strE + "-" + mw.e(iQ2);
    }

    public int s() {
        return 0;
    }

    public int t() {
        int iN = n(f());
        if (iN == 100) {
            return -11;
        }
        if (iN == 200) {
            return -32;
        }
        if (iN == 300) {
            return -24;
        }
        switch (iN) {
            case 400:
            case 401:
            case 402:
            case 403:
                return -20;
            default:
                return 0;
        }
    }
}
