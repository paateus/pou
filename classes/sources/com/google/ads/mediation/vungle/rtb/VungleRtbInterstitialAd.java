package com.google.ads.mediation.vungle.rtb;

import android.text.TextUtils;
import com.google.ads.mediation.vungle.VungleFactory;
import com.google.ads.mediation.vungle.renderers.VungleInterstitialAd;
import com.google.android.gms.ads.mediation.MediationAdLoadCallback;
import com.google.android.gms.ads.mediation.MediationInterstitialAd;
import com.google.android.gms.ads.mediation.MediationInterstitialAdCallback;
import com.google.android.gms.ads.mediation.MediationInterstitialAdConfiguration;
import com.vungle.ads.AdConfig;
import com.vungle.ads.InterstitialAdListener;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public class VungleRtbInterstitialAd extends VungleInterstitialAd implements MediationInterstitialAd, InterstitialAdListener {
    public VungleRtbInterstitialAd(MediationAdLoadCallback<MediationInterstitialAd, MediationInterstitialAdCallback> mediationAdLoadCallback, VungleFactory vungleFactory) {
        super(mediationAdLoadCallback, vungleFactory);
    }

    @Override // com.google.ads.mediation.vungle.renderers.VungleInterstitialAd
    public String getAdMarkup(MediationInterstitialAdConfiguration mediationInterstitialAdConfiguration) {
        return mediationInterstitialAdConfiguration.getBidResponse();
    }

    @Override // com.google.ads.mediation.vungle.renderers.VungleInterstitialAd
    public void maybeAddWatermarkToVungleAdConfig(AdConfig adConfig, MediationInterstitialAdConfiguration mediationInterstitialAdConfiguration) {
        String watermark = mediationInterstitialAdConfiguration.getWatermark();
        if (TextUtils.isEmpty(watermark)) {
            return;
        }
        adConfig.setWatermark(watermark);
    }
}
