package defpackage;

import android.graphics.Bitmap;
import me.pou.app.App;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes3.dex */
public class mq2 extends jl2 {
    public mq2(il2 il2Var, int i) {
        super(il2Var, i);
    }

    public static final int n(int i, int i2) {
        return (i2 * 1000) + i;
    }

    public static final int o(int i, int i2) {
        return (i2 * 1000) + i;
    }

    private int p(int i) {
        return i % 1000;
    }

    private int s(int i, int i2) {
        int i3 = i / 1000;
        return i2 == 1 ? i3 % 100 : i2 == 2 ? (i3 / 1000) % 100 : i3 / 100000;
    }

    @Override // defpackage.jl2
    public int j() {
        return 21;
    }

    @Override // defpackage.jl2
    public int k(j2 j2Var) {
        int iP = p(f());
        if (iP < 100 || iP > 200) {
            return iP == 900 ? 1999 : 0;
        }
        return 999;
    }

    @Override // defpackage.jl2
    public int l(j2 j2Var) {
        int iP = p(f());
        if (iP == 101) {
            return 20;
        }
        if (iP <= 107) {
            return 30;
        }
        if (iP <= 116) {
            return 40;
        }
        if (iP <= 129) {
            return 50;
        }
        if (iP <= 135) {
            return 60;
        }
        if (iP <= 147) {
            return 70;
        }
        return iP == 900 ? 50 : 0;
    }

    public Bitmap q() {
        int iF = f();
        int iP = p(iF);
        if (!w(iP)) {
            return w20.d(r(iF));
        }
        String str = iF + "";
        Bitmap bitmapW1 = App.W1("stickers", str);
        if (bitmapW1 != null) {
            return bitmapW1;
        }
        Bitmap bitmapA = mw.a(n23.t("stickers/shapes/" + iP + ".png"), s(iF, 1));
        if (bitmapA != null) {
            App.C3(bitmapA, "stickers", str);
        }
        return bitmapA;
    }

    public final int r(int i) {
        return i / 1000;
    }

    public String t() {
        int iF = f();
        return w(p(iF)) ? mw.e(s(iF, 1)) : w20.e(r(iF));
    }

    public int u() {
        return p(f()) == 900 ? 83 : 85;
    }

    public int v() {
        return -10;
    }

    public final boolean w(int i) {
        return i < 900;
    }
}
