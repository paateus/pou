package com.google.ads.mediation.vungle;

import android.content.Context;
import com.vungle.ads.AdConfig;
import com.vungle.ads.InterstitialAd;
import com.vungle.ads.NativeAd;
import com.vungle.ads.RewardedAd;
import com.vungle.ads.VungleAdSize;
import com.vungle.ads.VungleBannerView;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class VungleFactory {
    public final AdConfig createAdConfig() {
        return new AdConfig();
    }

    public final VungleBannerView createBannerAd(Context context, String str, VungleAdSize vungleAdSize) {
        context.getClass();
        str.getClass();
        vungleAdSize.getClass();
        return new VungleBannerView(context, str, vungleAdSize);
    }

    public final InterstitialAd createInterstitialAd(Context context, String str, AdConfig adConfig) {
        context.getClass();
        str.getClass();
        adConfig.getClass();
        return new InterstitialAd(context, str, adConfig);
    }

    public final NativeAd createNativeAd(Context context, String str) {
        context.getClass();
        str.getClass();
        return new NativeAd(context, str);
    }

    public final RewardedAd createRewardedAd(Context context, String str, AdConfig adConfig) {
        context.getClass();
        str.getClass();
        adConfig.getClass();
        return new RewardedAd(context, str, adConfig);
    }
}
