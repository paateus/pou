package ads_mobile_sdk;

import android.os.Bundle;
import com.google.android.libraries.ads.mobile.sdk.initialization.InitializationConfig;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class z71 extends t71 implements lm0 {
    public final /* synthetic */ a81 a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public z71(a81 a81Var) {
        super(0);
        this.a = a81Var;
    }

    public final Object invoke() {
        Bundle bundleD;
        InitializationConfig initializationConfigA = this.a.d.a();
        boolean z = true;
        if (initializationConfigA == null || (bundleD = initializationConfigA.d()) == null || !bundleD.getBoolean("force_use_cronet")) {
            ex0 ex0Var = this.a.a;
            ex0Var.getClass();
            if (!((Boolean) ex0Var.a("gads:use_cronet_for_http_client:enabled", Boolean.FALSE, yr.b)).booleanValue()) {
                z = false;
            }
        }
        return Boolean.valueOf(z);
    }
}
