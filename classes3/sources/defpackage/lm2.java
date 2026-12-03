package defpackage;

import android.graphics.Bitmap;
import android.graphics.Canvas;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes3.dex */
public class lm2 extends ez2 {
    public float K;
    public ez2 L;
    public ez2 M;
    public ez2 N;

    public lm2(float f, qm2 qm2Var, en2 en2Var) {
        super((Bitmap) null);
        this.K = f;
        this.L = new ez2((Bitmap) null).o();
        this.M = new ez2((Bitmap) null).o();
        this.N = new ez2((Bitmap) null).o();
        I(qm2Var);
        J(en2Var);
    }

    public void I(qm2 qm2Var) {
        if (qm2Var != null) {
            this.L.q(qm2Var.v().r(this.K));
            ez2 ez2Var = this.L;
            ez2Var.x(-ez2Var.g, (((-pm2.t()) * ((ez2) this).d) * this.K) - this.L.f);
        }
    }

    public void J(en2 en2Var) {
        if (en2Var != null) {
            Bitmap bitmapR = en2Var.v().r(this.K);
            this.M.q(bitmapR);
            this.N.q(bitmapR);
            ez2 ez2Var = this.M;
            ez2Var.x(((((ez2) this).d * (-70.0f)) * this.K) - ez2Var.g, -ez2Var.f);
            ez2 ez2Var2 = this.N;
            ez2Var2.x(((((ez2) this).d * 77.0f) * this.K) - ez2Var2.g, -ez2Var2.f);
        }
    }

    public void K(float f) {
        ez2 ez2Var = this.M;
        this.N.B = f;
        ez2Var.B = f;
    }

    public void L(double d) {
        this.M.D();
        this.N.D();
        ez2 ez2Var = this.M;
        float f = ez2Var.y;
        if (f > 360.0f) {
            ez2Var.y(f - 360.0f);
            this.N.y(this.M.y);
        }
    }

    public void h(Canvas canvas) {
        this.M.f(canvas);
        this.N.f(canvas);
        this.L.f(canvas);
    }
}
