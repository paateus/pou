package defpackage;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import me.pou.app.App;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes3.dex */
public class hc1 extends jl2 {

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    public class a implements bm {
        public final /* synthetic */ Bitmap a;
        public final /* synthetic */ int b;
        public final /* synthetic */ int c;
        public final /* synthetic */ float d;
        public final /* synthetic */ int e;
        public final /* synthetic */ hc1 f;

        public a(hc1 hc1Var, Bitmap bitmap, int i, int i2, float f, int i3) {
            this.a = bitmap;
            this.b = i;
            this.c = i2;
            this.d = f;
            this.e = i3;
            this.f = hc1Var;
        }

        public void a(Canvas canvas) {
            new ez2(this.a).f(canvas);
            hc1 hc1Var = this.f;
            new ez2(hc1Var.s(this.b, 2, hc1Var.r(this.c, 2), this.d)).f(canvas);
            if (this.e > 2) {
                hc1 hc1Var2 = this.f;
                new ez2(hc1Var2.s(this.b, 3, hc1Var2.r(this.c, 3), this.d)).f(canvas);
            }
        }
    }

    public hc1(il2 il2Var, int i) {
        super(il2Var, i);
    }

    private int p(int i) {
        return i % 1000;
    }

    private int u(int i) {
        return (i == 4 || i == 5) ? 2 : 1;
    }

    @Override // defpackage.jl2
    public int j() {
        return 48;
    }

    @Override // defpackage.jl2
    public int k(j2 j2Var) {
        int iP = p(f());
        if (iP == 1) {
            return 999;
        }
        if (iP == 2) {
            return 1299;
        }
        if (iP == 3 || iP == 4) {
            return 1599;
        }
        return iP != 5 ? 0 : 1899;
    }

    @Override // defpackage.jl2
    public int l(j2 j2Var) {
        int iP = p(f());
        if (iP == 1) {
            return 50;
        }
        if (iP == 2) {
            return 60;
        }
        if (iP == 3) {
            return 70;
        }
        if (iP != 4) {
            return iP != 5 ? 0 : 80;
        }
        return 75;
    }

    public Bitmap q(float f) {
        int iF = f();
        int iP = p(iF);
        String str = "masks/s" + f;
        String str2 = "" + iF;
        Bitmap bitmapW1 = App.W1(str, str2);
        if (bitmapW1 != null) {
            return bitmapW1;
        }
        int iR = r(iF, 1);
        int iU = u(iP);
        Bitmap bitmapS = s(iP, 1, iR, f);
        if (iU <= 1) {
            bitmapW1 = bitmapS;
        } else if (bitmapS != null) {
            bitmapW1 = n23.j(bitmapS.getWidth(), bitmapS.getHeight(), new a(this, bitmapS, iP, iF, f, iU));
        }
        App.C3(bitmapW1, str, str2);
        return bitmapW1;
    }

    public final int r(int i, int i2) {
        return i2 == 1 ? (i / 1000) % 100 : i2 == 2 ? (i / 100000) % 100 : i / 10000000;
    }

    public final Bitmap s(int i, int i2, int i3, float f) {
        String str = i + "/l" + i2;
        if (i3 == 6) {
            return w(str, f);
        }
        String str2 = "masks/s" + f + "/" + str;
        String str3 = "" + i3;
        Bitmap bitmapW1 = App.W1(str2, str3);
        if (bitmapW1 != null) {
            return bitmapW1;
        }
        Bitmap bitmapA = mw.a(w(str, f), i3);
        App.C3(bitmapA, str2, str3);
        return bitmapA;
    }

    public String t() {
        int iF = f() / 1000;
        int i = iF % 100;
        if (i == 0) {
            return "";
        }
        String strE = mw.e(i);
        int i2 = (iF / 100) % 100;
        if (i2 == 0) {
            return strE;
        }
        int i3 = (iF / 10000) % 100;
        if (i3 != 0) {
            return mw.e(i3);
        }
        return strE + "-" + mw.e(i2);
    }

    public int v() {
        int iP = p(f());
        if (iP == 2) {
            return -3;
        }
        if (iP != 3) {
            return iP != 5 ? 0 : -14;
        }
        return -17;
    }

    public final Bitmap w(String str, float f) {
        if (f == 1.0f) {
            return n23.t("masks/" + str + ".png");
        }
        String str2 = "masks/s" + f + "/" + str;
        Bitmap bitmapW1 = App.W1(str2, "6");
        if (bitmapW1 != null) {
            return bitmapW1;
        }
        Bitmap bitmapH = n23.h(n23.t("masks/" + str + ".png"), f);
        App.C3(bitmapH, str2, "6");
        return bitmapH;
    }
}
