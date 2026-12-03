package defpackage;

import android.graphics.Canvas;
import android.graphics.Paint;
import com.unity3d.services.UnityAdsConstants;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes2.dex */
public class uy extends qn0 {
    public Paint i0;
    public Paint j0;
    public Paint k0;
    public float l0;
    public float m0;
    public float n0;
    public float o0;
    public boolean p0;
    public boolean q0;
    public boolean r0;
    public boolean s0;
    public boolean t0;
    public boolean u0;
    public boolean v0;
    public boolean w0;
    public boolean x0;

    public uy(pn0 pn0Var, int i, int i2) {
        super(pn0Var, i, i2);
        Paint paint = new Paint(1);
        this.i0 = paint;
        Paint.Style style = Paint.Style.STROKE;
        paint.setStyle(style);
        this.i0.setStrokeCap(Paint.Cap.ROUND);
        this.i0.setStrokeWidth(this.e * 0.7f);
        Paint paint2 = new Paint(1);
        this.j0 = paint2;
        paint2.setColor(-10066330);
        this.j0.setStyle(style);
        this.j0.setStrokeWidth(this.d);
        float f = this.h - this.g;
        this.l0 = f;
        this.m0 = 22.5f;
        this.n0 = f + 22.5f;
        this.k0 = new Paint(1);
        this.o0 = this.l0 + this.e;
    }

    @Override // defpackage.qn0
    public void N() {
        super.N();
        this.x0 = false;
        this.v0 = false;
        this.w0 = false;
        this.u0 = false;
        this.t0 = false;
        this.r0 = false;
        this.s0 = false;
        this.q0 = false;
        this.p0 = false;
    }

    @Override // defpackage.qn0
    public void P(int i) {
        super.P(i);
        Paint paint = this.i0;
        if (paint != null) {
            paint.setColor(this.K.b[i] - 16777216);
        }
    }

    public void R() {
        this.k0.setColor(this.K.b[this.X] + 1711276032);
        this.p0 = true;
    }

    public boolean S() {
        return this.q0 || this.s0 || this.r0 || this.t0;
    }

    public void T() {
        this.q0 = this.u0;
        this.t0 = this.x0;
        this.s0 = this.w0;
        this.r0 = this.v0;
    }

    public void U() {
        this.p0 = false;
    }

    @Override // defpackage.qn0, defpackage.ez2
    public void h(Canvas canvas) {
        Canvas canvas2;
        if (this.p0) {
            canvas2 = canvas;
        } else {
            float f = this.l0;
            canvas.drawLine(UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, f, this.m0, f, this.j0);
            canvas2 = canvas;
            canvas2.drawLine(UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, this.l0, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, this.n0, this.j0);
        }
        if (this.u0) {
            float f2 = this.g;
            canvas2.drawLine(f2, this.h, f2, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, this.i0);
        }
        if (this.x0) {
            float f3 = this.g;
            float f4 = this.h;
            canvas2.drawLine(f3, f4, this.e, f4, this.i0);
        }
        if (this.w0) {
            float f5 = this.g;
            canvas2.drawLine(f5, this.h, f5, this.f, this.i0);
        }
        if (this.v0) {
            float f6 = this.g;
            float f7 = this.h;
            canvas2.drawLine(f6, f7, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, f7, this.i0);
        }
        if (this.b0) {
            super.h(canvas2);
        }
    }
}
