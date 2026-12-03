package ads_mobile_sdk;

import android.hardware.SensorManager;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class qp1 extends t71 implements nm0 {
    public final /* synthetic */ sp1 a;
    public final /* synthetic */ rp1 b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public qp1(sp1 sp1Var, rp1 rp1Var) {
        super(1);
        this.a = sp1Var;
        this.b = rp1Var;
    }

    public final Object invoke(Object obj) {
        SensorManager sensorManager = this.a.c;
        if (sensorManager != null) {
            sensorManager.unregisterListener(this.b);
        }
        return j03.a;
    }
}
