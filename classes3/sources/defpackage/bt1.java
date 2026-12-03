package defpackage;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import me.pou.app.App;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes3.dex */
public class bt1 extends gl2 {
    public bt1(int i, int i2, int i3, int i4) {
        super(28, i2, i, i3, i4);
    }

    public static String p(int i) {
        return i != 100 ? "" : "pools";
    }

    public final Bitmap k(App app) {
        int i = this.c - this.d;
        if (i != 1 && i != 6 && i != 18 && i != 19) {
            return n23.d(n23.t("pools/" + this.d + "/red back.png"), mw.d(i), i == 2 ? 0.5f : 1.0f);
        }
        return n23.t("pools/" + this.d + "/" + mw.f(i) + " back.png");
    }

    public Bitmap l(App app) {
        String str = this.c + "";
        Bitmap bitmapW1 = App.W1("pools/back", str);
        if (bitmapW1 != null) {
            return bitmapW1;
        }
        Bitmap bitmapK = k(app);
        Bitmap bitmapM = m(app);
        Bitmap bitmapCreateBitmap = Bitmap.createBitmap(bitmapK.getWidth(), bitmapK.getHeight(), Bitmap.Config.ARGB_8888);
        Canvas canvas = new Canvas(bitmapCreateBitmap);
        new ez2(bitmapK).f(canvas);
        new ez2(bitmapM).f(canvas);
        if (bitmapCreateBitmap != null) {
            App.C3(bitmapCreateBitmap, "pools/back", str);
        }
        return bitmapCreateBitmap;
    }

    public final Bitmap m(App app) {
        return n23.t("pools/" + this.d + "/water back.png");
    }

    public int n() {
        return this.d != 100 ? 0 : 85;
    }

    public int o() {
        return this.d != 100 ? 0 : 13;
    }

    public int q() {
        return this.c - this.d;
    }

    public final Bitmap r(App app) {
        int i = this.c - this.d;
        if (i != 1 && i != 6 && i != 18 && i != 19) {
            return n23.d(n23.t("pools/" + this.d + "/red front.png"), mw.d(i), i == 2 ? 0.5f : 1.0f);
        }
        return n23.t("pools/" + this.d + "/" + mw.f(i) + " front.png");
    }

    public Bitmap s(App app) {
        String str = this.c + "";
        Bitmap bitmapW1 = App.W1("pools/front", str);
        if (bitmapW1 != null) {
            return bitmapW1;
        }
        Bitmap bitmapR = r(app);
        Bitmap bitmapT = t(app);
        Bitmap bitmapCreateBitmap = Bitmap.createBitmap(bitmapR.getWidth(), bitmapR.getHeight(), Bitmap.Config.ARGB_8888);
        Canvas canvas = new Canvas(bitmapCreateBitmap);
        new ez2(bitmapR).f(canvas);
        new ez2(bitmapT).f(canvas);
        if (bitmapCreateBitmap != null) {
            App.C3(bitmapCreateBitmap, "pools/front", str);
        }
        return bitmapCreateBitmap;
    }

    public final Bitmap t(App app) {
        return n23.t("pools/" + this.d + "/water front.png");
    }

    public String v(App app) {
        int i = this.d;
        return i != 100 ? "" : app.b2(mw.f(this.c - i));
    }

    public int w() {
        return this.d != 100 ? 0 : 80;
    }
}
