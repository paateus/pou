package defpackage;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import com.unity3d.services.UnityAdsConstants;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes2.dex */
public class av0 extends ez2 {
    public int K;
    public km L;
    public Path M;
    public Path N;
    public Paint O;

    public av0(Bitmap bitmap) {
        super(bitmap);
    }

    public void I(ua3 ua3Var) {
        this.K = -1;
        this.L = null;
    }

    public void J(km kmVar, ua3 ua3Var) {
        km kmVar2 = this.L;
        if (kmVar2 != null) {
            ua3Var.e(kmVar2);
        }
        this.L = kmVar;
    }

    @Override // defpackage.ez2
    public void f(Canvas canvas) {
        if (this.L != null) {
            canvas.save();
            canvas.translate(this.k, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT);
            canvas.drawPath(this.M, this.O);
            canvas.restore();
        }
    }
}
