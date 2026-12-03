package defpackage;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import com.unity3d.services.UnityAdsConstants;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes2.dex */
public class vn2 extends ez2 {
    public un2 K;
    public int L;
    public float M;
    public boolean N;
    public boolean O;
    public boolean P;
    public boolean Q;
    public wn2 R;
    public boolean S;
    public ez2 T;
    public ez2 U;
    public ez2 V;

    public vn2(un2 un2Var, wn2 wn2Var) {
        super(null);
        this.K = un2Var;
        this.R = wn2Var;
        J(1);
        this.T = new ez2(this.K.c);
        this.U = new ez2(null);
        this.V = new ez2(this.K.i);
    }

    @Override // defpackage.ez2
    public void C() {
        super.C();
        float f = this.k;
        if (f < UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT || f > this.R.b - this.e) {
            this.p = -this.p;
            int i = this.L;
            if (i == 4 || i == 5) {
                this.r = -this.r;
            }
        }
    }

    public boolean I(float f) {
        return this.l + this.M > f;
    }

    public void J(int i) {
        this.L = i;
        this.Q = false;
        this.P = false;
        this.O = false;
        this.N = false;
        this.q = UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT;
        this.p = UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT;
        n(255);
        this.r = 1.0f;
        this.S = false;
        if (i == 1) {
            q((Bitmap) this.K.a.get((int) (Math.random() * this.K.j)));
            this.M = this.K.l;
            this.r = Math.random() <= 0.5d ? -1.0f : 1.0f;
            return;
        }
        if (i == 2) {
            q((Bitmap) this.K.b.get((int) (Math.random() * this.K.k)));
            this.M = this.K.m;
            this.r = Math.random() <= 0.5d ? -1.0f : 1.0f;
        } else if (i == 3) {
            q(this.K.d);
            this.M = this.K.n;
        } else if (i == 4) {
            q(this.K.e);
            this.M = this.K.o;
        } else {
            if (i != 5) {
                return;
            }
            q(this.K.f);
            this.M = this.K.p;
        }
    }

    public void K(boolean z) {
        this.P = true;
        ez2 ez2Var = this.U;
        un2 un2Var = this.K;
        ez2Var.q(z ? un2Var.g : un2Var.h);
        ez2 ez2Var2 = this.U;
        ez2Var2.x((this.e * 0.8f) - (ez2Var2.e / 2.0f), (-ez2Var2.f) + this.M);
    }

    public void L() {
        this.S = true;
        ez2 ez2Var = this.T;
        ez2Var.x((this.e / 2.0f) - (ez2Var.e / 2.0f), (-ez2Var.f) + this.M);
    }

    public void M(float f, boolean z) {
        this.O = true;
        float f2 = z ? 1.0f : -1.0f;
        this.r = f2;
        this.p = f * f2;
    }

    public void N(boolean z) {
        this.Q = z;
        if (z) {
            ez2 ez2Var = this.V;
            ez2Var.x((this.e * 0.2f) - (ez2Var.e / 2.0f), (-ez2Var.f) + this.M);
        }
    }

    @Override // defpackage.ez2
    public void g(Canvas canvas, float f) {
        super.g(canvas, f);
        if (this.S) {
            canvas.save();
            canvas.translate(this.k + (this.p * f), this.l);
            this.T.f(canvas);
            canvas.restore();
        }
        if (this.P) {
            canvas.save();
            canvas.translate(this.k + (this.p * f), this.l);
            this.U.f(canvas);
            canvas.restore();
        }
        if (this.Q) {
            canvas.save();
            canvas.translate(this.k + (this.p * f), this.l);
            this.V.f(canvas);
            canvas.restore();
        }
    }
}
