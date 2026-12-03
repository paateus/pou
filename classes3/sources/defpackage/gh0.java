package defpackage;

import android.graphics.Bitmap;
import me.pou.app.App;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes3.dex */
public class gh0 extends gl2 {
    public gh0(int i, int i2, int i3, int i4) {
        super(29, i2, i, i3, i4);
    }

    public static String l(int i) {
        return i != 100 ? "" : "floaters";
    }

    public Bitmap k(App app) {
        int i = this.c - this.d;
        if (i == 1 || i == 6 || i == 18 || i == 19) {
            return n23.t("floaters/" + this.d + "/" + mw.f(i) + ".png");
        }
        String str = this.c + "";
        Bitmap bitmapW1 = App.W1("floaters", str);
        if (bitmapW1 != null) {
            return bitmapW1;
        }
        Bitmap bitmapD = n23.d(n23.t("floaters/" + this.d + "/red.png"), mw.d(i), i == 2 ? 0.5f : 1.0f);
        if (bitmapD != null) {
            App.C3(bitmapD, "floaters", str);
        }
        return bitmapD;
    }

    public int m() {
        return this.c - this.d;
    }

    public String n(App app) {
        int i = this.d;
        return i != 100 ? "" : app.b2(mw.f(this.c - i));
    }

    public int o() {
        return this.d != 100 ? 0 : 40;
    }
}
