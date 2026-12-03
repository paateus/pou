package defpackage;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import me.pou.app.App;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes3.dex */
public class eu0 extends jl2 {

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    public class a implements bm {
        public final /* synthetic */ Bitmap a;
        public final /* synthetic */ int b;
        public final /* synthetic */ int c;
        public final /* synthetic */ boolean d;
        public final /* synthetic */ int e;
        public final /* synthetic */ eu0 f;

        public a(eu0 eu0Var, Bitmap bitmap, int i, int i2, boolean z, int i3) {
            this.a = bitmap;
            this.b = i;
            this.c = i2;
            this.d = z;
            this.e = i3;
            this.f = eu0Var;
        }

        public void a(Canvas canvas) {
            new ez2(this.a).f(canvas);
            new ez2(this.f.s(this.c, 2, this.f.r(this.b, 2), this.d)).f(canvas);
            if (this.e > 2) {
                eu0 eu0Var = this.f;
                new ez2(eu0Var.s(this.c, 3, eu0Var.r(this.b, 3), this.d)).f(canvas);
            }
        }
    }

    public eu0(il2 il2Var, int i) {
        super(il2Var, i);
    }

    private int p(int i) {
        return i % 1000;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public int r(int i, int i2) {
        return i2 == 1 ? (i / 1000) % 100 : i2 == 2 ? (i / 100000) % 100 : i / 10000000;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public Bitmap s(int i, int i2, int i3, boolean z) {
        String str = i + "/l" + i2;
        if (i3 == 6) {
            return x(str, z);
        }
        StringBuilder sb = new StringBuilder("headbands/");
        sb.append(z ? "previews/" : "");
        sb.append(str);
        String string = sb.toString();
        String str2 = "" + i3;
        Bitmap bitmapW1 = App.W1(string, str2);
        if (bitmapW1 != null) {
            return bitmapW1;
        }
        Bitmap bitmapA = mw.a(x(str, z), i3);
        App.C3(bitmapA, string, str2);
        return bitmapA;
    }

    private int u(int i) {
        return (i == 3 || i == 4 || i == 5) ? 2 : 1;
    }

    private Bitmap x(String str, boolean z) {
        if (!z) {
            return n23.t("headbands/" + str + ".png");
        }
        String str2 = "headbands/previews/" + str;
        Bitmap bitmapW1 = App.W1(str2, "6");
        if (bitmapW1 != null) {
            return bitmapW1;
        }
        Bitmap bitmapF = n23.f(n23.t("headbands/" + str + ".png"), 315.0f, 247.5f);
        App.C3(bitmapF, str2, "6");
        return bitmapF;
    }

    @Override // defpackage.jl2
    public int j() {
        return 10;
    }

    @Override // defpackage.jl2
    public int k(j2 j2Var) {
        int iP = p(f());
        if (iP == 1) {
            return 399;
        }
        if (iP == 2) {
            return 499;
        }
        if (iP == 3) {
            return 699;
        }
        if (iP != 4) {
            return iP != 5 ? 0 : 1199;
        }
        return 999;
    }

    @Override // defpackage.jl2
    public int l(j2 j2Var) {
        int iP = p(f());
        if (iP == 1) {
            return 30;
        }
        if (iP == 2) {
            return 35;
        }
        if (iP == 3) {
            return 45;
        }
        if (iP != 4) {
            return iP != 5 ? 0 : 55;
        }
        return 50;
    }

    public Bitmap q(boolean z) {
        int iF = f();
        int iP = p(iF);
        String strConcat = "headbands".concat(z ? "/options" : "");
        String str = "" + f();
        Bitmap bitmapW1 = App.W1(strConcat, str);
        if (bitmapW1 != null) {
            return bitmapW1;
        }
        int iR = r(iF, 1);
        int iU = u(iP);
        Bitmap bitmapS = s(iP, 1, iR, z);
        if (iU <= 1) {
            bitmapW1 = bitmapS;
        } else if (bitmapS != null) {
            bitmapW1 = n23.j(bitmapS.getWidth(), bitmapS.getHeight(), new a(this, bitmapS, iF, iP, z, iU));
        }
        App.C3(bitmapW1, strConcat, str);
        return bitmapW1;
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
        return 0;
    }

    public int w() {
        int iP = p(f());
        if (iP == 1) {
            return -120;
        }
        if (iP == 2) {
            return -126;
        }
        if (iP == 3) {
            return -125;
        }
        if (iP != 4) {
            return iP != 5 ? 0 : -125;
        }
        return -127;
    }
}
