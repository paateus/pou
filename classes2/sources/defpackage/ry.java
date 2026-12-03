package defpackage;

import android.graphics.Canvas;
import android.graphics.Paint;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes2.dex */
public class ry extends qn0 {
    public Paint i0;
    public float j0;
    public float k0;
    public boolean l0;
    public boolean m0;
    public boolean n0;
    public boolean o0;
    public boolean p0;
    public boolean q0;
    public boolean r0;

    public ry(pn0 pn0Var, int i, int i2, float f, float f2) {
        super(pn0Var, i, i2);
        this.j0 = f;
        this.k0 = f2;
        Paint paint = new Paint(1);
        this.i0 = paint;
        paint.setStyle(Paint.Style.STROKE);
        this.i0.setStrokeWidth(this.e * 0.3f);
    }

    @Override // defpackage.qn0
    public void N() {
        super.N();
        this.r0 = false;
        this.q0 = false;
        this.f0 = false;
        this.l = this.n;
        R();
    }

    @Override // defpackage.qn0
    public void P(int i) {
        super.P(i);
        Paint paint = this.i0;
        if (paint != null) {
            paint.setColor(this.K.b[this.X] - 16777216);
        }
    }

    public void R() {
        this.p0 = false;
        this.n0 = false;
        this.o0 = false;
        this.m0 = false;
        this.l0 = false;
    }

    @Override // defpackage.qn0, defpackage.ez2
    public void h(Canvas canvas) {
        Canvas canvas2;
        if (this.m0) {
            float f = this.g;
            float f2 = this.h;
            canvas.drawLine(f, f2, f, f2 - this.k0, this.i0);
            canvas2 = canvas;
        } else {
            canvas2 = canvas;
        }
        if (this.p0) {
            float f3 = this.g;
            float f4 = this.h;
            canvas2.drawLine(f3, f4, f3 + this.j0, f4, this.i0);
        }
        if (this.o0) {
            float f5 = this.g;
            float f6 = this.h;
            canvas2.drawLine(f5, f6, f5, f6 + this.k0, this.i0);
        }
        if (this.n0) {
            float f7 = this.g;
            float f8 = this.h;
            canvas2.drawLine(f7, f8, f7 - this.j0, f8, this.i0);
        }
        super.h(canvas2);
    }
}
