package defpackage;

import android.graphics.Canvas;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes2.dex */
public class st1 extends l60 {
    public ez2 j;

    public st1(fn1 fn1Var) {
        super(fn1Var, 100.0f, 100.0f);
        ez2 ez2Var = new ez2(n23.t("icons/more.png"));
        this.j = ez2Var;
        ez2Var.o();
        this.j.s(((l60) this).h / 2.0f, ((l60) this).i / 2.0f);
        this.j.p(Boolean.valueOf(((l60) this).c.t0.size() == 0));
    }

    public void a(Canvas canvas) {
        this.j.f(canvas);
    }

    public void c(float f, float f2) {
        ((l60) this).b.m.d(ap2.B);
        g33 g33Var = ((l60) this).d;
        g33Var.I(new qt1(((l60) this).b, ((l60) this).c, g33Var, ((l60) this).a));
    }

    public void e(double d) {
        this.j.B(d);
    }
}
