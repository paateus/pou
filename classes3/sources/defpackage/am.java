package defpackage;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes3.dex */
public abstract class am extends l60 {
    public ez2 j;
    public Paint k;
    public boolean l;
    public float m;
    public float n;

    public am(fn1 fn1Var, int i, int i2, Bitmap bitmap, boolean z) {
        super(fn1Var, i, i2);
        this.j = new ez2(bitmap);
        this.l = z;
        if (z) {
            Paint paint = new Paint();
            this.k = paint;
            paint.setStyle(Paint.Style.STROKE);
            this.k.setStrokeWidth(this.e);
            this.k.setColor(-16777216);
            float f = this.h;
            float f2 = this.e;
            this.m = f - f2;
            this.n = this.i - f2;
        }
    }

    @Override // defpackage.l60
    public void a(Canvas canvas) {
        this.j.f(canvas);
        if (this.l) {
            canvas.drawRect(this.e, 0.0f, this.m, this.n, this.k);
        }
    }

    public void f(Bitmap bitmap) {
        this.j.q(bitmap);
    }

    @Override // defpackage.l60
    public void e(double d) {
    }
}
