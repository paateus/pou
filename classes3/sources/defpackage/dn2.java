package defpackage;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import me.pou.app.App;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes3.dex */
public class dn2 extends jl2 {

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    public class a implements bm {
        public final /* synthetic */ Bitmap a;
        public final /* synthetic */ int b;
        public final /* synthetic */ int c;
        public final /* synthetic */ float d;
        public final /* synthetic */ dn2 e;

        public a(dn2 dn2Var, Bitmap bitmap, int i, int i2, float f) {
            this.a = bitmap;
            this.b = i;
            this.c = i2;
            this.d = f;
            this.e = dn2Var;
        }

        public void a(Canvas canvas) {
            new ez2(this.a).f(canvas);
            dn2 dn2Var = this.e;
            new ez2(dn2Var.u(this.b, dn2Var.s(this.c, 2), this.d)).f(canvas);
        }
    }

    public dn2(il2 il2Var, int i) {
        super(il2Var, i);
    }

    private int q(int i) {
        return i % 1000;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public int s(int i, int i2) {
        return i2 == 1 ? (i / 1000) % 100 : i2 == 2 ? (i / 100000) % 100 : i / 10000000;
    }

    private Bitmap v(String str, float f) {
        if (f == 1.0f) {
            return n23.t("skateboards/w/" + str + ".png");
        }
        String str2 = "skateboards/w/s" + f + "/" + str;
        Bitmap bitmapW1 = App.W1(str2, "6");
        if (bitmapW1 != null) {
            return bitmapW1;
        }
        Bitmap bitmapH = n23.h(n23.t("skateboards/w/" + str + ".png"), f);
        App.C3(bitmapH, str2, "6");
        return bitmapH;
    }

    @Override // defpackage.jl2
    public int j() {
        return 47;
    }

    @Override // defpackage.jl2
    public int k(j2 j2Var) {
        int iQ = q(f());
        if (iQ == 1) {
            return 299;
        }
        if (iQ == 2 || iQ == 3) {
            return 349;
        }
        return (iQ == 4 || iQ == 5) ? 599 : 0;
    }

    @Override // defpackage.jl2
    public int l(j2 j2Var) {
        int iQ = q(f());
        if (iQ == 1) {
            return 20;
        }
        if (iQ == 2 || iQ == 3) {
            return 40;
        }
        return (iQ == 4 || iQ == 5) ? 60 : 0;
    }

    public final Bitmap p(int i, float f) {
        if (i == 6) {
            return v("b", f);
        }
        String str = "skateboards/w/s" + f + "/b";
        String str2 = "" + i;
        Bitmap bitmapW1 = App.W1(str, str2);
        if (bitmapW1 != null) {
            return bitmapW1;
        }
        Bitmap bitmapA = mw.a(v("b", f), i);
        App.C3(bitmapA, str, str2);
        return bitmapA;
    }

    public Bitmap r(float f) {
        int iF = f();
        int iQ = q(iF);
        String str = "skateboards/s" + f;
        String str2 = "" + f();
        Bitmap bitmapW1 = App.W1(str, str2);
        if (bitmapW1 != null) {
            return bitmapW1;
        }
        Bitmap bitmapP = p(s(iF, 1), f);
        if (iQ == 1) {
            bitmapW1 = bitmapP;
        } else if (bitmapP != null) {
            bitmapW1 = n23.j(bitmapP.getWidth(), bitmapP.getHeight(), new a(this, bitmapP, iQ, iF, f));
        }
        App.C3(bitmapW1, str, str2);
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

    public final Bitmap u(int i, int i2, float f) {
        String str = i + "/o";
        if (i2 == 6) {
            return v(str, f);
        }
        String str2 = "skateboards/w/s" + f + "/" + str;
        String str3 = "" + i2;
        Bitmap bitmapW1 = App.W1(str2, str3);
        if (bitmapW1 != null) {
            return bitmapW1;
        }
        Bitmap bitmapA = mw.a(v(str, f), i2);
        App.C3(bitmapA, str2, str3);
        return bitmapA;
    }
}
