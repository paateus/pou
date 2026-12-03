package ads_mobile_sdk;

import android.os.Build;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class tm0 extends t71 implements lm0 {
    public final /* synthetic */ an0 a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public tm0(an0 an0Var) {
        super(0);
        this.a = an0Var;
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0018  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invoke() {
        boolean z;
        if (Build.VERSION.SDK_INT >= 30) {
            z = this.a.c.getPackageManager().hasSystemFeature("com.google.android.play.feature.HPE_EXPERIENCE");
        }
        return Boolean.valueOf(z);
    }
}
