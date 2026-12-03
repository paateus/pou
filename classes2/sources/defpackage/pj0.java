package defpackage;

import android.graphics.Bitmap;
import android.util.SparseArray;
import com.vungle.ads.internal.protos.Sdk;
import me.pou.app.App;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes2.dex */
public class pj0 {
    public float a;
    public Bitmap[] b;
    public Bitmap[] c;
    public Bitmap[] d;
    public Bitmap l;
    public Bitmap m;
    public Bitmap n;
    public Bitmap o;
    public Bitmap p;
    public Bitmap q;
    public Bitmap r;
    public Bitmap s;
    public Bitmap t;
    public Bitmap e = n23.t("games/foodswap/selected.png");
    public Bitmap f = n23.t("games/foodswap/single.png");
    public Bitmap g = n23.t("games/foodswap/double.png");
    public Bitmap h = n23.t("games/foodswap/lock.png");
    public Bitmap i = n23.t("games/foodswap/unlocked.png");
    public Bitmap j = n23.t("games/foodswap/ice.png");
    public Bitmap k = n23.t("games/foodswap/ice_b.png");
    public Bitmap u = n23.t("games/foodswap/ring.png");
    public Bitmap v = n23.t("games/foodswap/stars.png");

    public pj0(float f) {
        this.a = f;
        gj0 gj0Var = new gj0();
        SparseArray sparseArray = new SparseArray();
        SparseArray sparseArray2 = new SparseArray();
        Bitmap[] bitmapArr = new Bitmap[8];
        this.b = bitmapArr;
        bitmapArr[0] = ((dj0) gj0Var.c(353, sparseArray, sparseArray2)).o();
        this.b[1] = ((dj0) gj0Var.c(501, sparseArray, sparseArray2)).o();
        this.b[2] = ((dj0) gj0Var.c(351, sparseArray, sparseArray2)).o();
        this.b[3] = ((dj0) gj0Var.c(211, sparseArray, sparseArray2)).o();
        this.b[4] = ((dj0) gj0Var.c(146, sparseArray, sparseArray2)).o();
        this.b[5] = ((dj0) gj0Var.c(355, sparseArray, sparseArray2)).o();
        this.b[6] = ((dj0) gj0Var.c(101, sparseArray, sparseArray2)).o();
        this.b[7] = ((dj0) gj0Var.c(108, sparseArray, sparseArray2)).o();
        this.c = new Bitmap[this.b.length];
        int i = 0;
        while (true) {
            Bitmap[] bitmapArr2 = this.b;
            if (i >= bitmapArr2.length) {
                Bitmap bitmapT = n23.t("games/foodswap/stripes.png");
                this.l = bitmapT;
                this.n = c("games/foodswap/", bitmapT, 3);
                this.m = c("games/foodswap/", this.l, 14);
                Bitmap bitmapT2 = n23.t("games/foodswap/stripes_expl.png");
                this.p = bitmapT2;
                this.r = d("games/foodswap/", bitmapT2, 3);
                this.q = d("games/foodswap/", this.p, 14);
                this.o = n23.t("games/foodswap/bomb.png");
                Bitmap bitmapT3 = n23.t("games/foodswap/splash.png");
                Bitmap[] bitmapArr3 = new Bitmap[6];
                this.d = bitmapArr3;
                bitmapArr3[0] = bitmapT3;
                bitmapArr3[1] = n23.t("games/foodswap/splash_w.png");
                this.d[2] = b("games/foodswap/", bitmapT3, Sdk.SDKError.Reason.ASSET_FAILED_INSUFFICIENT_SPACE_VALUE, 0.51f);
                this.d[3] = b("games/foodswap/", bitmapT3, 31, 0.83f);
                this.d[4] = n23.t("games/foodswap/splash_p.png");
                this.d[5] = b("games/foodswap/", bitmapT3, 47, 1.0f);
                this.s = n23.t("coin/coin_xtiny.png");
                this.t = n23.t("games/foodswap/lazer.png");
                return;
            }
            this.c[i] = e("games/foodswap/", i, bitmapArr2[i], 0.65f);
            i++;
        }
    }

    public Bitmap a(int i) {
        return (i == 3 || i == 4) ? this.q : i == 5 ? this.p : this.r;
    }

    public final Bitmap b(String str, Bitmap bitmap, int i, float f) {
        String str2 = "sp" + i;
        Bitmap bitmapW1 = App.W1(str, str2);
        if (bitmapW1 != null) {
            return bitmapW1;
        }
        Bitmap bitmapD = n23.d(bitmap, i, f);
        App.C3(bitmapD, str, str2);
        return bitmapD;
    }

    public final Bitmap c(String str, Bitmap bitmap, int i) {
        String str2 = "st" + i;
        Bitmap bitmapW1 = App.W1(str, str2);
        if (bitmapW1 != null) {
            return bitmapW1;
        }
        Bitmap bitmapA = mw.a(bitmap, i);
        App.C3(bitmapA, str, str2);
        return bitmapA;
    }

    public final Bitmap d(String str, Bitmap bitmap, int i) {
        String str2 = "se" + i;
        Bitmap bitmapW1 = App.W1(str, str2);
        if (bitmapW1 != null) {
            return bitmapW1;
        }
        Bitmap bitmapA = mw.a(bitmap, i);
        App.C3(bitmapA, str, str2);
        return bitmapA;
    }

    public final Bitmap e(String str, int i, Bitmap bitmap, float f) {
        String str2 = "fd" + i;
        Bitmap bitmapW1 = App.W1(str, str2);
        if (bitmapW1 != null) {
            return bitmapW1;
        }
        Bitmap bitmapH = n23.h(bitmap, f);
        App.C3(bitmapH, str, str2);
        return bitmapH;
    }
}
