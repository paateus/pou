package com.google.android.libraries.ads.mobile.sdk.nativead;

import com.google.android.gms.common.annotation.KeepForSdk;
import com.google.android.libraries.ads.mobile.sdk.banner.BannerRequest;
import com.google.android.libraries.ads.mobile.sdk.common.AdChoicesPlacement;
import com.google.android.libraries.ads.mobile.sdk.nativead.NativeAd;
import java.util.List;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
@KeepForSdk
/* loaded from: /content/classes.dex */
public interface NativeRequest extends BannerRequest {

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    @KeepForSdk
    public interface Builder<T> {
    }

    List b();

    boolean c();

    NativeAd.SwipeGestureDirection e();

    NativeAd.NativeMediaAspectRatio getMediaAspectRatio();

    List h();

    AdChoicesPlacement i();

    boolean k();

    boolean n();
}
