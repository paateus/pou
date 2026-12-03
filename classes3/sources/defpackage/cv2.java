package defpackage;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.text.Layout;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes3.dex */
public abstract class cv2 extends l60 {
    public fz2 j;
    public boolean k;
    public Paint l;
    public float m;
    public float n;

    public cv2(fn1 fn1Var, int i, int i2, String str, boolean z) {
        super(fn1Var, i, i2);
        fz2 fz2Var = new fz2(str, this.h - (this.e * 30.0f), Layout.Alignment.ALIGN_CENTER, 35, -1, 5.0f, -16777216, this.b.z);
        this.j = fz2Var;
        fz2Var.c(this.e * 15.0f, (this.i / 2.0f) - (fz2Var.b() / 2.0f));
        this.k = z;
        if (z) {
            Paint paint = new Paint();
            this.l = paint;
            paint.setStyle(Paint.Style.STROKE);
            this.l.setStrokeWidth(this.e);
            float f = this.h;
            float f2 = this.e;
            this.m = f - f2;
            this.n = this.i - f2;
        }
    }

    @Override // defpackage.l60
    public void a(Canvas canvas) {
        this.j.a(canvas);
        if (this.k) {
            float f = this.e;
            canvas.drawRect(f, f, this.m, this.n, this.l);
        }
    }

    @Override // defpackage.l60
    public void e(double d) {
    }
}
