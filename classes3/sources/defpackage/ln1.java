package defpackage;

import android.graphics.Bitmap;
import java.util.ArrayList;
import me.pou.app.App;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes3.dex */
public class ln1 extends wx0 {
    public jn1 l;
    public ut1 m;

    public ln1(fn1 fn1Var, jn1 jn1Var, ut1 ut1Var) {
        super(fn1Var, null, jn1Var.i());
        this.l = jn1Var;
        this.m = ut1Var;
    }

    @Override // defpackage.l60
    public void c(float f, float f2) {
        this.b.m.d(ap2.B);
        ArrayList arrayListC = this.l.c();
        g33 g33Var = this.d;
        if (arrayListC != null) {
            g33Var.I(new qn1(this.b, this.c, g33Var, this.a, false, this.l, arrayListC, this.m));
        } else {
            g33Var.I(new kn1(this.b, this.c, g33Var, this.a, this.l, this.m));
        }
    }

    public void h(ut1 ut1Var) {
        String str = "c" + this.l.a();
        Bitmap bitmapW1 = App.W1("outfits/previews", str);
        if (bitmapW1 == null) {
            ut1Var.a0((mm) this.c.N.i(this.l.k()));
            ut1Var.f0((nn1) this.c.W.i(this.l.m()));
            bitmapW1 = ut1Var.g();
            App.C3(bitmapW1, "outfits/previews", str);
        }
        f(bitmapW1);
        ez2 ez2Var = this.k;
        ez2Var.l = (this.e * 103.0f) - ez2Var.f;
    }
}
