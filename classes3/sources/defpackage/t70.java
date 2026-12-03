package defpackage;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import me.pou.app.App;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes3.dex */
public class t70 extends jl2 {

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    public class a implements bm {
        public final /* synthetic */ Bitmap a;
        public final /* synthetic */ int b;

        public a(Bitmap bitmap, int i) {
            this.a = bitmap;
            this.b = i;
        }

        public void a(Canvas canvas) {
            new ez2(this.a).f(canvas);
            new ez2(n23.t("house/doors/" + this.b + "/overlayer.png")).f(canvas);
        }
    }

    public t70(il2 il2Var, int i) {
        super(il2Var, n(il2Var.a(), i));
    }

    public static int n(int i, int i2) {
        return (i2 * 1000) + i;
    }

    public static Bitmap p(int i, int i2) {
        String str = i + "_" + i2;
        Bitmap bitmapW1 = App.W1("doors", str);
        if (bitmapW1 != null) {
            return bitmapW1;
        }
        Bitmap bitmapT = n23.t("house/doors/" + i + "/red.png");
        if (i2 != 6) {
            bitmapT = mw.a(bitmapT, i2);
        }
        if (bitmapT != null && i != 10 && i != 20) {
            bitmapT = n23.j(bitmapT.getWidth(), bitmapT.getHeight(), new a(bitmapT, i));
        }
        if (bitmapT != null) {
            App.C3(bitmapT, "doors", str);
        }
        return bitmapT;
    }

    public static int u(int i) {
        return i % 1000;
    }

    @Override // defpackage.jl2
    public int j() {
        return 37;
    }

    @Override // defpackage.jl2
    public int k(j2 j2Var) {
        return 1999;
    }

    @Override // defpackage.jl2
    public int l(j2 j2Var) {
        int iS = s();
        if (iS == 10 || iS == 11) {
            return 20;
        }
        if (iS == 20 || iS == 21) {
            return 40;
        }
        if (iS == 30 || iS == 31) {
            return 60;
        }
        return iS != 40 ? 0 : 80;
    }

    public Bitmap o() {
        return p(s(), r());
    }

    public int q() {
        return mw.c(r());
    }

    public int r() {
        return f() / 1000;
    }

    public int s() {
        return this.a.a();
    }

    public String t() {
        return App.Y1(mw.f(r()));
    }
}
