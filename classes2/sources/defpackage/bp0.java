package defpackage;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import com.unity3d.services.UnityAdsConstants;
import me.pou.app.App;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes2.dex */
public class bp0 extends ez2 {
    public App K;
    public zp2 L;
    public int M;
    public int N;
    public float O;
    public hi0 P;
    public ez2 Q;
    public boolean R;
    public boolean S;
    public boolean T;

    public bp0(App app, zp2 zp2Var, int i, boolean z) {
        super(n23.t("flowers/stem" + (i + 1) + ".png"));
        this.K = app;
        this.L = zp2Var;
        this.M = i;
        this.O = 2.25f;
        ez2 ez2Var = new ez2(null);
        this.Q = ez2Var;
        ez2Var.o();
        this.R = i == 0 || i == 2 || i == 3;
        N(zp2Var.g0.z(i));
        this.N = 0;
        if (i == 2) {
            this.N = -10;
        } else if (i == 4) {
            this.N = 7;
        }
        int i2 = this.N;
        if (i2 != 0) {
            this.Q.y(i2);
        }
        if (z) {
            this.T = true;
            this.Q.y(this.N + (this.R ? -100 : 100));
            this.Q.z(this.R ? -0.5f : 0.5f, 0.5f);
        } else if (this.R) {
            this.Q.z(-1.0f, 1.0f);
        }
    }

    public final int I() {
        int i = this.M;
        if (i == 0) {
            return 5;
        }
        if (i == 1) {
            return 25;
        }
        if (i == 2) {
            return 3;
        }
        if (i != 3) {
            return i != 4 ? 0 : 50;
        }
        return 23;
    }

    public void J() {
        if (this.S) {
            this.S = false;
        }
        boolean z = this.R;
        ez2 ez2Var = this.Q;
        if (z) {
            float f = ez2Var.y;
            int i = this.N;
            if (f < i) {
                float f2 = f + 1.0f;
                ez2Var.y = f2;
                float f3 = 1.0f - (((i - f2) * 0.5f) / 100.0f);
                ez2Var.z(-f3, f3);
                if (this.Q.y == this.N) {
                    this.T = false;
                    return;
                }
                return;
            }
            return;
        }
        float f4 = ez2Var.y;
        int i2 = this.N;
        if (f4 > i2) {
            float f5 = f4 - 1.0f;
            ez2Var.y = f5;
            float f6 = 1.0f - (((f5 - i2) * 0.5f) / 100.0f);
            ez2Var.z(f6, f6);
            if (this.Q.y == this.N) {
                this.T = false;
            }
        }
    }

    public void K() {
        this.S = true;
        this.T = true;
    }

    public final void L() {
        if (this.P != null) {
            ez2 ez2Var = this.Q;
            float f = this.k;
            float fI = I();
            float f2 = this.O;
            ez2Var.s(f + (fI * f2), this.l + (f2 * 2.0f));
        }
    }

    public void M(float f, float f2) {
        int i = this.M;
        x(f + ((i != 0 ? i != 1 ? i != 2 ? i != 3 ? i != 4 ? UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT : 211.0f : 165.0f : 125.0f : 67.0f : 18.0f) * this.O), f2 - this.f);
        L();
    }

    public void N(hi0 hi0Var) {
        if (this.P != hi0Var) {
            this.P = hi0Var;
            if (hi0Var != null) {
                Bitmap bitmapK = hi0Var.k(this.K);
                if (bitmapK == null) {
                    this.P = null;
                } else {
                    this.Q.q(bitmapK);
                    L();
                }
            }
        }
    }

    public void O(double d) {
        if (this.S) {
            boolean z = this.R;
            ez2 ez2Var = this.Q;
            if (z) {
                float f = ez2Var.y;
                int i = this.N;
                if (f <= i - 100) {
                    this.S = false;
                    return;
                }
                float f2 = f - 1.0f;
                ez2Var.y = f2;
                float f3 = 1.0f - (((i - f2) * 0.5f) / 100.0f);
                ez2Var.z(-f3, f3);
                return;
            }
            float f4 = ez2Var.y;
            int i2 = this.N;
            if (f4 >= i2 + 100) {
                this.S = false;
                return;
            }
            float f5 = f4 + 1.0f;
            ez2Var.y = f5;
            float f6 = 1.0f - (((f5 - i2) * 0.5f) / 100.0f);
            ez2Var.z(f6, f6);
        }
    }

    @Override // defpackage.ez2
    public void f(Canvas canvas) {
        if (this.P == null) {
            return;
        }
        super.f(canvas);
        this.Q.f(canvas);
    }
}
