package defpackage;

import android.graphics.Canvas;
import com.unity3d.services.UnityAdsConstants;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes2.dex */
public class no0 extends lm2 {
    public ut1 O;

    /* JADX WARN: Multi-variable type inference failed */
    public no0(float f, qm2 qm2Var, en2 en2Var, ut1 ut1Var) {
        super(f, qm2Var, en2Var);
        this.O = ut1Var;
        ut1Var.b(UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, (((-pm2.x()) * this.d) * f) - ut1Var.r);
    }

    public void h(Canvas canvas) {
        super.h(canvas);
        this.O.d(canvas);
    }
}
