package defpackage;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.text.Layout;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes2.dex */
public class u1 extends l60 {
    public static ez2 o;
    public t1 j;
    public ez2 k;
    public fz2 l;
    public dz2 m;
    public dz2 n;

    public u1(fn1 fn1Var, t1 t1Var) {
        super(fn1Var, 440.0f, 110.0f);
        this.j = t1Var;
        ez2 ez2Var = new ez2(t1Var.c());
        this.k = ez2Var;
        float f = ((l60) this).e;
        ez2Var.s(f * 60.0f, f * 60.0f);
        if (!t1Var.c) {
            this.k.n(50);
            dz2 dz2Var = new dz2(((int) (t1Var.e(fn1Var.b) * 100.0f)) + "%", 20.0f, -16777216, 3.0f, -1, fn1Var.a.z);
            this.n = dz2Var;
            ez2 ez2Var2 = this.k;
            dz2Var.l(ez2Var2.k + (ez2Var2.e / 2.0f), ez2Var2.l + (ez2Var2.f * 0.6f));
            this.n.h(Paint.Align.CENTER);
        }
        String strD = t1Var.d();
        float f2 = ((l60) this).e;
        fz2 fz2Var = new fz2(strD, f2 * 300.0f, Layout.Alignment.ALIGN_NORMAL, 30, -1, 4.0f, -16777216, fn1Var.a.z, f2 * 73.0f);
        this.l = fz2Var;
        float f3 = ((l60) this).e;
        fz2Var.c(120.0f * f3, f3 * 10.0f);
        if (o == null) {
            ez2 ez2Var3 = new ez2(dl2.d());
            o = ez2Var3;
            fz2 fz2Var2 = this.l;
            ez2Var3.x(fz2Var2.a, fz2Var2.b + (((l60) this).e * 73.0f));
        }
        dz2 dz2Var2 = new dz2("" + t1Var.d.d(), 20.0f, -256, 3.0f, -16777216, fn1Var.a.z);
        this.m = dz2Var2;
        ez2 ez2Var4 = o;
        float f4 = ez2Var4.k + ez2Var4.e;
        float f5 = ((l60) this).e;
        dz2Var2.l(f4 + (5.0f * f5), ez2Var4.l + (f5 * 20.0f));
    }

    public void a(Canvas canvas) {
        this.k.f(canvas);
        dz2 dz2Var = this.n;
        if (dz2Var != null) {
            dz2Var.c(canvas);
        }
        this.l.a(canvas);
        o.f(canvas);
        this.m.c(canvas);
    }

    public void c(float f, float f2) {
        y13 y13Var = ((l60) this).c.b;
        if ((y13Var == null || y13Var.f) && this.j.c) {
            ((l60) this).b.m.d(ap2.B);
            g33 g33Var = ((l60) this).d;
            g33Var.I(new x1(((l60) this).b, ((l60) this).c, g33Var, ((l60) this).a, this.j, false));
        }
    }

    public void e(double d) {
    }
}
