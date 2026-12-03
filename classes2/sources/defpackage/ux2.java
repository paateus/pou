package defpackage;

import android.graphics.Bitmap;
import com.unity3d.services.UnityAdsConstants;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes2.dex */
public class ux2 extends ez2 {
    public ua3 K;
    public float L;
    public float M;
    public float N;
    public km O;

    public ux2(Bitmap bitmap, ua3 ua3Var, float f) {
        super(bitmap);
        this.K = ua3Var;
        this.L = f;
        float f2 = this.d * 24.0f;
        this.N = f2;
        this.M = f2;
    }

    public void I() {
        km kmVar = this.O;
        if (kmVar != null) {
            this.K.e(kmVar);
            this.O = null;
        }
    }

    public void J(boolean z, float f, float f2) {
        x(f - (z ? this.e : 0.0f), f2 - this.f);
        km kmVar = this.O;
        if (kmVar != null) {
            this.K.e(kmVar);
        }
        um umVar = new um();
        q23 q23Var = umVar.c;
        float f3 = this.M;
        if (z) {
            f3 = -f3;
        }
        float f4 = this.L;
        q23Var.m((f + f3) / f4, (-(f2 - this.N)) / f4);
        this.O = this.K.c(umVar);
        us1 us1Var = new us1();
        float f5 = this.M;
        float f6 = this.L;
        us1Var.k(f5 / f6, this.N / f6);
        wg0 wg0Var = new wg0();
        wg0Var.a = us1Var;
        wg0Var.e = UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT;
        wg0Var.c = 0.1f;
        this.O.c(wg0Var);
    }
}
