package defpackage;

import android.graphics.Bitmap;
import me.pou.app.App;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes3.dex */
public class nu extends gl2 {
    public nu(int i, int i2, int i3, int i4) {
        super(26, i2, i, i3, i4);
    }

    public static String l(int i) {
        return i != 100 ? "" : "clouds";
    }

    public Bitmap k(App app) {
        int i = this.c - this.d;
        if (i != 6) {
            switch (i) {
                case 18:
                case 19:
                case 20:
                    break;
                default:
                    String str = this.c + "";
                    Bitmap bitmapW1 = App.W1("clouds", str);
                    if (bitmapW1 != null) {
                        return bitmapW1;
                    }
                    Bitmap bitmapD = n23.d(n23.t("clouds/" + this.d + "/red.png"), mw.d(i), i == 2 ? 0.5f : 1.0f);
                    if (bitmapD != null) {
                        App.C3(bitmapD, "clouds", str);
                    }
                    return bitmapD;
            }
        }
        return n23.t("clouds/" + this.d + "/" + mw.f(i) + ".png");
    }

    public int m() {
        return this.c - this.d;
    }

    public String n(App app) {
        int i = this.d;
        return i != 100 ? "" : app.b2(mw.f(this.c - i));
    }
}
