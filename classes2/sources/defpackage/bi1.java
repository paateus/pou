package defpackage;

import android.graphics.Canvas;
import android.graphics.Paint;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes2.dex */
public class bi1 extends l60 {
    public rf1 j;
    public ut1 k;
    public ez2 l;
    public Paint m;

    public bi1(fn1 fn1Var, rf1 rf1Var, ut1 ut1Var) {
        super(fn1Var, 215.0f, 170.0f);
        this.j = rf1Var;
        this.k = ut1Var;
        this.l = new ez2(null);
        Paint paint = new Paint();
        this.m = paint;
        paint.setStyle(Paint.Style.STROKE);
        this.m.setStrokeWidth(((l60) this).e);
    }

    public void a(Canvas canvas) {
        this.l.f(canvas);
        float f = ((l60) this).e;
        canvas.drawRect(f, f, ((l60) this).h - f, ((l60) this).i - f, this.m);
    }

    public void c(float f, float f2) {
        ((l60) this).b.m.d(ap2.B);
        wf1 wf1Var = ((l60) this).c.T;
        rf1 rf1Var = this.j;
        wf1Var.b = rf1Var;
        this.k.d0(rf1Var);
        ((l60) this).d.j();
    }

    public void f() {
        this.l.q(this.j.k(((l60) this).b));
        this.l.s(((l60) this).h / 2.0f, ((l60) this).i / 2.0f);
        ez2 ez2Var = this.l;
        float f = ez2Var.e;
        float f2 = ((l60) this).e;
        float f3 = (f2 * 30.0f) + f;
        float f4 = ((l60) this).h;
        if (f3 > f4) {
            float f5 = f4 / (f + (f2 * 30.0f));
            ez2Var.z(f5, f5);
            this.l.o();
            return;
        }
        float f6 = ez2Var.f;
        float f7 = (f2 * 30.0f) + f6;
        float f8 = ((l60) this).i;
        if (f7 > f8) {
            float f9 = f8 / (f6 + (f2 * 30.0f));
            ez2Var.z(f9, f9);
            this.l.o();
        }
    }

    public void e(double d) {
    }
}
