package defpackage;

import android.graphics.Canvas;
import android.graphics.Paint;
import com.unity3d.services.UnityAdsConstants;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes2.dex */
public class cu {
    public Paint a;
    public float b;
    public float c;
    public float d;
    public float e;

    public cu(Paint paint) {
        this.a = paint;
    }

    public void a(Canvas canvas) {
        canvas.save();
        canvas.translate(this.b, this.c);
        canvas.drawRect(UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, this.d, this.e, this.a);
        canvas.restore();
    }
}
