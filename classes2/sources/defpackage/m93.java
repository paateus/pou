package defpackage;

import android.graphics.Canvas;
import android.graphics.Paint;
import me.pou.app.App;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes2.dex */
public class m93 extends qn0 {
    public dz2 i0;
    public String j0;
    public boolean k0;
    public boolean l0;

    public m93(pn0 pn0Var, int i, int i2) {
        super(pn0Var, i, i2);
        dz2 dz2Var = new dz2("", 36.0f, -1, 8.0f, -16777216, App.c2());
        this.i0 = dz2Var;
        dz2Var.h(Paint.Align.CENTER);
    }

    @Override // defpackage.qn0
    public void N() {
        super.N();
        this.l0 = false;
    }

    public void R() {
        this.i0.o(this.j0);
        this.i0.l(this.g, this.f - 22.5f);
    }

    @Override // defpackage.qn0, defpackage.ez2
    public void h(Canvas canvas) {
        super.h(canvas);
        this.i0.c(canvas);
    }
}
