package defpackage;

import android.graphics.Bitmap;
import me.pou.app.App;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes3.dex */
public class jo2 extends gl2 {
    public jo2(int i, int i2, int i3, int i4) {
        super(19, i2, i, i3, i4);
    }

    public static String m(int i) {
        return i != 100 ? "" : "soaps";
    }

    public Bitmap k(App app) {
        int i = this.c - this.d;
        if (i == 1 || i == 6 || i == 18) {
            return n23.t("soaps/" + this.d + "/" + mw.f(i) + ".png");
        }
        String str = this.c + "";
        Bitmap bitmapW1 = App.W1("soaps", str);
        if (bitmapW1 != null) {
            return bitmapW1;
        }
        Bitmap bitmapD = n23.d(n23.t("soaps/" + this.d + "/red.png"), mw.d(i), i == 2 ? 0.5f : 1.0f);
        if (bitmapD != null) {
            App.C3(bitmapD, "soaps", str);
        }
        return bitmapD;
    }

    public Bitmap l(App app) {
        int i = this.c - this.d;
        if (i == 1 || i == 6 || i == 18) {
            return n23.t("soaps/bubble/" + mw.f(i) + ".png");
        }
        String str = i + "";
        Bitmap bitmapW1 = App.W1("bubbles", str);
        if (bitmapW1 != null) {
            return bitmapW1;
        }
        Bitmap bitmapD = n23.d(n23.t("soaps/bubble/red.png"), mw.d(i), i == 2 ? 0.5f : 1.0f);
        if (bitmapD != null) {
            App.C3(bitmapD, "bubbles", str);
        }
        return bitmapD;
    }

    public String n(App app) {
        int i = this.d;
        return i != 100 ? "" : app.b2(mw.f(this.c - i));
    }
}
