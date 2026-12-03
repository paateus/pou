package com.google.android.libraries.ads.mobile.sdk.banner;

import com.google.android.gms.common.annotation.KeepForSdk;
import com.google.android.libraries.ads.mobile.sdk.common.VideoOptions;
import java.util.List;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
@KeepForSdk
/* loaded from: /content/classes.dex */
public interface BannerRequest {

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    @KeepForSdk
    public interface Builder<T> {
    }

    List a();

    VideoOptions g();

    AdSize getAdSize();

    boolean p();
}
