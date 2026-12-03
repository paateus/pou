package defpackage;

import android.graphics.Bitmap;
import me.pou.app.App;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes2.dex */
public class dp1 extends q71 {
    public dp1(fn1 fn1Var) {
        super(fn1Var, 440, 100, App.X1(xz1.d4), (Bitmap) null, true);
        h();
    }

    private void h() {
        StringBuilder sb = new StringBuilder("icons/dialog/o");
        sb.append(((l60) this).b.t ? "ff" : "n");
        sb.append(".png");
        f(n23.t(sb.toString()));
    }

    public void c(float f, float f2) {
        ((l60) this).b.m.d(ap2.B);
        App app = ((l60) this).b;
        app.t = !app.t;
        app.u = true;
        h();
        ((l60) this).b.w3();
    }
}
