package ads_mobile_sdk;

import com.google.android.libraries.ads.mobile.sdk.common.VideoController;
import defpackage.pu3;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class aq3 implements pu3 {
    public final defpackage.vl3 a;

    public aq3(defpackage.vl3 vl3Var) {
        this.a = vl3Var;
    }

    @Override // defpackage.kj3
    public final Object get() {
        br3 br3Var = (br3) this.a.get();
        br3Var.getClass();
        return (VideoController.VideoLifecycleCallbacks) defpackage.xv3.c(br3Var);
    }
}
