package defpackage;

import android.graphics.Canvas;
import android.graphics.Paint;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes3.dex */
public abstract class ew extends l60 {
    public Paint j;
    public Paint k;
    public boolean l;
    public float m;
    public float n;

    public ew(fn1 fn1Var, int i, int i2, int i3, boolean z) {
        super(fn1Var, i, i2);
        Paint paint = new Paint();
        this.j = paint;
        paint.setColor(i3);
        this.l = z;
        if (z) {
            Paint paint2 = new Paint();
            this.k = paint2;
            paint2.setStyle(Paint.Style.STROKE);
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
        canvas.drawRect(0.0f, 0.0f, this.h, this.i, this.j);
        if (this.l) {
            canvas.drawRect(this.e, 0.0f, this.m, this.n, this.k);
        }
    }

    @Override // defpackage.l60
    public void e(double d) {
    }
}
