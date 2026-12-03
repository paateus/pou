package com.google.android.libraries.ads.mobile.sdk.nativead;

import com.google.android.libraries.ads.mobile.sdk.banner.BannerAd;
import com.google.android.libraries.ads.mobile.sdk.common.LoadAdError;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public interface NativeAdLoadResult {

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    public static final class BannerAdSuccess implements NativeAdLoadSuccessResult {
        public final BannerAd a;

        public BannerAdSuccess(BannerAd bannerAd) {
            bannerAd.getClass();
            this.a = bannerAd;
        }

        public final BannerAd a() {
            return this.a;
        }
    }

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    public static final class CustomNativeAdSuccess implements NativeAdLoadSuccessResult {
        public final CustomNativeAd a;

        public CustomNativeAdSuccess(CustomNativeAd customNativeAd) {
            customNativeAd.getClass();
            this.a = customNativeAd;
        }

        public final CustomNativeAd a() {
            return this.a;
        }
    }

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    public static final class Failure implements NativeAdLoadResult {
        public final LoadAdError a;

        public Failure(LoadAdError loadAdError) {
            loadAdError.getClass();
            this.a = loadAdError;
        }
    }

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    public interface NativeAdLoadSuccessResult extends NativeAdLoadResult {
    }

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    public static final class NativeAdSuccess implements NativeAdLoadSuccessResult {
        public final NativeAd a;

        public NativeAdSuccess(NativeAd nativeAd) {
            nativeAd.getClass();
            this.a = nativeAd;
        }

        public final NativeAd a() {
            return this.a;
        }
    }
}
