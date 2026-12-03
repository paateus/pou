package defpackage;

import android.graphics.Bitmap;
import me.pou.app.App;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes3.dex */
public class s43 extends gl2 {
    public int o;

    public s43(int i, int i2, int i3, int i4, int i5) {
        super(17, i2, i, i4, i5);
        this.o = i3;
    }

    public static String l(int i) {
        switch (i) {
            case 0:
                return "colors";
            case 100:
                return App.Y1("patterns") + " 1";
            case 200:
                return App.Y1("patterns") + " 2";
            case 300:
                return App.Y1("patterns") + " 3";
            case 400:
                return App.Y1("patterns") + " 4";
            case 500:
                return "christmas";
            case 600:
                return "brick";
            case 620:
                return "wood";
            case 640:
                return "stone";
            case 700:
                return App.Y1("patterns") + " 5";
            case 800:
                return "valentines";
            case 830:
                return "halloween";
            case 900:
                return App.Y1("patterns") + " 6";
            case 920:
                return App.Y1("patterns") + " 7";
            default:
                return "";
        }
    }

    public Bitmap k(App app) {
        int i = this.d;
        if (i != 600 && i != 620 && i != 640) {
            return n23.t("wallpapers/" + this.c + ".png");
        }
        int i2 = this.c - i;
        if (i2 == 1 || i2 == 6 || i2 == 18 || i2 == 19) {
            return n23.t("wallpapers/" + this.d + "/" + mw.f(i2) + ".png");
        }
        String str = this.c + "";
        Bitmap bitmapW1 = App.W1("wallpapers", str);
        if (bitmapW1 != null) {
            return bitmapW1;
        }
        Bitmap bitmapD = n23.d(n23.t("wallpapers/" + this.d + "/red.png"), mw.d(i2), i2 == 2 ? 0.5f : 1.0f);
        if (bitmapD != null) {
            App.C3(bitmapD, "wallpapers", str);
        }
        return bitmapD;
    }

    public String m(App app) {
        int i = this.d;
        return (i == 600 || i == 620 || i == 640) ? app.b2(mw.f(this.c - i)) : "";
    }
}
