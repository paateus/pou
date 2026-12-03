package defpackage;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import me.pou.app.App;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes3.dex */
public class tr1 extends jl2 {

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    public class a implements bm {
        public final /* synthetic */ Bitmap a;
        public final /* synthetic */ boolean b;
        public final /* synthetic */ tr1 c;

        public a(tr1 tr1Var, Bitmap bitmap, boolean z) {
            this.a = bitmap;
            this.b = z;
            this.c = tr1Var;
        }

        public void a(Canvas canvas) {
            new ez2(this.a).f(canvas);
            new ez2(this.c.r(2, this.b)).f(canvas);
            new ez2(this.c.r(3, this.b)).f(canvas);
        }
    }

    public tr1(il2 il2Var, int i) {
        super(il2Var, i);
    }

    public static final int o(int i, int i2, int i3, int i4) {
        return (i4 * 100000) + (i3 * 1000) + i + i2;
    }

    private int p(int i) {
        return 100;
    }

    private int s(int i, int i2) {
        return i2 == 1 ? (i % 1000) - 100 : i2 == 2 ? (i / 1000) % 100 : i / 100000;
    }

    @Override // defpackage.jl2
    public int j() {
        return 45;
    }

    @Override // defpackage.jl2
    public int k(j2 j2Var) {
        return 999;
    }

    @Override // defpackage.jl2
    public int l(j2 j2Var) {
        return 20;
    }

    public Bitmap q(boolean z) {
        String strConcat = "pillows".concat(z ? "/options" : "");
        String str = "" + f();
        Bitmap bitmapW1 = App.W1(strConcat, str);
        if (bitmapW1 != null) {
            return bitmapW1;
        }
        Bitmap bitmapR = r(1, z);
        if (bitmapR != null) {
            bitmapW1 = n23.j(bitmapR.getWidth(), bitmapR.getHeight(), new a(this, bitmapR, z));
        }
        App.C3(bitmapW1, strConcat, str);
        return bitmapW1;
    }

    public final Bitmap r(int i, boolean z) {
        int iF = f();
        int iP = p(iF);
        int iS = s(iF, i);
        String str = iP + "/l" + i;
        if (iS == 6) {
            return u(str, z);
        }
        StringBuilder sb = new StringBuilder("pillows/");
        sb.append(z ? "previews/" : "");
        sb.append(str);
        String string = sb.toString();
        String str2 = "" + iS;
        Bitmap bitmapW1 = App.W1(string, str2);
        if (bitmapW1 != null) {
            return bitmapW1;
        }
        Bitmap bitmapA = mw.a(u(str, z), iS);
        App.C3(bitmapA, string, str2);
        return bitmapA;
    }

    public String t() {
        return App.Y1(mw.f(s(f(), 3)));
    }

    public final Bitmap u(String str, boolean z) {
        if (!z) {
            return n23.t("pillows/" + str + ".png");
        }
        String str2 = "pillows/previews/" + str;
        Bitmap bitmapW1 = App.W1(str2, "6");
        if (bitmapW1 != null) {
            return bitmapW1;
        }
        Bitmap bitmapF = n23.f(n23.t("pillows/" + str + ".png"), 270.0f, 225.0f);
        App.C3(bitmapF, str2, "6");
        return bitmapF;
    }

    public int v() {
        return -115;
    }
}
