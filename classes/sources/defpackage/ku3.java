package defpackage;

import ads_mobile_sdk.f01;
import ads_mobile_sdk.hf;
import ads_mobile_sdk.ke;
import ads_mobile_sdk.kk1;
import ads_mobile_sdk.m01;
import ads_mobile_sdk.q01;
import com.google.android.libraries.ads.mobile.sdk.banner.AdSize;
import com.google.android.libraries.ads.mobile.sdk.initialization.AdapterStatus;
import com.google.android.libraries.ads.mobile.sdk.nativead.NativeAd;
import java.util.List;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public abstract class ku3 {
    public static ke a() {
        List list = hf.A;
        return vw3.b(AdapterStatus.InitializationState.b, "The Google Mobile Ads SDK has not started initializing, please call MobileAds.initialize.", 4);
    }

    public static ja4 b(List list, List list2, AdSize adSize, Integer num) {
        list.getClass();
        list2.getClass();
        if (list.isEmpty()) {
            return new m01("Native ad types cannot be empty.", kk1.b);
        }
        NativeAd.NativeAdType nativeAdType = NativeAd.NativeAdType.b;
        if (list.contains(nativeAdType) && list2.isEmpty()) {
            return new m01("When requesting custom native ads, you must set at least one custom format ID.", kk1.b);
        }
        NativeAd.NativeAdType nativeAdType2 = NativeAd.NativeAdType.c;
        if (list.contains(nativeAdType2) && list.size() == 1) {
            return new m01("A native ad request for banner ads only is not allowed. Suggested action: Use BannerAd to request banner ads.", kk1.b);
        }
        if (list.contains(nativeAdType2) && adSize == null) {
            return new m01("When requesting a banner ad, you must set at least one AdSize. Suggested action: Call NativeRequest.setAdSizes() with at least one ad size.", kk1.b);
        }
        if (num != null && num.intValue() < 1) {
            return new m01("Number of ads requested must be greater than 0.", kk1.b);
        }
        if (!list2.isEmpty() && !list.contains(nativeAdType)) {
            f01.c("Custom native ad format IDs were provided, but custom native ads were not requested.", null);
        }
        if (adSize != null && !list.contains(nativeAdType2)) {
            f01.c("AdSize was provided, but banner ads were not requested. Suggested action: Update NativeRequest.nativeAdTypes to add NativeAdType.BANNER.", null);
        }
        return new q01(j03.a);
    }
}
