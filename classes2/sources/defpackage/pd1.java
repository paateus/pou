package defpackage;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import com.unity3d.services.UnityAdsConstants;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes2.dex */
public class pd1 extends ez2 {
    public Bitmap K;
    public Bitmap L;
    public ez2 M;
    public boolean N;
    public boolean O;
    public double P;
    public float Q;
    public jl2 R;
    public boolean S;
    public boolean T;

    public pd1(Bitmap bitmap, Bitmap bitmap2, float f) {
        super(null);
        this.K = bitmap;
        this.L = bitmap2;
        ez2 ez2Var = new ez2(null);
        this.M = ez2Var;
        ez2Var.o();
        z(f, f);
        K();
        o();
    }

    public void I() {
        this.N = true;
        this.O = false;
        this.s = -this.Q;
        this.P = 0.0d;
    }

    public void J(double d) {
        this.N = true;
        this.O = true;
        this.s = this.Q;
        this.P = d;
    }

    public void K() {
        q(this.K);
        this.M.n(0);
        this.N = false;
        this.R = null;
        float f = -this.Q;
        this.s = f;
        this.r = f;
        this.P = 0.0d;
        this.T = false;
        this.S = false;
    }

    public void L(jl2 jl2Var) {
        this.R = jl2Var;
        this.M.q(((dj0) jl2Var).o());
        this.M.s(this.g, this.h);
    }

    public void M(double d) {
        E();
        if (this.N) {
            boolean z = this.O;
            float f = this.r;
            if (z) {
                if (f > UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT) {
                    this.N = false;
                    q(this.L);
                    this.M.n(255);
                }
            } else if (f < UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT) {
                this.N = false;
                q(this.K);
                this.M.n(0);
            }
        }
        double d2 = this.P;
        if (d2 <= 0.0d || d <= d2) {
            return;
        }
        this.P = 0.0d;
        I();
    }

    @Override // defpackage.ez2
    public void h(Canvas canvas) {
        super.h(canvas);
        this.M.f(canvas);
    }

    @Override // defpackage.ez2
    public void z(float f, float f2) {
        super.z(f, f2);
        this.Q = f;
    }
}
