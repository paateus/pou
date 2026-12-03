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
import com.google.android.gms.ads.mediation.MediationInterstitialAd;
import com.google.android.gms.ads.mediation.MediationInterstitialAdCallback;
import com.google.android.gms.ads.mediation.MediationInterstitialAdConfiguration;
import com.vungle.ads.AdConfig;
import com.vungle.ads.BaseAd;
import com.vungle.ads.InterstitialAd;
import com.vungle.ads.InterstitialAdListener;
import com.vungle.ads.VungleAdType;
import com.vungle.ads.VungleError;
import com.vungle.ads.VungleMediationLogger;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public abstract class VungleInterstitialAd implements MediationInterstitialAd, InterstitialAdListener {
    public final MediationAdLoadCallback a;
    public final VungleFactory b;
    public InterstitialAd c;
    public MediationInterstitialAdCallback d;
    public String e;

    public VungleInterstitialAd(MediationAdLoadCallback<MediationInterstitialAd, MediationInterstitialAdCallback> mediationAdLoadCallback, VungleFactory vungleFactory) {
        mediationAdLoadCallback.getClass();
        vungleFactory.getClass();
        this.a = mediationAdLoadCallback;
        this.b = vungleFactory;
    }

    public abstract String getAdMarkup(MediationInterstitialAdConfiguration mediationInterstitialAdConfiguration);

    public abstract void maybeAddWatermarkToVungleAdConfig(AdConfig adConfig, MediationInterstitialAdConfiguration mediationInterstitialAdConfiguration);

    public void onAdClicked(BaseAd baseAd) {
        baseAd.getClass();
        MediationInterstitialAdCallback mediationInterstitialAdCallback = this.d;
        if (mediationInterstitialAdCallback == null || mediationInterstitialAdCallback == null) {
            return;
        }
        mediationInterstitialAdCallback.reportAdClicked();
    }

    public void onAdEnd(BaseAd baseAd) {
        baseAd.getClass();
        MediationInterstitialAdCallback mediationInterstitialAdCallback = this.d;
        if (mediationInterstitialAdCallback == null || mediationInterstitialAdCallback == null) {
            return;
        }
        mediationInterstitialAdCallback.onAdClosed();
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
        MediationInterstitialAdCallback mediationInterstitialAdCallback = this.d;
        if (mediationInterstitialAdCallback == null || mediationInterstitialAdCallback == null) {
            return;
        }
        mediationInterstitialAdCallback.onAdFailedToShow(adError);
    }

    public void onAdImpression(BaseAd baseAd) {
        baseAd.getClass();
        MediationInterstitialAdCallback mediationInterstitialAdCallback = this.d;
        if (mediationInterstitialAdCallback == null || mediationInterstitialAdCallback == null) {
            return;
        }
        mediationInterstitialAdCallback.reportAdImpression();
    }

    public void onAdLeftApplication(BaseAd baseAd) {
        baseAd.getClass();
        MediationInterstitialAdCallback mediationInterstitialAdCallback = this.d;
        if (mediationInterstitialAdCallback == null || mediationInterstitialAdCallback == null) {
            return;
        }
        mediationInterstitialAdCallback.onAdLeftApplication();
    }

    public void onAdLoaded(BaseAd baseAd) {
        baseAd.getClass();
        this.d = (MediationInterstitialAdCallback) this.a.onSuccess(this);
    }

    public void onAdStart(BaseAd baseAd) {
        baseAd.getClass();
        MediationInterstitialAdCallback mediationInterstitialAdCallback = this.d;
        if (mediationInterstitialAdCallback == null || mediationInterstitialAdCallback == null) {
            return;
        }
        mediationInterstitialAdCallback.onAdOpened();
    }

    public final void render(final MediationInterstitialAdConfiguration mediationInterstitialAdConfiguration) {
        mediationInterstitialAdConfiguration.getClass();
        final Bundle mediationExtras = mediationInterstitialAdConfiguration.getMediationExtras();
        mediationExtras.getClass();
        Bundle serverParameters = mediationInterstitialAdConfiguration.getServerParameters();
        serverParameters.getClass();
        String string = serverParameters.getString(VungleConstants.KEY_APP_ID);
        if (string == null || string.length() == 0) {
            AdError adError = new AdError(101, "Failed to load interstitial ad from Liftoff Monetize. Missing or invalid App ID.", VungleMediationAdapter.ERROR_DOMAIN);
            Log.w(VungleMediationAdapter.TAG, adError.toString());
            this.a.onFailure(adError);
            return;
        }
        final String string2 = serverParameters.getString(VungleConstants.KEY_PLACEMENT_ID);
        if (string2 == null || string2.length() == 0) {
            AdError adError2 = new AdError(101, "Failed to load interstitial ad from Liftoff Monetize. Missing or Invalid Placement ID.", VungleMediationAdapter.ERROR_DOMAIN);
            Log.w(VungleMediationAdapter.TAG, adError2.toString());
            this.a.onFailure(adError2);
        } else {
            this.e = string2;
            final Context context = mediationInterstitialAdConfiguration.getContext();
            context.getClass();
            VungleInitializer.getInstance().initialize(string, context, new VungleInitializer.VungleInitializationListener() { // from class: com.google.ads.mediation.vungle.renderers.VungleInterstitialAd.render.1
                @Override // com.google.ads.mediation.vungle.VungleInitializer.VungleInitializationListener
                public void onInitializeError(AdError adError3) {
                    adError3.getClass();
                    Log.w(VungleMediationAdapter.TAG, adError3.toString());
                    VungleInterstitialAd.this.a.onFailure(adError3);
                }

                @Override // com.google.ads.mediation.vungle.VungleInitializer.VungleInitializationListener
                public void onInitializeSuccess() {
                    AdConfig adConfigCreateAdConfig = VungleInterstitialAd.this.b.createAdConfig();
                    if (mediationExtras.containsKey(VungleConstants.KEY_ORIENTATION)) {
                        adConfigCreateAdConfig.setAdOrientation(mediationExtras.getInt(VungleConstants.KEY_ORIENTATION, 2));
                    }
                    VungleInterstitialAd.this.maybeAddWatermarkToVungleAdConfig(adConfigCreateAdConfig, mediationInterstitialAdConfiguration);
                    InterstitialAd interstitialAdCreateInterstitialAd = VungleInterstitialAd.this.b.createInterstitialAd(context, string2, adConfigCreateAdConfig);
                    VungleInterstitialAd.this.c = interstitialAdCreateInterstitialAd;
                    interstitialAdCreateInterstitialAd.setAdListener(VungleInterstitialAd.this);
                    interstitialAdCreateInterstitialAd.setAdapterAdFormat("VungleInterstitialAd");
                    String adMarkup = VungleInterstitialAd.this.getAdMarkup(mediationInterstitialAdConfiguration);
                    if (adMarkup != null) {
                        interstitialAdCreateInterstitialAd.load(adMarkup);
                    } else {
                        interstitialAdCreateInterstitialAd.load();
                    }
                }
            });
        }
    }

    @Override // com.google.android.gms.ads.mediation.MediationInterstitialAd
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
        AdError adError = new AdError(107, "Failed to show interstitial ad from Liftoff Monetize.", VungleMediationAdapter.ERROR_DOMAIN);
        Log.w(VungleMediationAdapter.TAG, adError.toString());
        MediationInterstitialAdCallback mediationInterstitialAdCallback = this.d;
        if (mediationInterstitialAdCallback != null && mediationInterstitialAdCallback != null) {
            mediationInterstitialAdCallback.onAdFailedToShow(adError);
        }
        VungleMediationLogger.logError((VungleAdType) null, "Interstitial ad instance is null: " + this.e);
    }
}
