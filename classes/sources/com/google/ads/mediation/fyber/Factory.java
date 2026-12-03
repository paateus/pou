package com.google.ads.mediation.fyber;

import com.fyber.inneractive.sdk.external.InneractiveAdSpot;
import com.fyber.inneractive.sdk.external.InneractiveFullscreenUnitController;
import com.fyber.inneractive.sdk.external.NativeAdUnitController;
import com.fyber.inneractive.sdk.external.NativeAdVideoContentController;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public interface Factory {
    InneractiveFullscreenUnitController createInneractiveFullscreenUnitController();

    NativeAdUnitController createNativeAdUnitController();

    NativeAdVideoContentController createNativeAdVideoContentController();

    InneractiveAdSpot createRewardedAdSpot();
}
