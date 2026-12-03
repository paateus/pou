package defpackage;

import android.graphics.Bitmap;
import me.pou.app.App;
import me.pou.app.view.AppView;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes2.dex */
public class it0 extends q71 {
    public it0(fn1 fn1Var) {
        super(fn1Var, 440, 100, App.X1(xz1.f1), (Bitmap) null, true);
        h();
    }

    public void c(float f, float f2) {
        ((l60) this).b.m.d(ap2.B);
        App.M0 = !App.M0;
        h();
        g33 g33Var = ((l60) this).d;
        if (g33Var instanceof zn1) {
            AppView.o(((zn1) g33Var).i0(), ((zn1) ((l60) this).d).m0(), ((l60) this).c, null);
        } else if (g33Var instanceof m42) {
            AppView.p(((m42) g33Var).b0(), ((l60) this).c, null);
        }
    }

    public final void h() {
        StringBuilder sb = new StringBuilder("icons/dialog/o");
        sb.append(App.M0 ? "n" : "ff");
        sb.append(".png");
        f(n23.t(sb.toString()));
    }
}
