package defpackage;

import android.graphics.Bitmap;
import me.pou.app.App;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes3.dex */
public class il extends jl2 {
    public il(il2 il2Var, int i) {
        super(il2Var, n(il2Var.a(), i));
    }

    public static int n(int i, int i2) {
        return (i2 * 1000) + i;
    }

    public static Bitmap p(int i, int i2) {
        if (i2 == 6) {
            return n23.t("beards/" + i + ".png");
        }
        String str = i + "_" + i2;
        Bitmap bitmapW1 = App.W1("beards", str);
        if (bitmapW1 != null) {
            return bitmapW1;
        }
        Bitmap bitmapA = mw.a(n23.t("beards/" + i + ".png"), i2);
        if (bitmapA != null) {
            App.C3(bitmapA, "beards", str);
        }
        return bitmapA;
    }

    public static int w(int i) {
        return i % 1000;
    }

    @Override // defpackage.jl2
    public int j() {
        return 36;
    }

    @Override // defpackage.jl2
    public int k(j2 j2Var) {
        int iS = s();
        if (iS == 10) {
            return 299;
        }
        if (iS == 20) {
            return 599;
        }
        if (iS != 30) {
            return iS != 40 ? 0 : 1299;
        }
        return 999;
    }

    @Override // defpackage.jl2
    public int l(j2 j2Var) {
        int iS = s();
        if (iS == 10) {
            return 20;
        }
        if (iS == 20) {
            return 40;
        }
        if (iS != 30) {
            return iS != 40 ? 0 : 80;
        }
        return 60;
    }

    public Bitmap o() {
        return p(s(), r());
    }

    public int q() {
        return mw.c(r());
    }

    public int r() {
        return f() / 1000;
    }

    public int s() {
        return this.a.a();
    }

    public String t() {
        return App.Y1(mw.f(r()));
    }

    public float u() {
        return s() != 40 ? 0.0f : -31.5f;
    }

    public float v() {
        int iS = s();
        if (iS == 10) {
            return 40.0f;
        }
        if (iS == 20) {
            return 45.0f;
        }
        if (iS != 30) {
            return iS != 40 ? 0.0f : 85.0f;
        }
        return 59.0f;
    }
}
