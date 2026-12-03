package ads_mobile_sdk;

import com.google.android.libraries.ads.mobile.sdk.initialization.InitializationConfig;
import defpackage.z94;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class ja1 {
    public volatile InitializationConfig a;

    public final InitializationConfig a() {
        z94 z94Var;
        InitializationConfig initializationConfig = this.a;
        if (initializationConfig == null) {
            f01.b("InitializationConfig is requested but null. MobileAds.initialize() must be called first.", null);
            IllegalStateException illegalStateException = new IllegalStateException("InitializationConfig is requested but null. MobileAds.initialize() must be called first.");
            illegalStateException.printStackTrace();
            bu buVar = au.a;
            if (buVar == bu.b || buVar == bu.c) {
                throw illegalStateException;
            }
            if (buVar == bu.a && (z94Var = sr3.a) != null) {
                ((as3) z94Var).a("InitializationConfig is requested but null. MobileAds.initialize() must be called first.", (Throwable) illegalStateException);
                return initializationConfig;
            }
        }
        return initializationConfig;
    }
}
