package com.google.android.libraries.ads.mobile.sdk.swipeableinterstitial;

import com.google.android.libraries.ads.mobile.sdk.banner.AdSize;
import com.google.android.libraries.ads.mobile.sdk.common.AdRequest;
import com.google.android.libraries.ads.mobile.sdk.common.BaseAdRequestBuilder;
import com.google.android.libraries.ads.mobile.sdk.nativead.NativeAd;
import com.google.android.libraries.ads.mobile.sdk.swipeableinterstitial.SwipeableInterstitialRequest;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class SwipeableInterstitialAdRequest extends AdRequest implements SwipeableInterstitialRequest {
    public final int n;
    public final AdSize o;
    public final boolean p;
    public final NativeAd.SwipeGestureDirection q;
    public final boolean r;

    @Override // com.google.android.libraries.ads.mobile.sdk.swipeableinterstitial.SwipeableInterstitialRequest
    public int f() {
        return this.n;
    }

    @Override // com.google.android.libraries.ads.mobile.sdk.swipeableinterstitial.SwipeableInterstitialRequest
    public AdSize getAdSize() {
        return this.o;
    }

    @Override // com.google.android.libraries.ads.mobile.sdk.swipeableinterstitial.SwipeableInterstitialRequest
    public NativeAd.SwipeGestureDirection j() {
        return this.q;
    }

    @Override // com.google.android.libraries.ads.mobile.sdk.swipeableinterstitial.SwipeableInterstitialRequest
    public boolean l() {
        return this.r;
    }

    @Override // com.google.android.libraries.ads.mobile.sdk.swipeableinterstitial.SwipeableInterstitialRequest
    public boolean m() {
        return this.p;
    }

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    public static final class Builder extends BaseAdRequestBuilder<Builder> implements SwipeableInterstitialRequest.Builder<Builder> {
        @Override // com.google.android.libraries.ads.mobile.sdk.common.BaseRequestBuilder
        /* renamed from: v, reason: merged with bridge method [inline-methods] */
        public Builder q() {
            return this;
        }
    }
}
