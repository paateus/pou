package ads_mobile_sdk;

import com.google.android.libraries.ads.mobile.sdk.internal.nativead.InternalNativeAd;
import com.google.android.libraries.ads.mobile.sdk.nativead.CustomNativeAd;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class nc0 extends eq implements CustomNativeAd {
    public static final /* synthetic */ v61[] g = {sv3.a(nc0.class, "adEventCallback", "getAdEventCallback()Lcom/google/android/libraries/ads/mobile/sdk/nativead/NativeAdEventCallback;", 0), sv3.a(nc0.class, "onCustomClickListener", "getOnCustomClickListener()Lcom/google/android/libraries/ads/mobile/sdk/nativead/OnCustomClickListener;", 0)};
    public final InternalNativeAd b;
    public final tn3 c;
    public final tn3 d;
    public final String e;
    public final su1 f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public nc0(InternalNativeAd internalNativeAd) {
        super(internalNativeAd);
        internalNativeAd.getClass();
        this.b = internalNativeAd;
        this.c = new tn3(new lc0(this), null);
        this.d = new tn3(new mc0(this), null);
        this.e = internalNativeAd.k().c;
        this.f = new su1(internalNativeAd);
    }
}
