package defpackage;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes3.dex */
public abstract class q71 extends l60 {
    public dz2 j;
    public ez2 k;
    public Paint l;
    public boolean m;
    public float n;
    public float o;

    public q71(fn1 fn1Var, int i, int i2, String str, Bitmap bitmap, boolean z) {
        super(fn1Var, i, i2);
        dz2 dz2Var = new dz2(str, 45.0f, -1, 6.0f, -16777216, this.b.z, this.h - (this.e * 105.0f));
        this.j = dz2Var;
        float f = this.e;
        dz2Var.l(f * 15.0f, (this.i / 2.0f) + (f * 15.0f));
        ez2 ez2Var = new ez2((Bitmap) null);
        this.k = ez2Var;
        ez2Var.o();
        f(bitmap);
        this.m = z;
        if (z) {
            Paint paint = new Paint();
            this.l = paint;
            paint.setStyle(Paint.Style.STROKE);
            this.l.setStrokeWidth(this.e);
            float f2 = this.h;
            float f3 = this.e;
            this.n = f2 - f3;
            this.o = this.i - f3;
        }
    }

    @Override // defpackage.l60
    public void a(Canvas canvas) {
        this.k.f(canvas);
        this.j.c(canvas);
        if (this.m) {
            float f = this.e;
            canvas.drawRect(f, f, this.n, this.o, this.l);
        }
    }

    public void f(Bitmap bitmap) {
        this.k.q(bitmap);
        ez2 ez2Var = this.k;
        ez2Var.s((this.h - (this.e * 15.0f)) - ez2Var.g, this.i / 2.0f);
    }

    public void g(String str) {
        this.j.o(str);
    }

    @Override // defpackage.l60
    public void e(double d) {
    }
}
