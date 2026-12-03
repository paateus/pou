package defpackage;

import android.graphics.Canvas;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes2.dex */
public class pk2 extends l60 {
    public ar2 j;
    public ez2 k;
    public dz2 l;

    public pk2(fn1 fn1Var, ar2 ar2Var) {
        super(fn1Var, 100.0f, 100.0f);
        this.j = ar2Var;
        ez2 ez2Var = new ez2(((nt1) ar2Var.a.get()).l(fn1Var.a));
        this.k = ez2Var;
        ez2Var.s(((l60) this).h / 2.0f, ((l60) this).i / 2.0f);
        dz2 dz2Var = new dz2("x" + ar2Var.b, 18.0f, -16777216, 2.0f, -1, ((l60) this).b.z);
        this.l = dz2Var;
        float f = ((l60) this).e;
        dz2Var.l(f * 10.0f, ((l60) this).i - (f * 10.0f));
    }

    public void a(Canvas canvas) {
        this.k.f(canvas);
        this.l.c(canvas);
    }

    public void c(float f, float f2) {
        ((l60) this).b.m.d(ap2.B);
        ((l60) this).c.t0.a = this.j;
        ((m42) ((l60) this).d).i0();
        ((l60) this).d.j();
    }

    public void e(double d) {
    }
}
