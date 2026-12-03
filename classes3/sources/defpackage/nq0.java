package defpackage;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.text.Layout;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes3.dex */
public class nq0 extends l60 {
    public mq0 j;
    public a23 k;
    public ez2 l;
    public dz2 m;
    public fz2 n;
    public Paint o;

    public nq0(fn1 fn1Var, mq0 mq0Var, a23 a23Var) {
        super(fn1Var, 440.0f, 100.0f);
        this.j = mq0Var;
        this.k = a23Var;
        dz2 dz2Var = new dz2(mq0Var.c.i, 28.0f, -1, 6.0f, -16777216, ((j60) fn1Var).a.z);
        this.m = dz2Var;
        float f = this.e;
        dz2Var.l(110.0f * f, f * 25.0f);
        fz2 fz2Var = new fz2(mq0.a(mq0Var.b, mq0Var.d, ((j60) fn1Var).a), this.e * 300.0f, Layout.Alignment.ALIGN_NORMAL, 30, -1, 4.0f, -16777216, ((j60) fn1Var).a.z);
        this.n = fz2Var;
        dz2 dz2Var2 = this.m;
        fz2Var.c(dz2Var2.b, dz2Var2.c + (this.e * 10.0f));
        Paint paint = new Paint();
        this.o = paint;
        paint.setColor(-13421773);
    }

    @Override // defpackage.l60
    public void a(Canvas canvas) {
        ez2 ez2Var = this.l;
        if (ez2Var != null) {
            ez2Var.f(canvas);
        }
        this.m.c(canvas);
        this.n.a(canvas);
        float f = this.i;
        canvas.drawLine(0.0f, f, this.h, f, this.o);
    }

    @Override // defpackage.l60
    public void c(float f, float f2) {
        if (this.j.c.f) {
            return;
        }
        this.b.m.d(ap2.B);
        a23 a23Var = this.k;
        if (a23Var != null) {
            a23Var.a(this.j.c);
        } else {
            this.b.h.p0(this.j.c.a);
        }
    }

    public void f() {
        Bitmap bitmapA = this.j.c.a(this.i);
        if (bitmapA != null) {
            ez2 ez2Var = new ez2(bitmapA);
            this.l = ez2Var;
            float f = this.e;
            ez2Var.s(f * 50.0f, f * 50.0f);
        }
    }

    @Override // defpackage.l60
    public void e(double d) {
    }
}
