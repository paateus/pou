package defpackage;

import android.graphics.Canvas;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes3.dex */
public class ye0 extends am {
    public we0 o;
    public if0 p;
    public dz2 q;

    public ye0(fn1 fn1Var, we0 we0Var, if0 if0Var) {
        super(fn1Var, 440, 110, n23.t("eyeliners/c" + we0Var.a() + ".png"), false);
        this.o = we0Var;
        this.p = if0Var;
        dz2 dz2Var = new dz2(we0Var.e(), 45.0f, -1, 6.0f, -16777216, this.b.z, this.h - (this.e * 105.0f));
        this.q = dz2Var;
        float f = this.e;
        dz2Var.l(f * 15.0f, (this.i / 2.0f) + (f * 15.0f));
    }

    @Override // defpackage.am, defpackage.l60
    public void a(Canvas canvas) {
        super.a(canvas);
        this.q.c(canvas);
    }

    @Override // defpackage.l60
    public void c(float f, float f2) {
        this.b.m.d(ap2.B);
        g33 g33Var = this.d;
        g33Var.I(new xe0(this.b, this.c, g33Var, this.a, this.o, this.p));
    }
}
