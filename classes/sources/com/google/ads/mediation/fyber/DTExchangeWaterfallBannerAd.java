package com.google.ads.mediation.fyber;

import android.content.Context;
import android.os.Bundle;
import android.text.TextUtils;
import android.util.Log;
import android.view.View;
import android.view.ViewGroup;
import android.widget.RelativeLayout;
import com.fyber.inneractive.sdk.external.InneractiveAdManager;
import com.fyber.inneractive.sdk.external.InneractiveAdRequest;
import com.fyber.inneractive.sdk.external.InneractiveAdSpot;
import com.fyber.inneractive.sdk.external.InneractiveAdSpotManager;
import com.fyber.inneractive.sdk.external.InneractiveAdViewEventsListener;
import com.fyber.inneractive.sdk.external.InneractiveAdViewUnitController;
import com.fyber.inneractive.sdk.external.InneractiveErrorCode;
import com.fyber.inneractive.sdk.external.InneractiveUnitController;
import com.fyber.inneractive.sdk.external.OnFyberMarketplaceInitializedListener;
import com.google.android.gms.ads.AdError;
import com.google.android.gms.ads.AdSize;
import com.google.android.gms.ads.MediationUtils;
import com.google.android.gms.ads.MobileAds;
import com.google.android.gms.ads.mediation.MediationAdLoadCallback;
import com.google.android.gms.ads.mediation.MediationBannerAd;
import com.google.android.gms.ads.mediation.MediationBannerAdCallback;
import com.google.android.gms.ads.mediation.MediationBannerAdConfiguration;
import java.util.ArrayList;
import java.util.Arrays;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class DTExchangeWaterfallBannerAd implements MediationBannerAd, InneractiveAdSpot.RequestListener, InneractiveAdViewEventsListener {
    public static final Companion Companion = new Companion(null);
    public static final String f = g12.b(DTExchangeWaterfallBannerAd.class).c();
    public final MediationAdLoadCallback a;
    public MediationBannerAdCallback b;
    public AdSize c;
    public InneractiveAdSpot d;
    public ViewGroup e;

    public DTExchangeWaterfallBannerAd(MediationAdLoadCallback<MediationBannerAd, MediationBannerAdCallback> mediationAdLoadCallback) {
        mediationAdLoadCallback.getClass();
        this.a = mediationAdLoadCallback;
    }

    @Override // com.google.android.gms.ads.mediation.MediationBannerAd
    public View getView() {
        ViewGroup viewGroup = this.e;
        if (viewGroup != null) {
            return viewGroup;
        }
        vz0.l("bannerWrapperView");
        return null;
    }

    public final void loadAd(final MediationBannerAdConfiguration mediationBannerAdConfiguration) {
        mediationBannerAdConfiguration.getClass();
        Bundle serverParameters = mediationBannerAdConfiguration.getServerParameters();
        serverParameters.getClass();
        String string = serverParameters.getString("applicationId");
        if (TextUtils.isEmpty(string)) {
            AdError adError = new AdError(101, "App ID is null or empty.", DTExchangeErrorCodes.ERROR_DOMAIN);
            Log.w(f, adError.toString());
            this.a.onFailure(adError);
            return;
        }
        final String string2 = serverParameters.getString("spotId");
        if (TextUtils.isEmpty(string2)) {
            AdError adError2 = new AdError(101, "Cannot render banner ad. Please define a valid spot id on the AdMob UI.", DTExchangeErrorCodes.ERROR_DOMAIN);
            Log.w(f, adError2.toString());
            this.a.onFailure(adError2);
        } else {
            InneractiveAdManager.setMediationName(FyberMediationAdapter.f);
            InneractiveAdManager.setMediationVersion(MobileAds.getVersion().toString());
            InneractiveAdManager.initialize(mediationBannerAdConfiguration.getContext(), string, new OnFyberMarketplaceInitializedListener() { // from class: com.google.ads.mediation.fyber.DTExchangeWaterfallBannerAd.loadAd.1
                @Override // com.fyber.inneractive.sdk.external.OnFyberMarketplaceInitializedListener
                public void onFyberMarketplaceInitialized(OnFyberMarketplaceInitializedListener.FyberInitStatus fyberInitStatus) {
                    fyberInitStatus.getClass();
                    if (fyberInitStatus != OnFyberMarketplaceInitializedListener.FyberInitStatus.SUCCESSFULLY) {
                        AdError adError3 = DTExchangeErrorCodes.getAdError(fyberInitStatus);
                        Log.w(DTExchangeWaterfallBannerAd.f, adError3.toString());
                        DTExchangeWaterfallBannerAd.this.a.onFailure(adError3);
                        return;
                    }
                    DTExchangeWaterfallBannerAd dTExchangeWaterfallBannerAd = DTExchangeWaterfallBannerAd.this;
                    InneractiveAdSpot inneractiveAdSpotCreateSpot = InneractiveAdSpotManager.get().createSpot();
                    inneractiveAdSpotCreateSpot.getClass();
                    dTExchangeWaterfallBannerAd.d = inneractiveAdSpotCreateSpot;
                    InneractiveAdViewUnitController inneractiveAdViewUnitController = new InneractiveAdViewUnitController();
                    InneractiveAdSpot inneractiveAdSpot = DTExchangeWaterfallBannerAd.this.d;
                    InneractiveAdSpot inneractiveAdSpot2 = null;
                    if (inneractiveAdSpot == null) {
                        vz0.l("bannerSpot");
                        inneractiveAdSpot = null;
                    }
                    inneractiveAdSpot.addUnitController(inneractiveAdViewUnitController);
                    DTExchangeWaterfallBannerAd.this.e = new RelativeLayout(mediationBannerAdConfiguration.getContext());
                    DTExchangeWaterfallBannerAd dTExchangeWaterfallBannerAd2 = DTExchangeWaterfallBannerAd.this;
                    InneractiveAdSpot inneractiveAdSpot3 = dTExchangeWaterfallBannerAd2.d;
                    if (inneractiveAdSpot3 == null) {
                        vz0.l("bannerSpot");
                        inneractiveAdSpot3 = null;
                    }
                    inneractiveAdSpot3.setRequestListener(dTExchangeWaterfallBannerAd2);
                    DTExchangeWaterfallBannerAd dTExchangeWaterfallBannerAd3 = DTExchangeWaterfallBannerAd.this;
                    AdSize adSize = mediationBannerAdConfiguration.getAdSize();
                    adSize.getClass();
                    dTExchangeWaterfallBannerAd3.c = adSize;
                    FyberAdapterUtils.c(mediationBannerAdConfiguration.getMediationExtras());
                    InneractiveAdRequest inneractiveAdRequest = new InneractiveAdRequest(string2);
                    InneractiveAdSpot inneractiveAdSpot4 = DTExchangeWaterfallBannerAd.this.d;
                    if (inneractiveAdSpot4 == null) {
                        vz0.l("bannerSpot");
                    } else {
                        inneractiveAdSpot2 = inneractiveAdSpot4;
                    }
                    inneractiveAdSpot2.requestAd(inneractiveAdRequest);
                }
            });
        }
    }

    @Override // com.fyber.inneractive.sdk.external.InneractiveAdViewEventsListener, com.fyber.inneractive.sdk.external.InneractiveUnitController.EventsListener
    public void onAdClicked(InneractiveAdSpot inneractiveAdSpot) {
        MediationBannerAdCallback mediationBannerAdCallback = this.b;
        if (mediationBannerAdCallback != null) {
            mediationBannerAdCallback.reportAdClicked();
        }
        MediationBannerAdCallback mediationBannerAdCallback2 = this.b;
        if (mediationBannerAdCallback2 != null) {
            mediationBannerAdCallback2.onAdOpened();
        }
    }

    @Override // com.fyber.inneractive.sdk.external.InneractiveAdViewEventsListener, com.fyber.inneractive.sdk.external.InneractiveUnitController.EventsListener
    public void onAdEnteredErrorState(InneractiveAdSpot inneractiveAdSpot, InneractiveUnitController.AdDisplayError adDisplayError) {
        InneractiveAdSpot inneractiveAdSpot2 = this.d;
        if (inneractiveAdSpot2 == null) {
            vz0.l("bannerSpot");
            inneractiveAdSpot2 = null;
        }
        inneractiveAdSpot2.destroy();
    }

    @Override // com.fyber.inneractive.sdk.external.InneractiveAdViewEventsListener, com.fyber.inneractive.sdk.external.InneractiveUnitController.EventsListener
    public void onAdImpression(InneractiveAdSpot inneractiveAdSpot) {
        MediationBannerAdCallback mediationBannerAdCallback = this.b;
        if (mediationBannerAdCallback != null) {
            mediationBannerAdCallback.reportAdImpression();
        }
    }

    @Override // com.fyber.inneractive.sdk.external.InneractiveAdViewEventsListener, com.fyber.inneractive.sdk.external.InneractiveUnitController.EventsListener
    public void onAdWillCloseInternalBrowser(InneractiveAdSpot inneractiveAdSpot) {
        MediationBannerAdCallback mediationBannerAdCallback = this.b;
        if (mediationBannerAdCallback != null) {
            mediationBannerAdCallback.onAdClosed();
        }
    }

    @Override // com.fyber.inneractive.sdk.external.InneractiveAdViewEventsListener, com.fyber.inneractive.sdk.external.InneractiveUnitController.EventsListener
    public void onAdWillOpenExternalApp(InneractiveAdSpot inneractiveAdSpot) {
        MediationBannerAdCallback mediationBannerAdCallback = this.b;
        if (mediationBannerAdCallback != null) {
            mediationBannerAdCallback.onAdLeftApplication();
        }
    }

    @Override // com.fyber.inneractive.sdk.external.InneractiveAdSpot.RequestListener
    public void onInneractiveFailedAdRequest(InneractiveAdSpot inneractiveAdSpot, InneractiveErrorCode inneractiveErrorCode) {
        inneractiveErrorCode.getClass();
        AdError adError = DTExchangeErrorCodes.getAdError(inneractiveErrorCode);
        Log.w(f, adError.toString());
        this.a.onFailure(adError);
        InneractiveAdSpot inneractiveAdSpot2 = this.d;
        if (inneractiveAdSpot2 == null) {
            vz0.l("bannerSpot");
            inneractiveAdSpot2 = null;
        }
        inneractiveAdSpot2.destroy();
    }

    @Override // com.fyber.inneractive.sdk.external.InneractiveAdSpot.RequestListener
    public void onInneractiveSuccessfulAdRequest(InneractiveAdSpot inneractiveAdSpot) {
        InneractiveAdSpot inneractiveAdSpot2 = this.d;
        InneractiveAdSpot inneractiveAdSpot3 = null;
        if (inneractiveAdSpot2 == null) {
            vz0.l("bannerSpot");
            inneractiveAdSpot2 = null;
        }
        if (!(inneractiveAdSpot2.getSelectedUnitController() instanceof InneractiveAdViewUnitController)) {
            jr2 jr2Var = jr2.a;
            String name = InneractiveAdViewUnitController.class.getName();
            InneractiveAdSpot inneractiveAdSpot4 = this.d;
            if (inneractiveAdSpot4 == null) {
                vz0.l("bannerSpot");
                inneractiveAdSpot4 = null;
            }
            AdError adError = new AdError(105, String.format("Unexpected controller type. Expected: %s. Actual: %s", Arrays.copyOf(new Object[]{name, inneractiveAdSpot4.getSelectedUnitController().getClass().getName()}, 2)), DTExchangeErrorCodes.ERROR_DOMAIN);
            Log.w(f, adError.toString());
            this.a.onFailure(adError);
            InneractiveAdSpot inneractiveAdSpot5 = this.d;
            if (inneractiveAdSpot5 == null) {
                vz0.l("bannerSpot");
            } else {
                inneractiveAdSpot3 = inneractiveAdSpot5;
            }
            inneractiveAdSpot3.destroy();
            return;
        }
        InneractiveAdSpot inneractiveAdSpot6 = this.d;
        if (inneractiveAdSpot6 == null) {
            vz0.l("bannerSpot");
            inneractiveAdSpot6 = null;
        }
        InneractiveUnitController selectedUnitController = inneractiveAdSpot6.getSelectedUnitController();
        selectedUnitController.getClass();
        InneractiveAdViewUnitController inneractiveAdViewUnitController = (InneractiveAdViewUnitController) selectedUnitController;
        inneractiveAdViewUnitController.setEventsListener(this);
        ViewGroup viewGroup = this.e;
        if (viewGroup == null) {
            vz0.l("bannerWrapperView");
            viewGroup = null;
        }
        inneractiveAdViewUnitController.bindView(viewGroup);
        ViewGroup viewGroup2 = this.e;
        if (viewGroup2 == null) {
            vz0.l("bannerWrapperView");
            viewGroup2 = null;
        }
        Context context = viewGroup2.getContext();
        float f2 = context.getResources().getDisplayMetrics().density;
        int iD = dd1.d(inneractiveAdViewUnitController.getAdContentWidth() / f2);
        int iD2 = dd1.d(inneractiveAdViewUnitController.getAdContentHeight() / f2);
        ArrayList arrayList = new ArrayList();
        arrayList.add(new AdSize(iD, iD2));
        AdSize adSize = this.c;
        if (adSize == null) {
            vz0.l("requestedAdSize");
            adSize = null;
        }
        if (MediationUtils.findClosestSize(context, adSize, arrayList) != null) {
            this.b = (MediationBannerAdCallback) this.a.onSuccess(this);
            return;
        }
        AdSize adSize2 = this.c;
        if (adSize2 == null) {
            vz0.l("requestedAdSize");
            adSize2 = null;
        }
        int iD3 = dd1.d(adSize2.getWidthInPixels(context) / f2);
        AdSize adSize3 = this.c;
        if (adSize3 == null) {
            vz0.l("requestedAdSize");
            adSize3 = null;
        }
        int iD4 = dd1.d(adSize3.getHeightInPixels(context) / f2);
        jr2 jr2Var2 = jr2.a;
        AdError adError2 = new AdError(103, String.format("The loaded ad size did not match the requested ad size. Requested ad size: %dx%d. Loaded ad size: %dx%d.", Arrays.copyOf(new Object[]{Integer.valueOf(iD3), Integer.valueOf(iD4), Integer.valueOf(iD), Integer.valueOf(iD2)}, 4)), DTExchangeErrorCodes.ERROR_DOMAIN);
        Log.w(f, adError2.toString());
        this.a.onFailure(adError2);
        InneractiveAdSpot inneractiveAdSpot7 = this.d;
        if (inneractiveAdSpot7 == null) {
            vz0.l("bannerSpot");
        } else {
            inneractiveAdSpot3 = inneractiveAdSpot7;
        }
        inneractiveAdSpot3.destroy();
    }

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    public static final class Companion {
        public /* synthetic */ Companion(d50 d50Var) {
            this();
        }

        private Companion() {
        }
    }

    @Override // com.fyber.inneractive.sdk.external.InneractiveAdViewEventsListener
    public void onAdCollapsed(InneractiveAdSpot inneractiveAdSpot) {
    }

    @Override // com.fyber.inneractive.sdk.external.InneractiveAdViewEventsListener
    public void onAdExpanded(InneractiveAdSpot inneractiveAdSpot) {
    }

    @Override // com.fyber.inneractive.sdk.external.InneractiveAdViewEventsListener
    public void onAdResized(InneractiveAdSpot inneractiveAdSpot) {
    }
}
