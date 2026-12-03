package com.google.ads.mediation.vungle.renderers;

import android.content.Context;
import android.os.Bundle;
import android.util.Log;
import com.google.ads.mediation.vungle.VungleConstants;
import com.google.ads.mediation.vungle.VungleFactory;
import com.google.ads.mediation.vungle.VungleInitializer;
import com.google.ads.mediation.vungle.VungleMediationAdapter;
import com.google.android.gms.ads.AdError;
import com.google.android.gms.ads.mediation.MediationAdLoadCallback;
import com.google.android.gms.ads.mediation.MediationAppOpenAd;
import com.google.android.gms.ads.mediation.MediationAppOpenAdCallback;
import com.google.android.gms.ads.mediation.MediationAppOpenAdConfiguration;
import com.vungle.ads.AdConfig;
import com.vungle.ads.BaseAd;
import com.vungle.ads.InterstitialAd;
import com.vungle.ads.InterstitialAdListener;
import com.vungle.ads.VungleAdType;
import com.vungle.ads.VungleError;
import com.vungle.ads.VungleMediationLogger;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public abstract class VungleAppOpenAd implements MediationAppOpenAd, InterstitialAdListener {
    public final MediationAdLoadCallback a;
    public final VungleFactory b;
    public InterstitialAd c;
    public MediationAppOpenAdCallback d;
    public String e;

    public VungleAppOpenAd(MediationAdLoadCallback<MediationAppOpenAd, MediationAppOpenAdCallback> mediationAdLoadCallback, VungleFactory vungleFactory) {
        mediationAdLoadCallback.getClass();
        vungleFactory.getClass();
        this.a = mediationAdLoadCallback;
        this.b = vungleFactory;
    }

    public abstract String getAdMarkup(MediationAppOpenAdConfiguration mediationAppOpenAdConfiguration);

    public abstract void maybeAddWatermarkToVungleAdConfig(AdConfig adConfig, MediationAppOpenAdConfiguration mediationAppOpenAdConfiguration);

    public void onAdClicked(BaseAd baseAd) {
        baseAd.getClass();
        MediationAppOpenAdCallback mediationAppOpenAdCallback = this.d;
        if (mediationAppOpenAdCallback == null || mediationAppOpenAdCallback == null) {
            return;
        }
        mediationAppOpenAdCallback.reportAdClicked();
    }

    public void onAdEnd(BaseAd baseAd) {
        baseAd.getClass();
        MediationAppOpenAdCallback mediationAppOpenAdCallback = this.d;
        if (mediationAppOpenAdCallback == null || mediationAppOpenAdCallback == null) {
            return;
        }
        mediationAppOpenAdCallback.onAdClosed();
    }

    public void onAdFailedToLoad(BaseAd baseAd, VungleError vungleError) {
        baseAd.getClass();
        vungleError.getClass();
        AdError adError = VungleMediationAdapter.getAdError(vungleError);
        adError.getClass();
        Log.w(VungleMediationAdapter.TAG, adError.toString());
        this.a.onFailure(adError);
    }

    public void onAdFailedToPlay(BaseAd baseAd, VungleError vungleError) {
        baseAd.getClass();
        vungleError.getClass();
        AdError adError = VungleMediationAdapter.getAdError(vungleError);
        adError.getClass();
        Log.w(VungleMediationAdapter.TAG, adError.toString());
        MediationAppOpenAdCallback mediationAppOpenAdCallback = this.d;
        if (mediationAppOpenAdCallback == null || mediationAppOpenAdCallback == null) {
            return;
        }
        mediationAppOpenAdCallback.onAdFailedToShow(adError);
    }

    public void onAdImpression(BaseAd baseAd) {
        baseAd.getClass();
        MediationAppOpenAdCallback mediationAppOpenAdCallback = this.d;
        if (mediationAppOpenAdCallback == null || mediationAppOpenAdCallback == null) {
            return;
        }
        mediationAppOpenAdCallback.reportAdImpression();
    }

    public void onAdLeftApplication(BaseAd baseAd) {
        baseAd.getClass();
    }

    public void onAdLoaded(BaseAd baseAd) {
        baseAd.getClass();
        this.d = (MediationAppOpenAdCallback) this.a.onSuccess(this);
    }

    public void onAdStart(BaseAd baseAd) {
        baseAd.getClass();
        MediationAppOpenAdCallback mediationAppOpenAdCallback = this.d;
        if (mediationAppOpenAdCallback == null || mediationAppOpenAdCallback == null) {
            return;
        }
        mediationAppOpenAdCallback.onAdOpened();
    }

    public final void render(final MediationAppOpenAdConfiguration mediationAppOpenAdConfiguration) {
        mediationAppOpenAdConfiguration.getClass();
        final Bundle mediationExtras = mediationAppOpenAdConfiguration.getMediationExtras();
        mediationExtras.getClass();
        Bundle serverParameters = mediationAppOpenAdConfiguration.getServerParameters();
        serverParameters.getClass();
        String string = serverParameters.getString(VungleConstants.KEY_APP_ID);
        if (string == null || string.length() == 0) {
            AdError adError = new AdError(101, "Failed to load app open ad from Liftoff Monetize. Missing or invalid App ID configured for this ad source instance in the AdMob or Ad Manager UI.", VungleMediationAdapter.ERROR_DOMAIN);
            Log.w(VungleMediationAdapter.TAG, adError.toString());
            this.a.onFailure(adError);
            return;
        }
        final String string2 = serverParameters.getString(VungleConstants.KEY_PLACEMENT_ID);
        if (string2 == null || string2.length() == 0) {
            AdError adError2 = new AdError(101, "Failed to load app open ad from Liftoff Monetize. Missing or Invalid Placement ID configured for this ad source instance in the AdMob or Ad Manager UI.", VungleMediationAdapter.ERROR_DOMAIN);
            Log.w(VungleMediationAdapter.TAG, adError2.toString());
            this.a.onFailure(adError2);
        } else {
            this.e = string2;
            final Context context = mediationAppOpenAdConfiguration.getContext();
            context.getClass();
            VungleInitializer vungleInitializer = VungleInitializer.getInstance();
            string.getClass();
            vungleInitializer.initialize(string, context, new VungleInitializer.VungleInitializationListener() { // from class: com.google.ads.mediation.vungle.renderers.VungleAppOpenAd.render.1
                @Override // com.google.ads.mediation.vungle.VungleInitializer.VungleInitializationListener
                public void onInitializeError(AdError adError3) {
                    adError3.getClass();
                    Log.w(VungleMediationAdapter.TAG, adError3.toString());
                    VungleAppOpenAd.this.a.onFailure(adError3);
                }

                @Override // com.google.ads.mediation.vungle.VungleInitializer.VungleInitializationListener
                public void onInitializeSuccess() {
                    AdConfig adConfigCreateAdConfig = VungleAppOpenAd.this.b.createAdConfig();
                    if (mediationExtras.containsKey(VungleConstants.KEY_ORIENTATION)) {
                        adConfigCreateAdConfig.setAdOrientation(mediationExtras.getInt(VungleConstants.KEY_ORIENTATION, 2));
                    }
                    if (mediationExtras.containsKey(VungleConstants.KEY_BACK_BUTTON_IMMEDIATELY_ENABLED)) {
                        adConfigCreateAdConfig.setBackButtonImmediatelyEnabled(mediationExtras.getBoolean(VungleConstants.KEY_BACK_BUTTON_IMMEDIATELY_ENABLED, false));
                    }
                    VungleAppOpenAd.this.maybeAddWatermarkToVungleAdConfig(adConfigCreateAdConfig, mediationAppOpenAdConfiguration);
                    VungleAppOpenAd vungleAppOpenAd = VungleAppOpenAd.this;
                    VungleFactory vungleFactory = vungleAppOpenAd.b;
                    Context context2 = context;
                    String str = string2;
                    str.getClass();
                    vungleAppOpenAd.c = vungleFactory.createInterstitialAd(context2, str, adConfigCreateAdConfig);
                    InterstitialAd interstitialAd = VungleAppOpenAd.this.c;
                    if (interstitialAd != null) {
                        interstitialAd.setAdListener(VungleAppOpenAd.this);
                    }
                    InterstitialAd interstitialAd2 = VungleAppOpenAd.this.c;
                    if (interstitialAd2 != null) {
                        interstitialAd2.setAdapterAdFormat("VungleAppOpenAd");
                    }
                    InterstitialAd interstitialAd3 = VungleAppOpenAd.this.c;
                    if (interstitialAd3 != null) {
                        interstitialAd3.load(VungleAppOpenAd.this.getAdMarkup(mediationAppOpenAdConfiguration));
                    }
                }
            });
        }
    }

    @Override // com.google.android.gms.ads.mediation.MediationAppOpenAd
    public void showAd(Context context) {
        context.getClass();
        InterstitialAd interstitialAd = this.c;
        if (interstitialAd != null) {
            if (interstitialAd != null) {
                interstitialAd.play(context);
                return;
            }
            return;
        }
        AdError adError = new AdError(107, "Failed to show app open ad from Liftoff Monetize.", VungleMediationAdapter.ERROR_DOMAIN);
        Log.w(VungleMediationAdapter.TAG, adError.toString());
        MediationAppOpenAdCallback mediationAppOpenAdCallback = this.d;
        if (mediationAppOpenAdCallback != null && mediationAppOpenAdCallback != null) {
            mediationAppOpenAdCallback.onAdFailedToShow(adError);
        }
        VungleMediationLogger.logError((VungleAdType) null, "AppOpen ad instance is null: " + this.e);
    }
}
