package defpackage;

import android.content.res.AssetManager;
import android.graphics.Bitmap;
import me.pou.app.App;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes3.dex */
public class hi0 extends gl2 {
    public hi0(int i, int i2, int i3, int i4) {
        super(24, i2, i, i3, i4);
    }

    public static Bitmap l(int i, AssetManager assetManager) {
        return n23.t("flowers/" + i + "/red.png");
    }

    public static String m(int i) {
        return i != 40 ? i != 60 ? "" : "roses" : "tulips";
    }

    public static int n(int i) {
        return i == 40 ? -8 : 0;
    }

    public static int o(int i) {
        return i == 40 ? 12 : 0;
    }

    public Bitmap k(App app) {
        int i = this.d;
        if (i != 40 && i != 60) {
            return n23.t("flowers/" + this.c + ".png");
        }
        int i2 = this.c - i;
        if (i2 == 6 || i2 == 18 || i2 == 19) {
            return n23.t("flowers/" + this.d + "/" + mw.f(i2) + ".png");
        }
        String str = this.c + "";
        Bitmap bitmapW1 = App.W1("flowers", str);
        if (bitmapW1 != null) {
            return bitmapW1;
        }
        Bitmap bitmapD = n23.d(n23.t("flowers/" + this.d + "/red.png"), mw.d(i2), 1.0f);
        if (bitmapD != null) {
            App.C3(bitmapD, "flowers", str);
        }
        return bitmapD;
    }
}
