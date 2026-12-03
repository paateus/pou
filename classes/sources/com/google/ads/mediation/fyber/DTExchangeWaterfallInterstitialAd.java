package com.google.ads.mediation.fyber;

import android.app.Activity;
import android.content.Context;
import android.os.Bundle;
import android.text.TextUtils;
import android.util.Log;
import com.fyber.inneractive.sdk.external.InneractiveAdManager;
import com.fyber.inneractive.sdk.external.InneractiveAdRequest;
import com.fyber.inneractive.sdk.external.InneractiveAdSpot;
import com.fyber.inneractive.sdk.external.InneractiveAdSpotManager;
import com.fyber.inneractive.sdk.external.InneractiveErrorCode;
import com.fyber.inneractive.sdk.external.InneractiveFullscreenAdEventsListener;
import com.fyber.inneractive.sdk.external.InneractiveFullscreenUnitController;
import com.fyber.inneractive.sdk.external.InneractiveUnitController;
import com.fyber.inneractive.sdk.external.OnFyberMarketplaceInitializedListener;
import com.google.android.gms.ads.AdError;
import com.google.android.gms.ads.MobileAds;
import com.google.android.gms.ads.RequestConfiguration;
import com.google.android.gms.ads.mediation.MediationAdLoadCallback;
import com.google.android.gms.ads.mediation.MediationInterstitialAd;
import com.google.android.gms.ads.mediation.MediationInterstitialAdCallback;
import com.google.android.gms.ads.mediation.MediationInterstitialAdConfiguration;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class DTExchangeWaterfallInterstitialAd implements MediationInterstitialAd, InneractiveAdSpot.RequestListener, InneractiveFullscreenAdEventsListener {
    public MediationAdLoadCallback a;
    public InneractiveAdSpot b;
    public MediationInterstitialAdCallback c;

    public final void loadAd(final MediationInterstitialAdConfiguration mediationInterstitialAdConfiguration, final MediationAdLoadCallback<MediationInterstitialAd, MediationInterstitialAdCallback> mediationAdLoadCallback) {
        mediationInterstitialAdConfiguration.getClass();
        mediationAdLoadCallback.getClass();
        this.a = mediationAdLoadCallback;
        Bundle serverParameters = mediationInterstitialAdConfiguration.getServerParameters();
        serverParameters.getClass();
        String string = serverParameters.getString("applicationId");
        AdError adError = new AdError(101, "App ID is null or empty.", DTExchangeErrorCodes.ERROR_DOMAIN);
        if (TextUtils.isEmpty(string)) {
            Log.w(FyberMediationAdapter.e, adError.getMessage());
            mediationAdLoadCallback.onFailure(adError);
            return;
        }
        final String string2 = serverParameters.getString("spotId");
        if (TextUtils.isEmpty(string2)) {
            AdError adError2 = new AdError(101, "Cannot render interstitial ad. Please define a valid spot id on the AdMob UI.", DTExchangeErrorCodes.ERROR_DOMAIN);
            Log.w(FyberMediationAdapter.e, adError2.getMessage());
            mediationAdLoadCallback.onFailure(adError2);
        } else {
            InneractiveAdManager.setMediationName(FyberMediationAdapter.f);
            InneractiveAdManager.setMediationVersion(MobileAds.getVersion().toString());
            InneractiveAdManager.initialize(mediationInterstitialAdConfiguration.getContext(), string, new OnFyberMarketplaceInitializedListener() { // from class: com.google.ads.mediation.fyber.DTExchangeWaterfallInterstitialAd.loadAd.1
                @Override // com.fyber.inneractive.sdk.external.OnFyberMarketplaceInitializedListener
                public void onFyberMarketplaceInitialized(OnFyberMarketplaceInitializedListener.FyberInitStatus fyberInitStatus) {
                    fyberInitStatus.getClass();
                    if (fyberInitStatus != OnFyberMarketplaceInitializedListener.FyberInitStatus.SUCCESSFULLY) {
                        AdError adError3 = DTExchangeErrorCodes.getAdError(fyberInitStatus);
                        Log.w(FyberMediationAdapter.e, adError3.getMessage());
                        mediationAdLoadCallback.onFailure(adError3);
                        return;
                    }
                    DTExchangeWaterfallInterstitialAd dTExchangeWaterfallInterstitialAd = this;
                    InneractiveAdSpot inneractiveAdSpotCreateSpot = InneractiveAdSpotManager.get().createSpot();
                    inneractiveAdSpotCreateSpot.getClass();
                    dTExchangeWaterfallInterstitialAd.b = inneractiveAdSpotCreateSpot;
                    InneractiveFullscreenUnitController inneractiveFullscreenUnitController = new InneractiveFullscreenUnitController();
                    InneractiveAdSpot inneractiveAdSpot = this.b;
                    InneractiveAdSpot inneractiveAdSpot2 = null;
                    if (inneractiveAdSpot == null) {
                        vz0.l("interstitialSpot");
                        inneractiveAdSpot = null;
                    }
                    inneractiveAdSpot.addUnitController(inneractiveFullscreenUnitController);
                    InneractiveAdSpot inneractiveAdSpot3 = this.b;
                    if (inneractiveAdSpot3 == null) {
                        vz0.l("interstitialSpot");
                        inneractiveAdSpot3 = null;
                    }
                    inneractiveAdSpot3.setRequestListener(this);
                    FyberAdapterUtils.c(mediationInterstitialAdConfiguration.getMediationExtras());
                    InneractiveAdRequest inneractiveAdRequest = new InneractiveAdRequest(string2);
                    InneractiveAdSpot inneractiveAdSpot4 = this.b;
                    if (inneractiveAdSpot4 == null) {
                        vz0.l("interstitialSpot");
                    } else {
                        inneractiveAdSpot2 = inneractiveAdSpot4;
                    }
                    inneractiveAdSpot2.requestAd(inneractiveAdRequest);
                }
            });
        }
    }

    @Override // com.fyber.inneractive.sdk.external.InneractiveFullscreenAdEventsListener, com.fyber.inneractive.sdk.external.InneractiveUnitController.EventsListener
    public void onAdClicked(InneractiveAdSpot inneractiveAdSpot) {
        MediationInterstitialAdCallback mediationInterstitialAdCallback = this.c;
        if (mediationInterstitialAdCallback != null) {
            mediationInterstitialAdCallback.reportAdClicked();
        }
    }

    @Override // com.fyber.inneractive.sdk.external.InneractiveFullscreenAdEventsListener
    public void onAdDismissed(InneractiveAdSpot inneractiveAdSpot) {
        MediationInterstitialAdCallback mediationInterstitialAdCallback = this.c;
        if (mediationInterstitialAdCallback != null) {
            mediationInterstitialAdCallback.onAdClosed();
        }
        InneractiveAdSpot inneractiveAdSpot2 = this.b;
        if (inneractiveAdSpot2 == null) {
            vz0.l("interstitialSpot");
            inneractiveAdSpot2 = null;
        }
        inneractiveAdSpot2.destroy();
    }

    @Override // com.fyber.inneractive.sdk.external.InneractiveFullscreenAdEventsListener, com.fyber.inneractive.sdk.external.InneractiveUnitController.EventsListener
    public void onAdEnteredErrorState(InneractiveAdSpot inneractiveAdSpot, InneractiveUnitController.AdDisplayError adDisplayError) {
        String message;
        if (adDisplayError == null || (message = adDisplayError.getMessage()) == null) {
            message = RequestConfiguration.MAX_AD_CONTENT_RATING_UNSPECIFIED;
        }
        AdError adError = new AdError(108, message, DTExchangeErrorCodes.ERROR_DOMAIN);
        MediationInterstitialAdCallback mediationInterstitialAdCallback = this.c;
        if (mediationInterstitialAdCallback != null) {
            mediationInterstitialAdCallback.onAdFailedToShow(adError);
        }
        InneractiveAdSpot inneractiveAdSpot2 = this.b;
        if (inneractiveAdSpot2 == null) {
            vz0.l("interstitialSpot");
            inneractiveAdSpot2 = null;
        }
        inneractiveAdSpot2.destroy();
    }

    @Override // com.fyber.inneractive.sdk.external.InneractiveFullscreenAdEventsListener, com.fyber.inneractive.sdk.external.InneractiveUnitController.EventsListener
    public void onAdImpression(InneractiveAdSpot inneractiveAdSpot) {
        MediationInterstitialAdCallback mediationInterstitialAdCallback = this.c;
        if (mediationInterstitialAdCallback != null) {
            mediationInterstitialAdCallback.onAdOpened();
        }
        MediationInterstitialAdCallback mediationInterstitialAdCallback2 = this.c;
        if (mediationInterstitialAdCallback2 != null) {
            mediationInterstitialAdCallback2.reportAdImpression();
        }
    }

    @Override // com.fyber.inneractive.sdk.external.InneractiveFullscreenAdEventsListener, com.fyber.inneractive.sdk.external.InneractiveUnitController.EventsListener
    public void onAdWillOpenExternalApp(InneractiveAdSpot inneractiveAdSpot) {
        MediationInterstitialAdCallback mediationInterstitialAdCallback = this.c;
        if (mediationInterstitialAdCallback != null) {
            mediationInterstitialAdCallback.onAdLeftApplication();
        }
    }

    @Override // com.fyber.inneractive.sdk.external.InneractiveAdSpot.RequestListener
    public void onInneractiveFailedAdRequest(InneractiveAdSpot inneractiveAdSpot, InneractiveErrorCode inneractiveErrorCode) {
        AdError adError = DTExchangeErrorCodes.getAdError(inneractiveErrorCode);
        Log.w(FyberMediationAdapter.e, adError.getMessage());
        MediationAdLoadCallback mediationAdLoadCallback = this.a;
        InneractiveAdSpot inneractiveAdSpot2 = null;
        if (mediationAdLoadCallback == null) {
            vz0.l("adLoadCallback");
            mediationAdLoadCallback = null;
        }
        mediationAdLoadCallback.onFailure(adError);
        InneractiveAdSpot inneractiveAdSpot3 = this.b;
        if (inneractiveAdSpot3 == null) {
            vz0.l("interstitialSpot");
        } else {
            inneractiveAdSpot2 = inneractiveAdSpot3;
        }
        inneractiveAdSpot2.destroy();
    }

    @Override // com.fyber.inneractive.sdk.external.InneractiveAdSpot.RequestListener
    public void onInneractiveSuccessfulAdRequest(InneractiveAdSpot inneractiveAdSpot) {
        InneractiveAdSpot inneractiveAdSpot2 = this.b;
        MediationAdLoadCallback mediationAdLoadCallback = null;
        InneractiveAdSpot inneractiveAdSpot3 = null;
        if (inneractiveAdSpot2 == null) {
            vz0.l("interstitialSpot");
            inneractiveAdSpot2 = null;
        }
        boolean z = inneractiveAdSpot2.getSelectedUnitController() instanceof InneractiveFullscreenUnitController;
        InneractiveAdSpot inneractiveAdSpot4 = this.b;
        if (z) {
            if (inneractiveAdSpot4 == null) {
                vz0.l("interstitialSpot");
                inneractiveAdSpot4 = null;
            }
            InneractiveUnitController selectedUnitController = inneractiveAdSpot4.getSelectedUnitController();
            selectedUnitController.getClass();
            ((InneractiveFullscreenUnitController) selectedUnitController).setEventsListener(this);
            MediationAdLoadCallback mediationAdLoadCallback2 = this.a;
            if (mediationAdLoadCallback2 == null) {
                vz0.l("adLoadCallback");
            } else {
                mediationAdLoadCallback = mediationAdLoadCallback2;
            }
            this.c = (MediationInterstitialAdCallback) mediationAdLoadCallback.onSuccess(this);
            return;
        }
        String name = InneractiveUnitController.class.getName();
        if (inneractiveAdSpot4 == null) {
            vz0.l("interstitialSpot");
            inneractiveAdSpot4 = null;
        }
        AdError adError = new AdError(105, String.format("Unexpected controller type. Expected: %s. Actual: %s", name, inneractiveAdSpot4.getSelectedUnitController().getClass().getName()), DTExchangeErrorCodes.ERROR_DOMAIN);
        Log.w(FyberMediationAdapter.e, adError.getMessage());
        MediationAdLoadCallback mediationAdLoadCallback3 = this.a;
        if (mediationAdLoadCallback3 == null) {
            vz0.l("adLoadCallback");
            mediationAdLoadCallback3 = null;
        }
        mediationAdLoadCallback3.onFailure(adError);
        InneractiveAdSpot inneractiveAdSpot5 = this.b;
        if (inneractiveAdSpot5 == null) {
            vz0.l("interstitialSpot");
        } else {
            inneractiveAdSpot3 = inneractiveAdSpot5;
        }
        inneractiveAdSpot3.destroy();
    }

    @Override // com.google.android.gms.ads.mediation.MediationInterstitialAd
    public void showAd(Context context) {
        context.getClass();
        InneractiveAdSpot inneractiveAdSpot = this.b;
        InneractiveAdSpot inneractiveAdSpot2 = null;
        if (inneractiveAdSpot == null) {
            vz0.l("interstitialSpot");
            inneractiveAdSpot = null;
        }
        if (!(inneractiveAdSpot.getSelectedUnitController() instanceof InneractiveFullscreenUnitController)) {
            Log.w(FyberMediationAdapter.e, "showInterstitial called, but wrong spot has been used (should not happen).");
            AdError adError = new AdError(105, "showInterstitial called, but wrong spot has been used (should not happen).", DTExchangeErrorCodes.ERROR_DOMAIN);
            MediationInterstitialAdCallback mediationInterstitialAdCallback = this.c;
            if (mediationInterstitialAdCallback != null) {
                mediationInterstitialAdCallback.onAdFailedToShow(adError);
            }
            InneractiveAdSpot inneractiveAdSpot3 = this.b;
            if (inneractiveAdSpot3 == null) {
                vz0.l("interstitialSpot");
            } else {
                inneractiveAdSpot2 = inneractiveAdSpot3;
            }
            inneractiveAdSpot2.destroy();
            return;
        }
        InneractiveAdSpot inneractiveAdSpot4 = this.b;
        if (inneractiveAdSpot4 == null) {
            vz0.l("interstitialSpot");
            inneractiveAdSpot4 = null;
        }
        InneractiveUnitController selectedUnitController = inneractiveAdSpot4.getSelectedUnitController();
        selectedUnitController.getClass();
        InneractiveFullscreenUnitController inneractiveFullscreenUnitController = (InneractiveFullscreenUnitController) selectedUnitController;
        InneractiveAdSpot inneractiveAdSpot5 = this.b;
        if (inneractiveAdSpot5 == null) {
            vz0.l("interstitialSpot");
            inneractiveAdSpot5 = null;
        }
        if (inneractiveAdSpot5.isReady()) {
            inneractiveFullscreenUnitController.show((Activity) context);
            return;
        }
        Log.w(FyberMediationAdapter.e, "showInterstitial called, but the ad is not ready.");
        AdError adError2 = new AdError(106, "showInterstitial called, but the ad is not ready.", DTExchangeErrorCodes.ERROR_DOMAIN);
        MediationInterstitialAdCallback mediationInterstitialAdCallback2 = this.c;
        if (mediationInterstitialAdCallback2 != null) {
            mediationInterstitialAdCallback2.onAdFailedToShow(adError2);
        }
        InneractiveAdSpot inneractiveAdSpot6 = this.b;
        if (inneractiveAdSpot6 == null) {
            vz0.l("interstitialSpot");
        } else {
            inneractiveAdSpot2 = inneractiveAdSpot6;
        }
        inneractiveAdSpot2.destroy();
    }

    @Override // com.fyber.inneractive.sdk.external.InneractiveFullscreenAdEventsListener, com.fyber.inneractive.sdk.external.InneractiveUnitController.EventsListener
    public void onAdWillCloseInternalBrowser(InneractiveAdSpot inneractiveAdSpot) {
    }
}
