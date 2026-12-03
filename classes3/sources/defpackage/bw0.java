package defpackage;

import android.graphics.Bitmap;
import android.graphics.BitmapShader;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.Shader;
import me.pou.app.App;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes3.dex */
public class bw0 {
    public App a;
    public zp2 b;
    public float c = 2.25f;
    public Paint d = new Paint(1);
    public Paint e;
    public Path f;
    public Paint g;
    public Paint h;
    public float i;
    public float j;
    public float k;
    public float l;
    public ez2 m;
    public ez2 n;
    public ez2 o;
    public float p;
    public float q;

    public bw0(App app, zp2 zp2Var) {
        this.a = app;
        this.b = zp2Var;
        Paint paint = new Paint(1);
        this.e = paint;
        Paint.Style style = Paint.Style.STROKE;
        paint.setStyle(style);
        this.e.setStrokeWidth(this.c * 3.0f);
        this.e.setColor(-15658735);
        Paint paint2 = this.e;
        Paint.Cap cap = Paint.Cap.ROUND;
        paint2.setStrokeCap(cap);
        d(zp2Var.d0.b);
        this.g = new Paint(1);
        Paint paint3 = new Paint(1);
        this.h = paint3;
        paint3.setStyle(style);
        this.h.setStrokeWidth(this.c * 3.0f);
        this.h.setColor(-15658735);
        this.h.setStrokeCap(cap);
        float f = this.c;
        this.i = (-200.0f) * f;
        float f2 = f * 160.0f;
        this.k = f2;
        this.j = -f2;
        e(zp2Var.E.h);
        this.m = new ez2((Bitmap) null);
        b(zp2Var.e0.d);
        this.n = new ez2((Bitmap) null);
        this.o = new ez2((Bitmap) null);
        f(zp2Var.f0.d);
    }

    public void a(Canvas canvas) {
        canvas.save();
        canvas.translate(this.p, this.q);
        canvas.drawRect(this.j, this.i, this.k, this.l, this.g);
        canvas.drawRect(this.j, this.i, this.k, this.l, this.h);
        canvas.save();
        canvas.translate(0.0f, this.i);
        canvas.drawPath(this.f, this.d);
        canvas.drawPath(this.f, this.e);
        canvas.restore();
        this.m.f(canvas);
        this.n.f(canvas);
        this.o.f(canvas);
        canvas.restore();
    }

    public void b(x70 x70Var) {
        this.m.q(x70Var.v().o());
        ez2 ez2Var = this.m;
        ez2Var.x(-ez2Var.g, -ez2Var.f);
    }

    public void c(float f, float f2) {
        this.p = f;
        this.q = f2;
    }

    public void d(x32 x32Var) {
        this.f = x32Var.p();
        boolean zQ = x32Var.q();
        Paint paint = this.d;
        if (!zQ) {
            paint.setColor(mw.c(x32Var.n()) - 16777216);
            this.d.setShader(null);
            this.d.setAlpha(255);
            return;
        }
        paint.setColor(-1);
        Bitmap bitmapK = x32Var.k(this.a);
        if (bitmapK != null) {
            Paint paint2 = this.d;
            Shader.TileMode tileMode = Shader.TileMode.REPEAT;
            paint2.setShader(new BitmapShader(bitmapK, tileMode, tileMode));
        }
    }

    public void e(s43 s43Var) {
        int i = s43Var.o;
        Paint paint = this.g;
        if (i != 0) {
            paint.setColor(i - 16777216);
            this.g.setShader(null);
            return;
        }
        paint.setColor(-1);
        Paint paint2 = this.g;
        Bitmap bitmapK = s43Var.k(this.a);
        Shader.TileMode tileMode = Shader.TileMode.REPEAT;
        paint2.setShader(new BitmapShader(bitmapK, tileMode, tileMode));
    }

    public void f(r2 r2Var) {
        Bitmap bitmapO = r2Var.v().o();
        this.n.q(bitmapO);
        this.o.q(bitmapO);
        ez2 ez2Var = this.n;
        float f = this.c;
        ez2Var.s((-100.0f) * f, f * (-135.0f));
        this.o.s(-this.n.i(), this.n.j());
    }
}
