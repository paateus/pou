package defpackage;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import com.unity3d.services.UnityAdsConstants;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes2.dex */
public class qn0 extends ez2 {
    public pn0 K;
    public Bitmap L;
    public Bitmap M;
    public double N;
    public double O;
    public boolean P;
    public float Q;
    public float R;
    public float S;
    public float T;
    public Paint U;
    public int V;
    public int W;
    public int X;
    public int Y;
    public int Z;
    public c62 a0;
    public boolean b0;
    public boolean c0;
    public boolean d0;
    public boolean e0;
    public boolean f0;
    public boolean g0;
    public boolean h0;

    public qn0(pn0 pn0Var, int i, int i2) {
        super(null);
        o();
        this.K = pn0Var;
        this.a0 = new c62();
        this.V = i;
        this.W = i2;
        this.o = 8.0f;
        this.U = new Paint(1);
        P(0);
        N();
    }

    @Override // defpackage.ez2
    public void A() {
        super.A();
        this.U.setAlpha(this.C);
    }

    public void I() {
        this.g0 = true;
        this.h0 = false;
        q(this.K.d[this.X]);
    }

    public void J() {
        this.h0 = false;
        this.g0 = false;
        q(this.L);
    }

    public void K() {
        this.g0 = false;
        this.h0 = true;
        q(this.K.e[this.X]);
    }

    public void L(qn0 qn0Var) {
        P(qn0Var.X);
        O(qn0Var.c0);
    }

    public void M(float f, float f2) {
        double dMax;
        double dMax2 = 0.0d;
        if (f == UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT) {
            dMax = 0.0d;
        } else {
            float f3 = this.K.l;
            dMax = Math.max(f3 * (-0.5d), Math.min((f - (this.k + r2.g)) * 0.1d, f3 * 0.5d));
        }
        float f4 = (float) dMax;
        pn0 pn0Var = this.K;
        float f5 = pn0Var.k;
        this.Q = f4 - f5;
        this.S = f4 + f5;
        if (f2 != UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT) {
            float f6 = pn0Var.m;
            dMax2 = Math.max(f6 * (-0.45d), Math.min((f2 - (this.l + pn0Var.h)) * 0.1d, f6 * 0.45d));
        }
        float f7 = (float) dMax2;
        this.T = f7;
        this.R = f7;
    }

    public void N() {
        this.P = false;
        this.N = Math.random() * 5.0d;
        M(UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT);
        J();
    }

    public void O(boolean z) {
        this.c0 = z;
    }

    public void P(int i) {
        this.X = i;
        this.a0.g(i);
        Bitmap bitmap = this.K.c[i];
        this.L = bitmap;
        if (this.g0) {
            I();
        } else if (this.h0) {
            K();
        } else {
            q(bitmap);
        }
        this.M = this.K.f[i];
    }

    public void Q(double d) {
        if (this.P) {
            if (d > this.O) {
                this.P = false;
                this.N = d + 2.0d + (Math.random() * 5.0d);
                return;
            }
            return;
        }
        if (d > this.N) {
            this.P = true;
            this.O = d + 0.15d;
        }
    }

    @Override // defpackage.ez2
    public void h(Canvas canvas) {
        super.h(canvas);
        if (this.c0) {
            this.K.o.f(canvas);
        }
        canvas.save();
        pn0 pn0Var = this.K;
        canvas.translate(pn0Var.g, pn0Var.h);
        if (this.P) {
            Bitmap bitmap = this.M;
            pn0 pn0Var2 = this.K;
            canvas.drawBitmap(bitmap, pn0Var2.i, pn0Var2.j, this.U);
        } else {
            canvas.drawCircle(this.Q, this.R, this.K.n, this.U);
            canvas.drawCircle(this.S, this.T, this.K.n, this.U);
        }
        canvas.restore();
    }

    @Override // defpackage.ez2
    public void n(int i) {
        super.n(i);
        this.U.setAlpha(this.C);
    }
}
