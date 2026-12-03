package defpackage;

import android.graphics.Canvas;
import android.graphics.Paint;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes3.dex */
public abstract class p71 extends l60 {
    public dz2 j;
    public dz2 k;
    public Paint l;
    public float m;
    public float n;

    public p71(fn1 fn1Var, String str, int i) {
        super(fn1Var, 440.0f, 100.0f);
        dz2 dz2Var = new dz2(str, 43.0f, -1, 6.0f, -16777216, ((j60) fn1Var).a.z, this.e * 300.0f);
        this.j = dz2Var;
        float f = this.e;
        dz2Var.l(15.0f * f, f * 65.0f);
        dz2 dz2Var2 = new dz2("" + i, 40.0f, -1, 6.0f, -16777216, ((j60) fn1Var).a.z, this.e * 100.0f);
        this.k = dz2Var2;
        float f2 = this.h;
        dz2 dz2Var3 = this.j;
        dz2Var2.l(f2 - dz2Var3.b, dz2Var3.c);
        this.k.h(Paint.Align.RIGHT);
        Paint paint = new Paint();
        this.l = paint;
        paint.setStyle(Paint.Style.STROKE);
        this.l.setStrokeWidth(this.e);
        float f3 = this.h;
        float f4 = this.e;
        this.m = f3 - f4;
        this.n = this.i - f4;
    }

    @Override // defpackage.l60
    public void a(Canvas canvas) {
        this.j.c(canvas);
        this.k.c(canvas);
        float f = this.e;
        canvas.drawRect(f, f, this.m, this.n, this.l);
    }

    @Override // defpackage.l60
    public void e(double d) {
    }
}
