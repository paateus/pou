package com.google.android.gms.ads.mediation;

import ads_mobile_sdk.q2;
import android.content.Context;
import com.google.android.gms.ads.AdError;
import java.util.List;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public abstract class Adapter implements MediationExtrasReceiver {
    public static final Companion Companion = new Companion(0);
    public static final String ERROR_MESSAGE_METHOD_NOT_FOUND = "Method is not found";

    public abstract com.google.android.gms.ads.VersionInfo getSDKVersionInfo();

    public abstract com.google.android.gms.ads.VersionInfo getVersionInfo();

    public abstract void initialize(Context context, InitializationCompleteCallback initializationCompleteCallback, List<MediationConfiguration> list);

    public void loadAppOpenAd(MediationAppOpenAdConfiguration mediationAppOpenAdConfiguration, MediationAdLoadCallback<MediationAppOpenAd, MediationAppOpenAdCallback> mediationAdLoadCallback) {
        mediationAppOpenAdConfiguration.getClass();
        mediationAdLoadCallback.getClass();
        mediationAdLoadCallback.onFailure(new AdError(q2.a.d(), getClass().getSimpleName().concat(" does not support app open ads."), AdError.GOOGLE_MOBILE_ADS_DOMAIN));
    }

    public void loadBannerAd(MediationBannerAdConfiguration mediationBannerAdConfiguration, MediationAdLoadCallback<MediationBannerAd, MediationBannerAdCallback> mediationAdLoadCallback) {
        mediationBannerAdConfiguration.getClass();
        mediationAdLoadCallback.getClass();
        mediationAdLoadCallback.onFailure(new AdError(q2.a.d(), getClass().getSimpleName().concat(" does not support banner ads."), AdError.GOOGLE_MOBILE_ADS_DOMAIN));
    }

    public void loadInterscrollerAd(MediationBannerAdConfiguration mediationBannerAdConfiguration, MediationAdLoadCallback<MediationInterscrollerAd, MediationBannerAdCallback> mediationAdLoadCallback) {
        mediationBannerAdConfiguration.getClass();
        mediationAdLoadCallback.getClass();
        mediationAdLoadCallback.onFailure(new AdError(q2.a.d(), getClass().getSimpleName().concat(" does not support interscroller ads."), AdError.GOOGLE_MOBILE_ADS_DOMAIN));
    }

    public void loadInterstitialAd(MediationInterstitialAdConfiguration mediationInterstitialAdConfiguration, MediationAdLoadCallback<MediationInterstitialAd, MediationInterstitialAdCallback> mediationAdLoadCallback) {
        mediationInterstitialAdConfiguration.getClass();
        mediationAdLoadCallback.getClass();
        mediationAdLoadCallback.onFailure(new AdError(q2.a.d(), getClass().getSimpleName().concat(" does not support interstitial ads."), AdError.GOOGLE_MOBILE_ADS_DOMAIN));
    }

    public void loadNativeAd(MediationNativeAdConfiguration mediationNativeAdConfiguration, MediationAdLoadCallback<UnifiedNativeAdMapper, MediationNativeAdCallback> mediationAdLoadCallback) {
        mediationNativeAdConfiguration.getClass();
        mediationAdLoadCallback.getClass();
        mediationAdLoadCallback.onFailure(new AdError(q2.a.d(), getClass().getSimpleName().concat(" does not support native ads."), AdError.GOOGLE_MOBILE_ADS_DOMAIN));
    }

    public void loadNativeAdMapper(MediationNativeAdConfiguration mediationNativeAdConfiguration, MediationAdLoadCallback<NativeAdMapper, MediationNativeAdCallback> mediationAdLoadCallback) {
        mediationNativeAdConfiguration.getClass();
        mediationAdLoadCallback.getClass();
        throw new IllegalStateException(ERROR_MESSAGE_METHOD_NOT_FOUND);
    }

    public void loadRewardedAd(MediationRewardedAdConfiguration mediationRewardedAdConfiguration, MediationAdLoadCallback<MediationRewardedAd, MediationRewardedAdCallback> mediationAdLoadCallback) {
        mediationRewardedAdConfiguration.getClass();
        mediationAdLoadCallback.getClass();
        mediationAdLoadCallback.onFailure(new AdError(q2.a.d(), getClass().getSimpleName().concat(" does not support rewarded ads."), AdError.GOOGLE_MOBILE_ADS_DOMAIN));
    }

    public void loadRewardedInterstitialAd(MediationRewardedAdConfiguration mediationRewardedAdConfiguration, MediationAdLoadCallback<MediationRewardedAd, MediationRewardedAdCallback> mediationAdLoadCallback) {
        mediationRewardedAdConfiguration.getClass();
        mediationAdLoadCallback.getClass();
        mediationAdLoadCallback.onFailure(new AdError(q2.a.d(), getClass().getSimpleName().concat(" does not support rewarded interstitial ads."), AdError.GOOGLE_MOBILE_ADS_DOMAIN));
    }

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    public static final class Companion {
        public /* synthetic */ Companion(int i) {
            this();
        }

        private Companion() {
        }
    }
}
