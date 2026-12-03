package defpackage;

import android.graphics.Bitmap;
import me.pou.app.App;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes3.dex */
public class vl2 extends gl2 {
    public vl2(int i, int i2, int i3, int i4) {
        super(31, i2, i, i3, i4);
    }

    public static String l(int i) {
        return i != 100 ? "" : "showers";
    }

    public Bitmap k(App app) {
        int i = this.c - this.d;
        if (i == 1 || i == 2 || i == 6 || i == 18 || i == 19) {
            return n23.t("showers/" + this.d + "/" + mw.f(i) + ".png");
        }
        String str = this.c + "";
        Bitmap bitmapW1 = App.W1("showers", str);
        if (bitmapW1 != null) {
            return bitmapW1;
        }
        Bitmap bitmapD = n23.d(n23.t("showers/" + this.d + "/red.png"), mw.d(i), i == 2 ? 0.5f : 1.0f);
        if (bitmapD != null) {
            App.C3(bitmapD, "showers", str);
        }
        return bitmapD;
    }

    public String m(App app) {
        int i = this.d;
        return i != 100 ? "" : app.b2(mw.f(this.c - i));
    }

    public int n() {
        return 20;
    }

    public int o() {
        return 20;
    }
}
