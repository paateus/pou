package defpackage;

import android.graphics.Bitmap;
import me.pou.app.App;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes3.dex */
public class me0 extends jl2 {
    public me0(il2 il2Var, int i) {
        super(il2Var, il2Var.a() + i);
    }

    @Override // defpackage.jl2
    public int j() {
        return 6;
    }

    @Override // defpackage.jl2
    public int k(j2 j2Var) {
        int iA = this.a.a();
        if (iA == 100) {
            return 49;
        }
        if (iA != 200) {
            return iA != 300 ? 1 : 999;
        }
        return 249;
    }

    @Override // defpackage.jl2
    public int l(j2 j2Var) {
        int iA = this.a.a();
        if (iA != 200) {
            return iA != 300 ? 1 : 40;
        }
        return 20;
    }

    public Bitmap n() {
        int iP = p();
        if (iP == 6) {
            return n23.t("eyelashes/" + this.a.a() + "/red.png");
        }
        String str = "" + f();
        Bitmap bitmapW1 = App.W1("eyelashes", str);
        if (bitmapW1 != null) {
            return bitmapW1;
        }
        Bitmap bitmapA = mw.a(n23.t("eyelashes/" + this.a.a() + "/red.png"), iP);
        if (bitmapA != null) {
            App.C3(bitmapA, "eyelashes", str);
        }
        return bitmapA;
    }

    public int o() {
        return mw.c(p());
    }

    public int p() {
        return f() - this.a.a();
    }

    public String q() {
        return App.Y1(mw.f(p()));
    }

    public int r() {
        int iA = this.a.a();
        if (iA == 100) {
            return -35;
        }
        if (iA != 200) {
            return iA != 300 ? 0 : -34;
        }
        return -31;
    }
}
