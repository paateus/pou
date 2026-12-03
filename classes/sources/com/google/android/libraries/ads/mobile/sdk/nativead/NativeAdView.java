package com.google.android.libraries.ads.mobile.sdk.nativead;

import ads_mobile_sdk.f01;
import ads_mobile_sdk.l12;
import ads_mobile_sdk.m32;
import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import com.google.android.libraries.ads.mobile.sdk.common.BaseAdAssetViewContainer;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class NativeAdView extends BaseAdAssetViewContainer {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public NativeAdView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        context.getClass();
        attributeSet.getClass();
    }

    public final void c(NativeAd nativeAd, MediaView mediaView) {
        nativeAd.getClass();
        getNativeAdViewContainer().a(mediaView, "3010");
        if (mediaView != null) {
            mediaView.a(new m32(this));
        }
        if (nativeAd instanceof l12) {
            getNativeAdViewContainer().a(((l12) nativeAd).b);
        } else {
            f01.c("Internal Error: Cannot display Native Ad", null);
        }
    }

    public final View getAdvertiserView() {
        return getNativeAdViewContainer().b("3005");
    }

    public final View getBodyView() {
        return getNativeAdViewContainer().b("3004");
    }

    public final View getCreativeSummaryView() {
        return getNativeAdViewContainer().b(NativeAdAssetNames.ASSET_CREATIVE_SUMMARY);
    }

    public final MediaView getMediaView() {
        View viewB = getNativeAdViewContainer().b("3010");
        if (viewB instanceof MediaView) {
            return (MediaView) viewB;
        }
        return null;
    }

    public final View getPriceView() {
        return getNativeAdViewContainer().b("3007");
    }

    public final View getStoreView() {
        return getNativeAdViewContainer().b("3006");
    }

    public final void setAdvertiserView(View view) {
        getNativeAdViewContainer().a(view, "3005");
    }

    public final void setBodyView(View view) {
        getNativeAdViewContainer().a(view, "3004");
    }

    public final void setCreativeSummaryView(View view) {
        getNativeAdViewContainer().a(view, NativeAdAssetNames.ASSET_CREATIVE_SUMMARY);
    }

    public final void setPriceView(View view) {
        getNativeAdViewContainer().a(view, "3007");
    }

    public final void setStoreView(View view) {
        getNativeAdViewContainer().a(view, "3006");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public NativeAdView(Context context) {
        super(context);
        context.getClass();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public NativeAdView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        context.getClass();
        attributeSet.getClass();
    }
}
