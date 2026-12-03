package defpackage;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import me.pou.app.App;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes3.dex */
public class xd0 extends jl2 {

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    public class a implements bm {
        public final /* synthetic */ Bitmap a;
        public final /* synthetic */ xd0 b;

        public a(xd0 xd0Var, Bitmap bitmap) {
            this.a = bitmap;
            this.b = xd0Var;
        }

        public void a(Canvas canvas) {
            new ez2(this.b.r()).f(canvas);
            new ez2(this.a).f(canvas);
        }
    }

    public xd0(il2 il2Var, int i) {
        super(il2Var, i);
    }

    @Override // defpackage.jl2
    public int j() {
        return 5;
    }

    @Override // defpackage.jl2
    public int k(j2 j2Var) {
        int iU = u();
        return s() > 0 ? iU + 100 : iU;
    }

    @Override // defpackage.jl2
    public int l(j2 j2Var) {
        int iN = n();
        if (iN == 10) {
            return 8;
        }
        if (iN == 20) {
            return 16;
        }
        if (iN == 50) {
            return 24;
        }
        if (iN == 60) {
            return 32;
        }
        if (iN != 30) {
            return iN != 31 ? 1 : 48;
        }
        return 38;
    }

    public int n() {
        return f() % 1000;
    }

    public Bitmap o() {
        if (s() == 0) {
            return p();
        }
        String str = "" + f();
        Bitmap bitmapW1 = App.W1("eyeglasses", str);
        if (bitmapW1 != null) {
            return bitmapW1;
        }
        Bitmap bitmapP = p();
        if (bitmapP != null) {
            bitmapW1 = n23.j(bitmapP.getWidth(), bitmapP.getHeight(), new a(this, bitmapP));
        }
        App.C3(bitmapW1, "eyeglasses", str);
        return bitmapW1;
    }

    public Bitmap p() {
        int iN = n();
        int iQ = q();
        if (iQ == 6) {
            return n23.t("eyeglasses/" + iN + "/red.png");
        }
        String str = iN + "f" + iQ;
        Bitmap bitmapW1 = App.W1("eyeglasses", str);
        if (bitmapW1 != null) {
            return bitmapW1;
        }
        Bitmap bitmapA = mw.a(n23.t("eyeglasses/" + iN + "/red.png"), iQ);
        App.C3(bitmapA, "eyeglasses", str);
        return bitmapA;
    }

    public int q() {
        return (f() / 1000) % 100;
    }

    public Bitmap r() {
        int iN = n();
        int iS = s();
        if (iS == 6) {
            return n23.t("eyeglasses/" + iN + "/g red.png");
        }
        String str = iN + "g" + iS;
        Bitmap bitmapW1 = App.W1("eyeglasses", str);
        if (bitmapW1 != null) {
            return bitmapW1;
        }
        Bitmap bitmapA = mw.a(n23.t("eyeglasses/" + iN + "/g red.png"), iS);
        App.C3(bitmapA, "eyeglasses", str);
        return bitmapA;
    }

    public int s() {
        return f() / 100000;
    }

    public String t() {
        String strY1 = App.Y1(mw.f(q()));
        if (!(this.a instanceof he0) || s() == 0) {
            return strY1;
        }
        return strY1 + "-" + App.Y1(mw.f(s()));
    }

    public final int u() {
        int iN = n();
        if (iN == 10) {
            return 699;
        }
        if (iN == 20) {
            return 999;
        }
        if (iN == 40) {
            return 399;
        }
        if (iN == 50) {
            return 1399;
        }
        if (iN == 60) {
            return 1999;
        }
        if (iN != 30) {
            return iN != 31 ? 1 : 4399;
        }
        return 2399;
    }

    public int v() {
        int iN = n();
        if (iN == 10) {
            return -1;
        }
        if (iN == 20 || iN == 40) {
            return 3;
        }
        if (iN == 50) {
            return -6;
        }
        if (iN != 60) {
            return (iN == 30 || iN == 31) ? 11 : 0;
        }
        return 1;
    }
}
