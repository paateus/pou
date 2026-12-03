package com.google.ads.mediation.vungle.waterfall;

import com.google.ads.mediation.vungle.VungleFactory;
import com.google.ads.mediation.vungle.renderers.VungleInterstitialAd;
import com.google.android.gms.ads.mediation.MediationAdLoadCallback;
import com.google.android.gms.ads.mediation.MediationInterstitialAd;
import com.google.android.gms.ads.mediation.MediationInterstitialAdCallback;
import com.google.android.gms.ads.mediation.MediationInterstitialAdConfiguration;
import com.vungle.ads.AdConfig;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class VungleWaterfallInterstitialAd extends VungleInterstitialAd {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public VungleWaterfallInterstitialAd(MediationAdLoadCallback<MediationInterstitialAd, MediationInterstitialAdCallback> mediationAdLoadCallback, VungleFactory vungleFactory) {
        super(mediationAdLoadCallback, vungleFactory);
        mediationAdLoadCallback.getClass();
        vungleFactory.getClass();
    }

    @Override // com.google.ads.mediation.vungle.renderers.VungleInterstitialAd
    public String getAdMarkup(MediationInterstitialAdConfiguration mediationInterstitialAdConfiguration) {
        mediationInterstitialAdConfiguration.getClass();
        return null;
    }

    @Override // com.google.ads.mediation.vungle.renderers.VungleInterstitialAd
    public void maybeAddWatermarkToVungleAdConfig(AdConfig adConfig, MediationInterstitialAdConfiguration mediationInterstitialAdConfiguration) {
        adConfig.getClass();
        mediationInterstitialAdConfiguration.getClass();
    }
}
