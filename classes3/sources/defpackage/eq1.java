package defpackage;

import android.graphics.Bitmap;
import me.pou.app.App;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes3.dex */
public abstract class eq1 extends jl2 {
    public eq1(int i) {
        super(null, i);
    }

    @Override // defpackage.jl2
    public int j() {
        return 39;
    }

    public Bitmap n(String str, int i) {
        int iF = f();
        String str2 = "pets/" + str;
        String str3 = iF + "_" + i;
        Bitmap bitmapW1 = App.W1(str2, str3);
        if (bitmapW1 != null) {
            return bitmapW1;
        }
        Bitmap bitmapT = n23.t("pets/" + iF + "/" + str + ".png");
        if (i != 6) {
            bitmapT = mw.a(bitmapT, i);
        }
        if (bitmapT != null) {
            App.C3(bitmapT, str2, str3);
        }
        return bitmapT;
    }

    public abstract int o();

    public abstract int p();

    public abstract int q();

    public abstract int r();

    public abstract int s();

    public abstract int t();

    public abstract int u();

    public abstract String v();

    public abstract int w();

    public abstract int x();
}
