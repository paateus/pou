package defpackage;

import android.graphics.Bitmap;
import me.pou.app.App;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes3.dex */
public class rf1 extends gl2 {
    public rf1(int i, int i2, int i3, int i4) {
        super(14, i2, i, i3, i4);
    }

    public static Bitmap l(int i) {
        return n23.t("mustaches/" + i + "/red.png");
    }

    public static String m(int i) {
        return i != 100 ? i != 200 ? i != 300 ? i != 400 ? i != 500 ? "" : "Viking" : "Pointy" : "Monsieur" : "Sheriff" : "Bushy";
    }

    public Bitmap k(App app) {
        int i = this.c - this.d;
        if (i == 6) {
            return n23.t("mustaches/" + this.d + "/red.png");
        }
        String str = "" + this.c;
        Bitmap bitmapW1 = App.W1("mustaches", str);
        if (bitmapW1 != null) {
            return bitmapW1;
        }
        Bitmap bitmapA = mw.a(n23.t("mustaches/" + this.d + "/red.png"), i);
        if (bitmapA != null) {
            App.C3(bitmapA, "mustaches", str);
        }
        return bitmapA;
    }

    public int n() {
        return this.c - this.d;
    }

    public String o(App app) {
        return app.b2(mw.f(this.c - this.d));
    }

    public int p() {
        return 0;
    }

    public int q() {
        int i = this.d;
        if (i == 100 || i == 200) {
            return -15;
        }
        if (i == 300) {
            return -18;
        }
        if (i != 400) {
            return i != 500 ? 0 : 10;
        }
        return -19;
    }
}
