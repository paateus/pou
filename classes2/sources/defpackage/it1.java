package defpackage;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.ColorMatrix;
import android.graphics.ColorMatrixColorFilter;
import android.graphics.Paint;
import com.unity3d.services.UnityAdsConstants;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes2.dex */
public class it1 extends ez2 {
    public static Bitmap V;
    public static ColorMatrix W = new ColorMatrix();
    public Paint K;
    public float L;
    public float M;
    public float N;
    public float O;
    public float P;
    public float Q;
    public float R;
    public float S;
    public float T;
    public float U;

    public it1() {
        super(I());
        n23.a(W, (int) (Math.random() * 360.0d), UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT);
        this.c.setColorFilter(new ColorMatrixColorFilter(W));
        this.K = new Paint(1);
        this.P = 9.0f;
        this.Q = this.g;
        this.R = this.h + 13.5f;
        this.U = 22.5f;
        this.S = 11.25f;
        this.T = 11.25f;
        J(UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT);
        o();
    }

    public static Bitmap I() {
        if (V == null) {
            V = n23.t("poop/red.png");
        }
        return V;
    }

    public void J(float f, float f2) {
        double dMax;
        double dMax2 = 0.0d;
        if (f == UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT) {
            dMax = 0.0d;
        } else {
            dMax = Math.max(-r1, Math.min((f - (this.k + this.Q)) * 0.1d, this.S));
        }
        float f3 = (float) dMax;
        float f4 = this.U;
        this.L = f3 - f4;
        this.N = f3 + f4;
        if (f2 != UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT) {
            dMax2 = Math.max(-r13, Math.min((f2 - (this.l + this.R)) * 0.1d, this.T));
        }
        float f5 = (float) dMax2;
        this.O = f5;
        this.M = f5;
    }

    @Override // defpackage.ez2
    public void f(Canvas canvas) {
        super.f(canvas);
        canvas.save();
        canvas.translate(this.k + this.Q, this.l + this.R);
        canvas.scale(this.r, this.t);
        canvas.drawCircle(this.L, this.M, this.P, this.K);
        canvas.drawCircle(this.N, this.O, this.P, this.K);
        canvas.restore();
    }
}
