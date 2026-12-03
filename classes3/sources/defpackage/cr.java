package defpackage;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import me.pou.app.App;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes3.dex */
public class cr extends jl2 {
    public cr(il2 il2Var, int i) {
        super(il2Var, n(il2Var.a(), i));
    }

    public static int n(int i, int i2) {
        return (i2 * 1000) + i;
    }

    public static Bitmap t() {
        return n23.t("cars/tire.png");
    }

    public static int u(int i) {
        return i % 1000;
    }

    @Override // defpackage.jl2
    public int j() {
        return 35;
    }

    @Override // defpackage.jl2
    public int k(j2 j2Var) {
        int iR = r();
        if (iR < 201) {
            return ((iR - 101) * 100) + 299;
        }
        if (iR < 301) {
            return ((iR - 201) * 200) + 1999;
        }
        return 1999;
    }

    @Override // defpackage.jl2
    public int l(j2 j2Var) {
        int iR = r();
        if (iR < 201) {
            return ((iR - 101) * 5) + 30;
        }
        if (iR < 301) {
            return ((iR - 201) * 10) + 80;
        }
        return 70;
    }

    public Bitmap o() {
        int iR = r();
        int iQ = q();
        String str = "" + f();
        Bitmap bitmapW1 = App.W1("car_wheels", str);
        if (bitmapW1 != null) {
            return bitmapW1;
        }
        Bitmap bitmapT = t();
        Bitmap bitmapT2 = n23.t("cars/wheels/" + iR + ".png");
        if (iQ != 6) {
            bitmapT2 = mw.a(bitmapT2, iQ);
        }
        if (bitmapT != null) {
            bitmapW1 = Bitmap.createBitmap(bitmapT.getWidth(), bitmapT.getHeight(), Bitmap.Config.ARGB_8888);
            Canvas canvas = new Canvas(bitmapW1);
            new ez2(bitmapT).f(canvas);
            new ez2(bitmapT2).f(canvas);
        }
        if (bitmapW1 != null) {
            App.C3(bitmapW1, "car_wheels", str);
        }
        return bitmapW1;
    }

    public int p() {
        return mw.c(q());
    }

    public int q() {
        return f() / 1000;
    }

    public int r() {
        return this.a.a();
    }

    public String s() {
        return App.Y1(mw.f(q()));
    }
}
