package defpackage;

import ads_mobile_sdk.ke;
import com.google.android.gms.ads.RequestConfiguration;
import com.google.android.libraries.ads.mobile.sdk.initialization.AdapterStatus;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public abstract class vw3 {
    public static ke a(AdapterStatus.InitializationState initializationState, String str, int i) {
        initializationState.getClass();
        str.getClass();
        return new ke(initializationState, str, i);
    }

    public static /* synthetic */ ke b(AdapterStatus.InitializationState initializationState, String str, int i) {
        if ((i & 1) != 0) {
            initializationState = AdapterStatus.InitializationState.b;
        }
        if ((i & 2) != 0) {
            str = RequestConfiguration.MAX_AD_CONTENT_RATING_UNSPECIFIED;
        }
        return a(initializationState, str, 0);
    }
}
