package defpackage;

import android.graphics.Canvas;
import android.graphics.Paint;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes2.dex */
public class mi1 extends l60 {
    public vk2 j;
    public ut1 k;
    public ez2 l;
    public Paint m;

    public mi1(fn1 fn1Var, vk2 vk2Var, ut1 ut1Var) {
        super(fn1Var, 143.0f, 143.0f);
        this.j = vk2Var;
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
        wk2 wk2Var = ((l60) this).c.n0;
        vk2 vk2Var = this.j;
        wk2Var.d = vk2Var;
        this.k.h0(vk2Var);
        ((l60) this).d.j();
    }

    public void f() {
        this.l.q(((j2) this.j).a.w());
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
