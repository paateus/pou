package com.google.ads.mediation.vungle;

import android.content.Context;
import android.util.Log;
import com.google.android.gms.ads.AdSize;
import com.vungle.ads.BidTokenCallback;
import com.vungle.ads.InitializationListener;
import com.vungle.ads.VungleAds;
import com.vungle.ads.VungleBannerView;
import com.vungle.ads.VungleMediationLogger;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class VungleSdkWrapper {
    public static final VungleSdkWrapper INSTANCE = new VungleSdkWrapper();
    public static SdkWrapper delegate = new SdkWrapper() { // from class: com.google.ads.mediation.vungle.VungleSdkWrapper$delegate$1
        @Override // com.google.ads.mediation.vungle.SdkWrapper
        public void getBiddingToken(Context context, BidTokenCallback bidTokenCallback) {
            context.getClass();
            bidTokenCallback.getClass();
            VungleAds.Companion.getBiddingToken(context, bidTokenCallback);
        }

        @Override // com.google.ads.mediation.vungle.SdkWrapper
        public String getSdkVersion() {
            return VungleAds.Companion.getSdkVersion();
        }

        @Override // com.google.ads.mediation.vungle.SdkWrapper
        public void init(Context context, String str, InitializationListener initializationListener) {
            context.getClass();
            str.getClass();
            initializationListener.getClass();
            VungleAds.Companion.init(context, str, initializationListener);
        }

        @Override // com.google.ads.mediation.vungle.SdkWrapper
        public boolean isInitialized() {
            return VungleAds.Companion.isInitialized();
        }
    };

    private VungleSdkWrapper() {
    }

    public static final void logCustomSizeForBannerPlacement(VungleBannerView vungleBannerView, String str, String str2, AdSize adSize) {
        vungleBannerView.getClass();
        str.getClass();
        str2.getClass();
        adSize.getClass();
        if (VungleAds.Companion.isInline(str2)) {
            return;
        }
        int width = adSize.getWidth();
        AdSize adSize2 = AdSize.BANNER;
        if (width == adSize2.getWidth() && adSize.getHeight() == adSize2.getHeight()) {
            return;
        }
        int width2 = adSize.getWidth();
        AdSize adSize3 = AdSize.MEDIUM_RECTANGLE;
        if (width2 == adSize3.getWidth() && adSize.getHeight() == adSize3.getHeight()) {
            return;
        }
        int width3 = adSize.getWidth();
        AdSize adSize4 = AdSize.LEADERBOARD;
        if (width3 == adSize4.getWidth() && adSize.getHeight() == adSize4.getHeight()) {
            return;
        }
        vungleBannerView.setAdapterAdFormat(str);
        VungleMediationLogger.logError(vungleBannerView, "CustomBannerSizeMismatch:w-" + adSize.getWidth() + "|h-" + adSize.getHeight());
        Log.e(VungleMediationAdapter.TAG, "Please use a Liftoff inline placement ID in order to use custom size banner: placementId=" + str2 + " adSize=" + adSize);
    }
}
