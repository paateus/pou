package defpackage;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import me.pou.app.App;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes3.dex */
public class o73 extends jl2 {

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    public class a implements bm {
        public final /* synthetic */ Bitmap a;
        public final /* synthetic */ int b;
        public final /* synthetic */ int c;
        public final /* synthetic */ int d;
        public final /* synthetic */ boolean e;
        public final /* synthetic */ o73 f;

        public a(o73 o73Var, Bitmap bitmap, int i, int i2, int i3, boolean z) {
            this.a = bitmap;
            this.b = i;
            this.c = i2;
            this.d = i3;
            this.e = z;
            this.f = o73Var;
        }

        public void a(Canvas canvas) {
            new ez2(this.a).f(canvas);
            int iT = this.f.t(this.b, 2);
            int i = this.c;
            if (i != 100 || this.d != iT) {
                new ez2(this.f.s(this.b, i, 2, iT, this.e)).f(canvas);
            }
            o73 o73Var = this.f;
            int i2 = this.b;
            new ez2(o73Var.s(i2, this.c, 3, o73Var.t(i2, 3), this.e)).f(canvas);
        }
    }

    public o73(il2 il2Var, int i) {
        super(il2Var, i);
    }

    private int p(int i) {
        return i % 1000;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public int t(int i, int i2) {
        return i2 == 1 ? (i / 1000) % 100 : i2 == 2 ? (i / 100000) % 100 : i / 10000000;
    }

    private Bitmap v(String str, boolean z) {
        if (!z) {
            return n23.t("wigs/" + str + ".png");
        }
        String str2 = "wigs/previews/" + str;
        Bitmap bitmapW1 = App.W1(str2, "6");
        if (bitmapW1 != null) {
            return bitmapW1;
        }
        Bitmap bitmapF = n23.f(n23.t("wigs/" + str + ".png"), 315.0f, 247.5f);
        App.C3(bitmapF, str2, "6");
        return bitmapF;
    }

    @Override // defpackage.jl2
    public int j() {
        return 18;
    }

    @Override // defpackage.jl2
    public int k(j2 j2Var) {
        int iP = p(f());
        if (iP == 10) {
            return 399;
        }
        if (iP == 20) {
            return 599;
        }
        if (iP == 30) {
            return 799;
        }
        if (iP == 40) {
            return 999;
        }
        if (iP == 50) {
            return 1199;
        }
        if (iP == 60) {
            return 1399;
        }
        if (iP == 70) {
            return 1699;
        }
        if (iP == 80) {
            return 1799;
        }
        if (iP != 90) {
            return iP != 100 ? 0 : 899;
        }
        return 1899;
    }

    @Override // defpackage.jl2
    public int l(j2 j2Var) {
        int iP = p(f());
        if (iP == 10) {
            return 15;
        }
        if (iP == 20) {
            return 20;
        }
        if (iP == 30) {
            return 25;
        }
        if (iP != 40) {
            if (iP == 50) {
                return 35;
            }
            if (iP == 60) {
                return 40;
            }
            if (iP == 70) {
                return 60;
            }
            if (iP == 80) {
                return 70;
            }
            if (iP == 90) {
                return 80;
            }
            if (iP != 100) {
                return 0;
            }
        }
        return 30;
    }

    public Bitmap q(boolean z) {
        int iF = f();
        int iP = p(iF);
        String strConcat = "wigs".concat(z ? "/options" : "");
        String str = "" + f();
        Bitmap bitmapW1 = App.W1(strConcat, str);
        if (bitmapW1 != null) {
            return bitmapW1;
        }
        int iT = t(iF, 1);
        Bitmap bitmapS = s(iF, iP, 1, iT, z);
        if (iP != 100) {
            bitmapW1 = bitmapS;
        } else if (bitmapS != null) {
            bitmapW1 = n23.j(bitmapS.getWidth(), bitmapS.getHeight(), new a(this, bitmapS, iF, iP, iT, z));
        }
        App.C3(bitmapW1, strConcat, str);
        return bitmapW1;
    }

    public int r() {
        int iP = p(f());
        if (iP == 40) {
            return -5;
        }
        if (iP == 50 || iP == 60) {
            return -20;
        }
        if (iP != 70) {
            return iP != 90 ? 0 : -8;
        }
        return -30;
    }

    public final Bitmap s(int i, int i2, int i3, int i4, boolean z) {
        String str = i2 + "/l" + i3;
        if (i4 == 6) {
            return v(str, z);
        }
        StringBuilder sb = new StringBuilder("wigs/");
        sb.append(z ? "previews/" : "");
        sb.append(str);
        String string = sb.toString();
        String str2 = "" + i4;
        Bitmap bitmapW1 = App.W1(string, str2);
        if (bitmapW1 != null) {
            return bitmapW1;
        }
        Bitmap bitmapA = mw.a(v(str, z), i4);
        App.C3(bitmapA, string, str2);
        return bitmapA;
    }

    public String u() {
        int iF = f();
        return App.Y1(mw.f(t(iF, p(iF) == 100 ? 3 : 1)));
    }

    public int w() {
        int iP = p(f());
        if (iP == 10) {
            return -3;
        }
        if (iP == 30) {
            return -4;
        }
        if (iP == 40) {
            return -18;
        }
        if (iP == 80) {
            return -1;
        }
        if (iP != 90) {
            return iP != 100 ? 0 : 75;
        }
        return 10;
    }

    public int x() {
        int iP = p(f());
        if (iP == 10) {
            return -163;
        }
        if (iP == 20) {
            return -135;
        }
        if (iP == 30) {
            return -175;
        }
        if (iP == 40) {
            return -125;
        }
        if (iP == 50) {
            return -45;
        }
        if (iP == 60) {
            return -32;
        }
        if (iP == 70) {
            return -162;
        }
        if (iP == 80) {
            return -168;
        }
        if (iP != 90) {
            return iP != 100 ? 0 : -140;
        }
        return -112;
    }
}
