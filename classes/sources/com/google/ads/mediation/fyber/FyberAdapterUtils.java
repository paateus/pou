package com.google.ads.mediation.fyber;

import android.os.Bundle;
import com.fyber.inneractive.sdk.external.InneractiveAdManager;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
class FyberAdapterUtils {
    private FyberAdapterUtils() {
    }

    public static String a() {
        return BuildConfig.ADAPTER_VERSION;
    }

    public static String b() {
        return InneractiveAdManager.getVersion();
    }

    public static void c(Bundle bundle) {
        if (bundle != null && bundle.containsKey(FyberMediationAdapter.KEY_MUTE_VIDEO)) {
            InneractiveAdManager.setMuteVideo(bundle.getBoolean(FyberMediationAdapter.KEY_MUTE_VIDEO, false));
        }
    }
}
