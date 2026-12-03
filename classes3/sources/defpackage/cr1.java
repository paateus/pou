package defpackage;

import android.graphics.Bitmap;
import me.pou.app.App;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes3.dex */
public class cr1 extends gl2 {
    public cr1(int i, int i2, int i3, int i4) {
        super(20, i2, i, i3, i4);
    }

    public static String l(int i) {
        return i != 100 ? "" : App.Y1("phones");
    }

    public Bitmap k(App app) {
        int i = this.c - this.d;
        if (i == 1 || i == 2 || i == 6 || i == 18 || i == 19) {
            return n23.t("phones/" + this.d + "/" + mw.f(i) + ".png");
        }
        String str = this.c + "";
        Bitmap bitmapW1 = App.W1("phones", str);
        if (bitmapW1 != null) {
            return bitmapW1;
        }
        Bitmap bitmapE = n23.e(n23.t("phones/" + this.d + "/red.png"), mw.d(i), 1.0f, true);
        if (bitmapE != null) {
            App.C3(bitmapE, "phones", str);
        }
        return bitmapE;
    }

    public String m(App app) {
        int i = this.d;
        return i != 100 ? "" : app.b2(mw.f(this.c - i));
    }
}
