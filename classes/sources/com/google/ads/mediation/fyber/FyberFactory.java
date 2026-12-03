package com.google.ads.mediation.fyber;

import com.fyber.inneractive.sdk.external.InneractiveAdSpot;
import com.fyber.inneractive.sdk.external.InneractiveAdSpotManager;
import com.fyber.inneractive.sdk.external.InneractiveFullscreenUnitController;
import com.fyber.inneractive.sdk.external.NativeAdUnitController;
import com.fyber.inneractive.sdk.external.NativeAdVideoContentController;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class FyberFactory {
    public static final FyberFactory INSTANCE = new FyberFactory();
    public static Factory a = new Factory() { // from class: com.google.ads.mediation.fyber.FyberFactory$delegate$1
        @Override // com.google.ads.mediation.fyber.Factory
        public InneractiveFullscreenUnitController createInneractiveFullscreenUnitController() {
            return new InneractiveFullscreenUnitController();
        }

        @Override // com.google.ads.mediation.fyber.Factory
        public NativeAdUnitController createNativeAdUnitController() {
            return new NativeAdUnitController();
        }

        @Override // com.google.ads.mediation.fyber.Factory
        public NativeAdVideoContentController createNativeAdVideoContentController() {
            return new NativeAdVideoContentController();
        }

        @Override // com.google.ads.mediation.fyber.Factory
        public InneractiveAdSpot createRewardedAdSpot() {
            InneractiveAdSpot inneractiveAdSpotCreateSpot = InneractiveAdSpotManager.get().createSpot();
            inneractiveAdSpotCreateSpot.getClass();
            return inneractiveAdSpotCreateSpot;
        }
    };

    private FyberFactory() {
    }

    public static final InneractiveFullscreenUnitController createInneractiveFullscreenUnitController() {
        return a.createInneractiveFullscreenUnitController();
    }

    public static final NativeAdUnitController createNativeAdUnitController() {
        return a.createNativeAdUnitController();
    }

    public static final NativeAdVideoContentController createNativeAdVideoContentController() {
        return a.createNativeAdVideoContentController();
    }

    public static final InneractiveAdSpot createRewardedAdSpot() {
        return a.createRewardedAdSpot();
    }

    public final Factory getDelegate$dtexchange_release() {
        return a;
    }

    public final void setDelegate$dtexchange_release(Factory factory) {
        factory.getClass();
        a = factory;
    }
}
