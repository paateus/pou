package com.google.android.libraries.ads.mobile.sdk.swipeableinterstitial;

import com.google.android.libraries.ads.mobile.sdk.banner.AdSize;
import com.google.android.libraries.ads.mobile.sdk.nativead.NativeAd;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public interface SwipeableInterstitialRequest {

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    public interface Builder<T> {
    }

    int f();

    AdSize getAdSize();

    NativeAd.SwipeGestureDirection j();

    boolean l();

    boolean m();
}
