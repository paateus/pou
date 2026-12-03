package com.google.ads.mediation.fyber;

import com.fyber.inneractive.sdk.external.InneractiveAdManager;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class FyberSdkWrapper {
    public static final FyberSdkWrapper INSTANCE = new FyberSdkWrapper();
    public static SdkWrapper a = new SdkWrapper() { // from class: com.google.ads.mediation.fyber.FyberSdkWrapper$delegate$1
        @Override // com.google.ads.mediation.fyber.SdkWrapper
        public boolean isInitialized() {
            return InneractiveAdManager.wasInitialized();
        }
    };

    private FyberSdkWrapper() {
    }

    public static final SdkWrapper getDelegate() {
        return a;
    }

    public static final void setDelegate(SdkWrapper sdkWrapper) {
        sdkWrapper.getClass();
        a = sdkWrapper;
    }

    public static /* synthetic */ void getDelegate$annotations() {
    }
}
