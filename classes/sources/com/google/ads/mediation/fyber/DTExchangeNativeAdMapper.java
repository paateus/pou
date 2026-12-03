package com.google.ads.mediation.fyber;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.util.Log;
import android.view.View;
import android.view.ViewGroup;
import com.fyber.inneractive.sdk.external.InneractiveAdManager;
import com.fyber.inneractive.sdk.external.InneractiveAdSpot;
import com.fyber.inneractive.sdk.external.InneractiveAdSpotManager;
import com.fyber.inneractive.sdk.external.InneractiveErrorCode;
import com.fyber.inneractive.sdk.external.MediaView;
import com.fyber.inneractive.sdk.external.NativeAdContent;
import com.fyber.inneractive.sdk.external.NativeAdEventsListener;
import com.fyber.inneractive.sdk.external.NativeAdUnitController;
import com.fyber.inneractive.sdk.external.NativeAdVideoContentController;
import com.fyber.inneractive.sdk.external.VideoContentListener;
import com.google.android.gms.ads.MobileAds;
import com.google.android.gms.ads.mediation.MediationAdLoadCallback;
import com.google.android.gms.ads.mediation.MediationNativeAdCallback;
import com.google.android.gms.ads.mediation.MediationNativeAdConfiguration;
import com.google.android.gms.ads.mediation.NativeAdMapper;
import com.google.android.gms.ads.nativead.NativeAd;
import java.util.Map;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class DTExchangeNativeAdMapper extends NativeAdMapper {
    public static final Companion x = new Companion(null);
    public final MediationAdLoadCallback t;
    public MediationNativeAdCallback u;
    public InneractiveAdSpot v;
    public NativeAdContent w;

    public DTExchangeNativeAdMapper(MediationAdLoadCallback<NativeAdMapper, MediationNativeAdCallback> mediationAdLoadCallback) {
        mediationAdLoadCallback.getClass();
        this.t = mediationAdLoadCallback;
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue
    java.lang.NullPointerException: Cannot invoke "java.util.List.iterator()" because the return value of "jadx.core.dex.visitors.regions.SwitchOverStringVisitor$SwitchData.getNewCases()" is null
    	at jadx.core.dex.visitors.regions.SwitchOverStringVisitor.restoreSwitchOverString(SwitchOverStringVisitor.java:109)
    	at jadx.core.dex.visitors.regions.SwitchOverStringVisitor.visitRegion(SwitchOverStringVisitor.java:66)
    	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseIterativeStepInternal(DepthRegionTraversal.java:77)
    	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseIterativeStepInternal(DepthRegionTraversal.java:82)
     */
    public final String a(String str) {
        int iHashCode = str.hashCode();
        if (iHashCode == 1567014) {
            return !str.equals("3009") ? NativeAdContent.ViewTag.OTHER : NativeAdContent.ViewTag.RATING;
        }
        switch (iHashCode) {
            case 1567006:
                return !str.equals("3001") ? NativeAdContent.ViewTag.OTHER : NativeAdContent.ViewTag.AD_TITLE;
            case 1567007:
                return !str.equals("3002") ? NativeAdContent.ViewTag.OTHER : NativeAdContent.ViewTag.CTA;
            case 1567008:
                return !str.equals("3003") ? NativeAdContent.ViewTag.OTHER : NativeAdContent.ViewTag.AD_ICON;
            case 1567009:
                return !str.equals("3004") ? NativeAdContent.ViewTag.OTHER : NativeAdContent.ViewTag.AD_DESCRIPTION;
            default:
                return NativeAdContent.ViewTag.OTHER;
        }
    }

    public final void b(Context context, NativeAdContent nativeAdContent) {
        nativeAdContent.bindMediaView(new MediaView(context));
        this.w = nativeAdContent;
        String adTitle = nativeAdContent.getAdTitle();
        if (adTitle != null) {
            setHeadline(adTitle);
        }
        String adDescription = nativeAdContent.getAdDescription();
        if (adDescription != null) {
            setBody(adDescription);
        }
        Uri appIcon = nativeAdContent.getAppIcon();
        if (appIcon != null) {
            setIcon(new NativeMappedImage(appIcon));
        }
        String adCallToAction = nativeAdContent.getAdCallToAction();
        if (adCallToAction != null) {
            setCallToAction(adCallToAction);
        }
        MediaView mediaView = nativeAdContent.getMediaView();
        if (mediaView != null) {
            setMediaView(mediaView);
        }
        if (nativeAdContent.getRating() != null) {
            setStarRating(Double.valueOf(r3.floatValue()));
        }
        Float mediaAspectRatio = nativeAdContent.getMediaAspectRatio();
        if (mediaAspectRatio != null) {
            setMediaContentAspectRatio(mediaAspectRatio.floatValue());
        }
        setOverrideClickHandling(true);
        setOverrideImpressionRecording(true);
    }

    public final void c(String str, InneractiveErrorCode inneractiveErrorCode) {
        Log.e("DTExchangeNativeAdMapper", str);
        MediationAdLoadCallback mediationAdLoadCallback = this.t;
        if (inneractiveErrorCode == null) {
            inneractiveErrorCode = InneractiveErrorCode.SDK_INTERNAL_ERROR;
        }
        mediationAdLoadCallback.onFailure(DTExchangeErrorCodes.getAdError(inneractiveErrorCode));
        InneractiveAdSpot inneractiveAdSpot = this.v;
        if (inneractiveAdSpot != null) {
            inneractiveAdSpot.destroy();
        }
        this.v = null;
    }

    @Override // com.google.android.gms.ads.mediation.NativeAdMapper
    public void destroy() {
        super.destroy();
        InneractiveAdSpot inneractiveAdSpot = this.v;
        if (inneractiveAdSpot != null) {
            inneractiveAdSpot.destroy();
        }
        this.v = null;
        NativeAdContent nativeAdContent = this.w;
        if (nativeAdContent != null) {
            nativeAdContent.destroy();
        }
        this.w = null;
        this.u = null;
    }

    public final void loadAd(final MediationNativeAdConfiguration mediationNativeAdConfiguration) {
        mediationNativeAdConfiguration.getClass();
        InneractiveAdManager.setMediationName(FyberMediationAdapter.f);
        InneractiveAdManager.setMediationVersion(MobileAds.getVersion().toString());
        String bidResponse = mediationNativeAdConfiguration.getBidResponse();
        bidResponse.getClass();
        String watermark = mediationNativeAdConfiguration.getWatermark();
        watermark.getClass();
        InneractiveAdSpot inneractiveAdSpotCreateSpot = InneractiveAdSpotManager.get().createSpot();
        NativeAdUnitController nativeAdUnitControllerCreateNativeAdUnitController = FyberFactory.createNativeAdUnitController();
        NativeAdVideoContentController nativeAdVideoContentControllerCreateNativeAdVideoContentController = FyberFactory.createNativeAdVideoContentController();
        nativeAdVideoContentControllerCreateNativeAdVideoContentController.setEventsListener(new VideoContentListener() { // from class: com.google.ads.mediation.fyber.DTExchangeNativeAdMapper$loadAd$1$1
            @Override // com.fyber.inneractive.sdk.external.VideoContentListener
            public void onCompleted() {
                MediationNativeAdCallback mediationNativeAdCallback = this.a.u;
                if (mediationNativeAdCallback != null) {
                    mediationNativeAdCallback.onVideoComplete();
                }
            }

            @Override // com.fyber.inneractive.sdk.external.VideoContentListener
            public void onPlayerError() {
            }

            @Override // com.fyber.inneractive.sdk.external.VideoContentListener
            public void onProgress(int i, int i2) {
            }
        });
        nativeAdUnitControllerCreateNativeAdUnitController.addContentController(nativeAdVideoContentControllerCreateNativeAdVideoContentController);
        nativeAdUnitControllerCreateNativeAdUnitController.setEventsListener(new NativeAdEventsListener() { // from class: com.google.ads.mediation.fyber.DTExchangeNativeAdMapper$loadAd$1$2
            @Override // com.fyber.inneractive.sdk.external.InneractiveAdViewEventsListener, com.fyber.inneractive.sdk.external.InneractiveUnitController.EventsListener
            public void onAdClicked(InneractiveAdSpot inneractiveAdSpot) {
                inneractiveAdSpot.getClass();
                MediationNativeAdCallback mediationNativeAdCallback = this.a.u;
                if (mediationNativeAdCallback != null) {
                    mediationNativeAdCallback.reportAdClicked();
                }
                MediationNativeAdCallback mediationNativeAdCallback2 = this.a.u;
                if (mediationNativeAdCallback2 != null) {
                    mediationNativeAdCallback2.onAdOpened();
                }
            }

            @Override // com.fyber.inneractive.sdk.external.InneractiveAdViewEventsListener, com.fyber.inneractive.sdk.external.InneractiveUnitController.EventsListener
            public void onAdImpression(InneractiveAdSpot inneractiveAdSpot) {
                inneractiveAdSpot.getClass();
                MediationNativeAdCallback mediationNativeAdCallback = this.a.u;
                if (mediationNativeAdCallback != null) {
                    mediationNativeAdCallback.reportAdImpression();
                }
            }

            @Override // com.fyber.inneractive.sdk.external.InneractiveAdViewEventsListener, com.fyber.inneractive.sdk.external.InneractiveUnitController.EventsListener
            public void onAdWillCloseInternalBrowser(InneractiveAdSpot inneractiveAdSpot) {
                inneractiveAdSpot.getClass();
            }

            @Override // com.fyber.inneractive.sdk.external.InneractiveAdViewEventsListener, com.fyber.inneractive.sdk.external.InneractiveUnitController.EventsListener
            public void onAdWillOpenExternalApp(InneractiveAdSpot inneractiveAdSpot) {
                inneractiveAdSpot.getClass();
                MediationNativeAdCallback mediationNativeAdCallback = this.a.u;
                if (mediationNativeAdCallback != null) {
                    mediationNativeAdCallback.onAdLeftApplication();
                }
            }
        });
        inneractiveAdSpotCreateSpot.addUnitController(nativeAdUnitControllerCreateNativeAdUnitController);
        inneractiveAdSpotCreateSpot.setRequestListener(new InneractiveAdSpot.NativeAdRequestListener() { // from class: com.google.ads.mediation.fyber.DTExchangeNativeAdMapper$loadAd$1$3
            @Override // com.fyber.inneractive.sdk.external.InneractiveAdSpot.RequestListener
            public void onInneractiveFailedAdRequest(InneractiveAdSpot inneractiveAdSpot, InneractiveErrorCode inneractiveErrorCode) {
                this.a.c("onInneractiveFailedAdRequest error: " + inneractiveErrorCode, inneractiveErrorCode);
            }

            @Override // com.fyber.inneractive.sdk.external.InneractiveAdSpot.NativeAdRequestListener
            public void onInneractiveSuccessfulNativeAdRequest(InneractiveAdSpot inneractiveAdSpot, NativeAdContent nativeAdContent) {
                DTExchangeNativeAdMapper dTExchangeNativeAdMapper = this.a;
                if (nativeAdContent == null) {
                    dTExchangeNativeAdMapper.c("content is NOT NativeAdContent", InneractiveErrorCode.SDK_INTERNAL_ERROR);
                    return;
                }
                Context context = mediationNativeAdConfiguration.getContext();
                context.getClass();
                dTExchangeNativeAdMapper.b(context, nativeAdContent);
                DTExchangeNativeAdMapper dTExchangeNativeAdMapper2 = this.a;
                dTExchangeNativeAdMapper2.u = (MediationNativeAdCallback) dTExchangeNativeAdMapper2.t.onSuccess(this.a);
            }
        });
        FyberAdapterUtils.c(mediationNativeAdConfiguration.getMediationExtras());
        inneractiveAdSpotCreateSpot.loadAd(bidResponse, watermark);
        this.v = inneractiveAdSpotCreateSpot;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.google.android.gms.ads.mediation.NativeAdMapper
    public void trackViews(View view, Map<String, ? extends View> map, Map<String, ? extends View> map2) {
        view.getClass();
        map.getClass();
        map2.getClass();
        view.setTag(NativeAdContent.ViewTag.ROOT);
        NativeAdContent nativeAdContent = this.w;
        MediaView mediaView = nativeAdContent != null ? nativeAdContent.getMediaView() : null;
        if (mediaView != null) {
            mediaView.setTag(NativeAdContent.ViewTag.MEDIA_VIEW);
        }
        for (Map.Entry<String, ? extends View> entry : map.entrySet()) {
            entry.getValue().setTag(a(entry.getKey()));
        }
        NativeAdContent nativeAdContent2 = this.w;
        if (nativeAdContent2 != 0) {
            nativeAdContent2.registerViewsForInteraction((ViewGroup) view, nativeAdContent2 != 0 ? nativeAdContent2.getMediaView() : null, null, map.values());
        }
    }

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    public static final class Companion {
        public /* synthetic */ Companion(d50 d50Var) {
            this();
        }

        private Companion() {
        }
    }

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    public static final class NativeMappedImage extends NativeAd.Image {
        public final Uri a;

        public NativeMappedImage(Uri uri) {
            uri.getClass();
            this.a = uri;
        }

        @Override // com.google.android.gms.ads.nativead.NativeAd.Image
        public /* bridge */ /* synthetic */ Drawable getDrawable() {
            return (Drawable) m6getDrawable();
        }

        @Override // com.google.android.gms.ads.nativead.NativeAd.Image
        public double getScale() {
            return 1.0d;
        }

        @Override // com.google.android.gms.ads.nativead.NativeAd.Image
        public Uri getUri() {
            return this.a;
        }

        /* renamed from: getDrawable, reason: collision with other method in class */
        public Void m6getDrawable() {
            return null;
        }
    }
}
