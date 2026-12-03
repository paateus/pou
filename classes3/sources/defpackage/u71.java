package defpackage;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import me.pou.app.App;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes3.dex */
public class u71 extends gl2 {
    public u71(int i, int i2, int i3, int i4) {
        super(12, i2, i, i3, i4);
    }

    public static String m(int i) {
        return i != 100 ? i != 200 ? "" : "Specials" : "Round";
    }

    public final Bitmap k(App app) {
        int i = this.c - this.d;
        if (i == 1 || i == 6 || i == 18) {
            return n23.t("lamps/" + this.d + "/" + mw.f(i) + ".png");
        }
        Bitmap bitmapW1 = App.W1("lamps", this.c + "_base");
        if (bitmapW1 != null) {
            return bitmapW1;
        }
        Bitmap bitmapD = n23.d(n23.t("lamps/" + this.d + "/red.png"), mw.d(i), i == 2 ? 0.5f : 1.0f);
        if (bitmapD != null) {
            App.C3(bitmapD, "lamps", this.c + "_base");
        }
        return bitmapD;
    }

    public Bitmap l(App app) {
        if (this.d != 100) {
            return n23.t("lamps/" + this.d + "/" + this.c + "_on.png");
        }
        Bitmap bitmapW1 = App.W1("lamps", this.c + "_on");
        if (bitmapW1 != null) {
            return bitmapW1;
        }
        Bitmap bitmapK = k(app);
        Bitmap bitmapT = n23.t("lamps/" + this.d + "/light_on.png");
        if (bitmapK != null) {
            bitmapW1 = Bitmap.createBitmap(bitmapK.getWidth(), bitmapK.getHeight(), Bitmap.Config.ARGB_8888);
            Canvas canvas = new Canvas(bitmapW1);
            new ez2(bitmapK).f(canvas);
            new ez2(bitmapT).f(canvas);
        }
        if (bitmapW1 != null) {
            App.C3(bitmapW1, "lamps", this.c + "_on");
        }
        return bitmapW1;
    }

    public String n(App app) {
        int i = this.d;
        if (i == 100) {
            return app.b2(mw.f(this.c - i));
        }
        if (i != 200) {
            return "";
        }
        int i2 = this.c;
        return i2 != 201 ? i2 != 202 ? "" : "Poumpkin" : "Christmas Tree";
    }

    public Bitmap o(App app) {
        if (this.d != 100) {
            return n23.t("lamps/" + this.d + "/" + this.c + "_off.png");
        }
        Bitmap bitmapW1 = App.W1("lamps", this.c + "_off");
        if (bitmapW1 != null) {
            return bitmapW1;
        }
        Bitmap bitmapK = k(app);
        Bitmap bitmapT = n23.t("lamps/" + this.d + "/light_off.png");
        if (bitmapK != null) {
            bitmapW1 = Bitmap.createBitmap(bitmapK.getWidth(), bitmapK.getHeight(), Bitmap.Config.ARGB_8888);
            Canvas canvas = new Canvas(bitmapW1);
            new ez2(bitmapK).f(canvas);
            new ez2(bitmapT).f(canvas);
        }
        if (bitmapW1 != null) {
            App.C3(bitmapW1, "lamps", this.c + "_off");
        }
        return bitmapW1;
    }
}
