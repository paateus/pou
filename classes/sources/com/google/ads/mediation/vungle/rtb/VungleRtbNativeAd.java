package com.google.ads.mediation.vungle.rtb;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.os.Bundle;
import android.text.TextUtils;
import android.util.Log;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import com.google.ads.mediation.vungle.VungleConstants;
import com.google.ads.mediation.vungle.VungleFactory;
import com.google.ads.mediation.vungle.VungleInitializer;
import com.google.ads.mediation.vungle.VungleMediationAdapter;
import com.google.android.gms.ads.AdError;
import com.google.android.gms.ads.VideoOptions;
import com.google.android.gms.ads.formats.NativeAd;
import com.google.android.gms.ads.mediation.MediationAdLoadCallback;
import com.google.android.gms.ads.mediation.MediationNativeAdCallback;
import com.google.android.gms.ads.mediation.MediationNativeAdConfiguration;
import com.google.android.gms.ads.mediation.UnifiedNativeAdMapper;
import com.google.android.gms.ads.nativead.NativeAdOptions;
import com.vungle.ads.BaseAd;
import com.vungle.ads.NativeAd;
import com.vungle.ads.NativeAdListener;
import com.vungle.ads.VungleError;
import com.vungle.ads.internal.ui.view.MediaView;
import com.vungle.ads.nativead.NativeVideoListener;
import java.util.ArrayList;
import java.util.Map;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public class VungleRtbNativeAd extends UnifiedNativeAdMapper implements NativeAdListener {
    public final MediationAdLoadCallback t;
    public MediationNativeAdCallback u;
    public NativeAd v;
    public MediaView w;
    public String x;
    public final VungleFactory y;

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    public static class VungleNativeMappedImage extends NativeAd.Image {
        public Uri a;

        public VungleNativeMappedImage(Uri uri) {
            this.a = uri;
        }

        @Override // com.google.android.gms.ads.formats.NativeAd.Image
        public Drawable getDrawable() {
            return null;
        }

        @Override // com.google.android.gms.ads.formats.NativeAd.Image
        public double getScale() {
            return 1.0d;
        }

        @Override // com.google.android.gms.ads.formats.NativeAd.Image
        public Uri getUri() {
            return this.a;
        }
    }

    public VungleRtbNativeAd(MediationAdLoadCallback<UnifiedNativeAdMapper, MediationNativeAdCallback> mediationAdLoadCallback, VungleFactory vungleFactory) {
        this.t = mediationAdLoadCallback;
        this.y = vungleFactory;
    }

    public final void h() {
        setHeadline(this.v.getAdTitle());
        setBody(this.v.getAdBodyText());
        setCallToAction(this.v.getAdCallToActionText());
        Double adStarRating = this.v.getAdStarRating();
        if (adStarRating != null) {
            setStarRating(adStarRating);
        }
        setAdvertiser(this.v.getAdSponsoredText());
        setHasVideoContent(this.v.hasVideoContent());
        setMediaView(this.w);
        this.w.setNativeVideoListener(new NativeVideoListener() { // from class: com.google.ads.mediation.vungle.rtb.VungleRtbNativeAd.2
            public void onVideoEnd() {
                VungleRtbNativeAd.this.u.onVideoComplete();
            }

            public void onVideoMute() {
                VungleRtbNativeAd.this.u.onVideoMute();
            }

            public void onVideoPause() {
                VungleRtbNativeAd.this.u.onVideoPause();
            }

            public void onVideoPlay() {
                VungleRtbNativeAd.this.u.onVideoPlay();
            }

            public void onVideoUnmute() {
                VungleRtbNativeAd.this.u.onVideoUnmute();
            }
        });
        String appIcon = this.v.getAppIcon();
        if (!TextUtils.isEmpty(appIcon) && appIcon.startsWith("file://")) {
            setIcon(new VungleNativeMappedImage(Uri.parse(appIcon)));
        }
        setMediaContentAspectRatio(this.v.getMediaAspectRatio());
        if (VungleMediationAdapter.runtimeGmaSdkListensToAdapterReportedImpressions()) {
            setOverrideImpressionRecording(true);
        }
        setOverrideClickHandling(true);
    }

    public void onAdClicked(BaseAd baseAd) {
        MediationNativeAdCallback mediationNativeAdCallback = this.u;
        if (mediationNativeAdCallback != null) {
            mediationNativeAdCallback.reportAdClicked();
            this.u.onAdOpened();
        }
    }

    public void onAdFailedToLoad(BaseAd baseAd, VungleError vungleError) {
        this.t.onFailure(VungleMediationAdapter.getAdError(vungleError));
    }

    public void onAdFailedToPlay(BaseAd baseAd, VungleError vungleError) {
        Log.w(VungleMediationAdapter.TAG, VungleMediationAdapter.getAdError(vungleError).toString());
    }

    public void onAdImpression(BaseAd baseAd) {
        MediationNativeAdCallback mediationNativeAdCallback = this.u;
        if (mediationNativeAdCallback != null) {
            mediationNativeAdCallback.reportAdImpression();
        }
    }

    public void onAdLeftApplication(BaseAd baseAd) {
        MediationNativeAdCallback mediationNativeAdCallback = this.u;
        if (mediationNativeAdCallback != null) {
            mediationNativeAdCallback.onAdLeftApplication();
        }
    }

    public void onAdLoaded(BaseAd baseAd) {
        h();
        this.u = (MediationNativeAdCallback) this.t.onSuccess(this);
    }

    public void render(MediationNativeAdConfiguration mediationNativeAdConfiguration) {
        int i;
        final int i2;
        Bundle serverParameters = mediationNativeAdConfiguration.getServerParameters();
        NativeAdOptions nativeAdOptions = mediationNativeAdConfiguration.getNativeAdOptions();
        final VideoOptions videoOptions = nativeAdOptions.getVideoOptions();
        final Context context = mediationNativeAdConfiguration.getContext();
        String string = serverParameters.getString(VungleConstants.KEY_APP_ID);
        if (TextUtils.isEmpty(string)) {
            AdError adError = new AdError(101, "Failed to load bidding native ad from Liftoff Monetize. Missing or invalid app ID configured for this ad source instance in the AdMob or Ad Manager UI.", VungleMediationAdapter.ERROR_DOMAIN);
            Log.d(VungleMediationAdapter.TAG, adError.toString());
            this.t.onFailure(adError);
            return;
        }
        final String string2 = serverParameters.getString(VungleConstants.KEY_PLACEMENT_ID);
        if (TextUtils.isEmpty(string2)) {
            AdError adError2 = new AdError(101, "Failed to load bidding native ad from Liftoff Monetize. Missing or Invalid placement ID configured for this ad source instance in the AdMob or Ad Manager UI.", VungleMediationAdapter.ERROR_DOMAIN);
            Log.d(VungleMediationAdapter.TAG, adError2.toString());
            this.t.onFailure(adError2);
            return;
        }
        this.x = mediationNativeAdConfiguration.getBidResponse();
        int adChoicesPlacement = nativeAdOptions.getAdChoicesPlacement();
        if (adChoicesPlacement != 0) {
            i = 3;
            if (adChoicesPlacement != 2) {
                if (adChoicesPlacement != 3) {
                    i = 1;
                } else {
                    i2 = 2;
                }
            }
            final String watermark = mediationNativeAdConfiguration.getWatermark();
            VungleInitializer.getInstance().initialize(string, context, new VungleInitializer.VungleInitializationListener() { // from class: com.google.ads.mediation.vungle.rtb.VungleRtbNativeAd.1
                @Override // com.google.ads.mediation.vungle.VungleInitializer.VungleInitializationListener
                public void onInitializeError(AdError adError3) {
                    Log.d(VungleMediationAdapter.TAG, adError3.toString());
                    VungleRtbNativeAd.this.t.onFailure(adError3);
                }

                @Override // com.google.ads.mediation.vungle.VungleInitializer.VungleInitializationListener
                public void onInitializeSuccess() {
                    VungleRtbNativeAd vungleRtbNativeAd = VungleRtbNativeAd.this;
                    vungleRtbNativeAd.v = vungleRtbNativeAd.y.createNativeAd(context, string2);
                    VungleRtbNativeAd.this.v.setAdOptionsPosition(i2);
                    VungleRtbNativeAd.this.v.setAdListener(VungleRtbNativeAd.this);
                    VungleRtbNativeAd.this.v.setAdapterAdFormat("VungleRtbNativeAd");
                    if (videoOptions != null) {
                        VungleRtbNativeAd.this.v.getVideoOptions().setStartMuted(Boolean.valueOf(videoOptions.getStartMuted()));
                    }
                    VungleRtbNativeAd.this.w = new MediaView(context);
                    if (!TextUtils.isEmpty(watermark)) {
                        VungleRtbNativeAd.this.v.getAdConfig().setWatermark(watermark);
                    }
                    VungleRtbNativeAd.this.v.load(VungleRtbNativeAd.this.x);
                }
            });
        }
        i = 0;
        i2 = i;
        final String watermark2 = mediationNativeAdConfiguration.getWatermark();
        VungleInitializer.getInstance().initialize(string, context, new VungleInitializer.VungleInitializationListener() { // from class: com.google.ads.mediation.vungle.rtb.VungleRtbNativeAd.1
            @Override // com.google.ads.mediation.vungle.VungleInitializer.VungleInitializationListener
            public void onInitializeError(AdError adError3) {
                Log.d(VungleMediationAdapter.TAG, adError3.toString());
                VungleRtbNativeAd.this.t.onFailure(adError3);
            }

            @Override // com.google.ads.mediation.vungle.VungleInitializer.VungleInitializationListener
            public void onInitializeSuccess() {
                VungleRtbNativeAd vungleRtbNativeAd = VungleRtbNativeAd.this;
                vungleRtbNativeAd.v = vungleRtbNativeAd.y.createNativeAd(context, string2);
                VungleRtbNativeAd.this.v.setAdOptionsPosition(i2);
                VungleRtbNativeAd.this.v.setAdListener(VungleRtbNativeAd.this);
                VungleRtbNativeAd.this.v.setAdapterAdFormat("VungleRtbNativeAd");
                if (videoOptions != null) {
                    VungleRtbNativeAd.this.v.getVideoOptions().setStartMuted(Boolean.valueOf(videoOptions.getStartMuted()));
                }
                VungleRtbNativeAd.this.w = new MediaView(context);
                if (!TextUtils.isEmpty(watermark2)) {
                    VungleRtbNativeAd.this.v.getAdConfig().setWatermark(watermark2);
                }
                VungleRtbNativeAd.this.v.load(VungleRtbNativeAd.this.x);
            }
        });
    }

    @Override // com.google.android.gms.ads.mediation.UnifiedNativeAdMapper
    public void trackViews(View view, Map<String, View> map, Map<String, View> map2) {
        super.trackViews(view, map, map2);
        String str = VungleMediationAdapter.TAG;
        Log.d(str, "trackViews()");
        if (view instanceof ViewGroup) {
            ViewGroup viewGroup = (ViewGroup) view;
            if (this.v == null) {
                return;
            }
            View childAt = viewGroup.getChildAt(viewGroup.getChildCount() - 1);
            if (!(childAt instanceof FrameLayout)) {
                Log.d(str, "Vungle requires a FrameLayout to render the native ad.");
                return;
            }
            ArrayList arrayList = new ArrayList();
            ImageView imageView = null;
            KeyEvent.Callback callback = null;
            for (Map.Entry<String, View> entry : map.entrySet()) {
                arrayList.add(entry.getValue());
                if (entry.getKey().equals("3003")) {
                    callback = (View) entry.getValue();
                } else if (entry.getKey().equals("3010")) {
                    arrayList.add(this.w);
                }
            }
            if (callback instanceof ImageView) {
                imageView = (ImageView) callback;
            } else {
                Log.d(VungleMediationAdapter.TAG, "The view to display a Vungle native icon image is not a type of ImageView, so it can't be registered for click events.");
            }
            this.v.registerViewForInteraction((FrameLayout) childAt, this.w, imageView, arrayList);
        }
    }

    @Override // com.google.android.gms.ads.mediation.UnifiedNativeAdMapper
    public void untrackView(View view) {
        super.untrackView(view);
        Log.d(VungleMediationAdapter.TAG, "untrackView()");
        com.vungle.ads.NativeAd nativeAd = this.v;
        if (nativeAd == null) {
            return;
        }
        nativeAd.unregisterView();
    }

    public void onAdEnd(BaseAd baseAd) {
    }

    public void onAdStart(BaseAd baseAd) {
    }
}
