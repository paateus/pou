package defpackage;

import com.google.android.libraries.ads.mobile.sdk.iconad.IconAdRequest;
import com.google.android.libraries.ads.mobile.sdk.nativead.NativeAd;
import com.google.android.libraries.ads.mobile.sdk.nativead.NativeAdRequest;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public abstract class u54 {
    public static NativeAdRequest a(IconAdRequest iconAdRequest) {
        iconAdRequest.getClass();
        NativeAdRequest.Builder builder = new NativeAdRequest.Builder(iconAdRequest.s(), sv.e(NativeAd.NativeAdType.a));
        if (iconAdRequest.c()) {
            builder.x();
        }
        builder.z(iconAdRequest.i());
        if (iconAdRequest.D()) {
            builder.A();
        }
        return builder.w();
    }
}
