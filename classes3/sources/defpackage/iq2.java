package defpackage;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes3.dex */
public abstract class iq2 extends l60 {
    public dz2 j;
    public dz2 k;
    public dz2 l;
    public ez2 m;
    public Paint n;
    public float o;
    public float p;
    public float q;
    public float r;
    public double s;

    public iq2(fn1 fn1Var, String str, Bitmap bitmap) {
        super(fn1Var, 440.0f, 100.0f);
        ez2 ez2Var = new ez2(bitmap);
        this.m = ez2Var;
        ez2Var.s(this.e * 50.0f, this.i / 2.0f);
        ez2 ez2Var2 = this.m;
        this.p = ez2Var2.l + ez2Var2.f;
        float f = ez2Var2.k;
        this.q = f;
        this.r = f + ez2Var2.e;
        this.n = new Paint();
        dz2 dz2Var = new dz2(str, 30.0f, -1, 6.0f, -16777216, ((j60) fn1Var).a.z, this.e * 240.0f);
        this.j = dz2Var;
        ez2 ez2Var3 = this.m;
        float f2 = ez2Var3.k + ez2Var3.e;
        float f3 = this.e;
        dz2Var.l(f2 + (f3 * 10.0f), (this.i / 2.0f) + (f3 * 10.0f));
        dz2 dz2Var2 = new dz2("%", 30.0f, -1, 6.0f, -16777216, ((j60) fn1Var).a.z);
        this.l = dz2Var2;
        dz2Var2.l(this.h - (this.e * 30.0f), this.j.c);
        dz2 dz2Var3 = new dz2("", 30.0f, -1, 6.0f, -16777216, ((j60) fn1Var).a.z);
        this.k = dz2Var3;
        dz2Var3.h(Paint.Align.RIGHT);
        dz2 dz2Var4 = this.k;
        dz2 dz2Var5 = this.l;
        dz2Var4.l(dz2Var5.b - (this.e * 10.0f), dz2Var5.c);
        e(1.0d);
    }

    @Override // defpackage.l60
    public void a(Canvas canvas) {
        canvas.drawRect(this.q, this.o, this.r, this.p, this.n);
        this.m.f(canvas);
        this.j.c(canvas);
        this.k.c(canvas);
        this.l.c(canvas);
    }

    @Override // defpackage.l60
    public void e(double d) {
        if (d > this.s) {
            this.s = d + 0.5d;
            float f = f();
            float f2 = f / 100.0f;
            ez2 ez2Var = this.m;
            this.o = ez2Var.l + ((1.0f - f2) * ez2Var.f);
            double d2 = f2;
            this.n.setColor(Color.rgb(d2 < 0.5d ? 255 : (int) ((1.0d - ((d2 - 0.5d) * 2.0d)) * 255.0d), d2 <= 0.5d ? (int) (f2 * 510.0f) : 255, 0));
            this.k.a = "" + ((int) Math.ceil(f));
        }
    }

    public abstract float f();

    @Override // defpackage.l60
    public void c(float f, float f2) {
    }
}
