package com.google.android.libraries.ads.mobile.sdk.nativead;

import com.google.android.libraries.ads.mobile.sdk.banner.BannerAd;
import com.google.android.libraries.ads.mobile.sdk.common.LoadAdError;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public interface NativeAdLoaderCallback {
    default void a(BannerAd bannerAd) {
        bannerAd.getClass();
    }

    default void b(CustomNativeAd customNativeAd) {
        customNativeAd.getClass();
    }

    default void d(NativeAd nativeAd) {
        nativeAd.getClass();
    }

    default void onAdFailedToLoad(LoadAdError loadAdError) {
        loadAdError.getClass();
    }

    default void c() {
    }
}
