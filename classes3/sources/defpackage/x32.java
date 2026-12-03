package defpackage;

import android.graphics.Bitmap;
import android.graphics.Path;
import me.pou.app.App;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes3.dex */
public class x32 extends gl2 {
    public x32(int i, int i2, int i3, int i4) {
        super(23, i2, i, i3, i4);
    }

    public static String m(int i) {
        if (i == 0) {
            return "colors";
        }
        if (i == 100) {
            return App.Y1("roof_tiles") + " 1";
        }
        if (i == 200) {
            return App.Y1("roof_tiles") + " 2";
        }
        if (i != 300) {
            return "";
        }
        return App.Y1("roof_tiles") + " 3";
    }

    public Bitmap k(App app) {
        int iN = n();
        if (iN == 6) {
            return n23.t("house/roofs/" + l() + "/" + mw.f(iN) + ".png");
        }
        String str = this.c + "";
        Bitmap bitmapW1 = App.W1("house/roofs", str);
        if (bitmapW1 != null) {
            return bitmapW1;
        }
        Bitmap bitmapA = mw.a(n23.t("house/roofs/" + l() + "/red.png"), iN);
        if (bitmapA != null) {
            App.C3(bitmapA, "house/roofs", str);
        }
        return bitmapA;
    }

    public int l() {
        return ((this.c % 1000) / 100) * 100;
    }

    public int n() {
        return this.c % 100;
    }

    public String o(App app) {
        return app.b2(mw.f(n()));
    }

    public Path p() {
        Path path = new Path();
        int i = (this.c / 1000) * 1000;
        if (i == 1000) {
            path.lineTo(-360.0f, 0.0f);
            path.lineTo(0.0f, -360.0f);
            path.lineTo(360.0f, 0.0f);
            path.close();
            return path;
        }
        if (i == 2000) {
            path.lineTo(-360.0f, 0.0f);
            path.lineTo(0.0f, -180.0f);
            path.lineTo(360.0f, 0.0f);
            path.close();
            return path;
        }
        if (i == 3000) {
            path.lineTo(-360.0f, 0.0f);
            path.cubicTo(-360.0f, -360.0f, 360.0f, -360.0f, 360.0f, 0.0f);
            path.close();
            return path;
        }
        if (i == 4000) {
            path.lineTo(-360.0f, 0.0f);
            path.lineTo(360.0f, -288.0f);
            path.lineTo(360.0f, 0.0f);
            path.close();
            return path;
        }
        if (i == 5000) {
            path.lineTo(360.0f, 0.0f);
            path.lineTo(-360.0f, -288.0f);
            path.lineTo(-360.0f, 0.0f);
            path.close();
            return path;
        }
        if (i == 6000) {
            path.lineTo(-360.0f, 0.0f);
            path.lineTo(-288.0f, -324.0f);
            path.lineTo(288.0f, -324.0f);
            path.lineTo(360.0f, 0.0f);
            path.close();
            return path;
        }
        if (i != 7000) {
            return path;
        }
        path.lineTo(-360.0f, 0.0f);
        path.lineTo(-288.0f, -180.0f);
        path.lineTo(288.0f, -180.0f);
        path.lineTo(360.0f, 0.0f);
        path.close();
        return path;
    }

    public boolean q() {
        return this.c % 1000 > 100;
    }
}
