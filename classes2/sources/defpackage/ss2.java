package defpackage;

import android.graphics.Canvas;
import android.graphics.Paint;
import me.pou.app.App;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes2.dex */
public class ss2 extends qn0 {
    public dz2 i0;
    public int j0;

    public ss2(pn0 pn0Var, int i, float f) {
        super(pn0Var, 0, 0);
        this.j0 = i;
        P(i - 1);
        dz2 dz2Var = new dz2("" + i, 30.0f, -1, 3.0f, -16777216, App.c2());
        this.i0 = dz2Var;
        dz2Var.h(Paint.Align.CENTER);
    }

    @Override // defpackage.ez2
    public void f(Canvas canvas) {
        super.f(canvas);
        this.i0.c(canvas);
    }

    @Override // defpackage.ez2
    public void s(float f, float f2) {
        super.s(f, f2);
        this.i0.l(f, f2 + 45.0f);
    }
}
