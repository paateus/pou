package ads_mobile_sdk;

import com.google.android.libraries.ads.mobile.sdk.internal.nativead.InternalNativeAd;
import com.google.android.libraries.ads.mobile.sdk.nativead.MediaContent;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class su1 implements MediaContent {
    public final InternalNativeAd a;

    public su1(InternalNativeAd internalNativeAd) {
        internalNativeAd.getClass();
        this.a = internalNativeAd;
    }

    @Override // com.google.android.libraries.ads.mobile.sdk.nativead.MediaContent
    public final InternalNativeAd a() {
        return this.a;
    }
}
