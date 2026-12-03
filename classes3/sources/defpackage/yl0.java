package defpackage;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes3.dex */
public class yl0 extends l60 {
    public y13 j;
    public a23 k;
    public ez2 l;
    public ez2 m;
    public dz2 n;
    public dz2 o;
    public Paint p;

    public yl0(fn1 fn1Var, y13 y13Var, a23 a23Var) {
        super(fn1Var, 440.0f, 100.0f);
        this.j = y13Var;
        this.k = a23Var;
        dz2 dz2Var = new dz2(y13Var.i, 28.0f, -1, 6.0f, -16777216, ((j60) fn1Var).a.z);
        this.n = dz2Var;
        dz2Var.l(this.e * 110.0f, this.i / 2.0f);
        dz2 dz2Var2 = new dz2(y13Var.d + " likes", 20.0f, -16777216, 6.0f, -1, ((j60) fn1Var).a.z);
        this.o = dz2Var2;
        dz2 dz2Var3 = this.n;
        dz2Var2.l(dz2Var3.b, dz2Var3.c + (this.e * 30.0f));
        StringBuilder sb = new StringBuilder("icons/star_sm");
        sb.append(y13Var.g ? "L" : "");
        sb.append(y13Var.h ? "R" : "");
        sb.append(".png");
        ez2 ez2Var = new ez2(n23.t(sb.toString()));
        this.m = ez2Var;
        float f = this.h;
        float f2 = this.e;
        ez2Var.x((f - (15.0f * f2)) - ez2Var.e, f2 * 30.0f);
        Paint paint = new Paint();
        this.p = paint;
        paint.setColor(-13421773);
    }

    @Override // defpackage.l60
    public void a(Canvas canvas) {
        ez2 ez2Var = this.l;
        if (ez2Var != null) {
            ez2Var.f(canvas);
        }
        this.n.c(canvas);
        this.o.c(canvas);
        if (!this.j.f) {
            this.m.f(canvas);
        }
        float f = this.i;
        canvas.drawLine(0.0f, f, this.h, f, this.p);
    }

    @Override // defpackage.l60
    public void c(float f, float f2) {
        if (this.j.f) {
            return;
        }
        this.b.m.d(ap2.B);
        a23 a23Var = this.k;
        if (a23Var != null) {
            a23Var.a(this.j);
        } else {
            this.b.h.p0(this.j.a);
        }
    }

    public void f() {
        Bitmap bitmapA = this.j.a(this.i);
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
