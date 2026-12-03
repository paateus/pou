package ads_mobile_sdk;

import com.google.android.libraries.ads.mobile.sdk.nativead.NativeAd;
import com.google.android.libraries.ads.mobile.sdk.swipeableinterstitial.SwipeableInterstitialRequest;
import defpackage.cn1;
import defpackage.z54;
import java.util.Optional;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class qn3 implements z54 {
    public final Optional a;

    public qn3(Optional optional) {
        optional.getClass();
        this.a = optional;
    }

    @Override // defpackage.z54
    public final y11 f() {
        return y11.AD_REQUEST;
    }

    @Override // defpackage.z54
    public final Object s(r10 r10Var) {
        NativeAd.SwipeGestureDirection swipeGestureDirectionJ;
        SwipeableInterstitialRequest swipeableInterstitialRequest = (SwipeableInterstitialRequest) cn1.b(this.a);
        return new q01(new pn3(swipeableInterstitialRequest != null, swipeableInterstitialRequest != null ? fn.c(swipeableInterstitialRequest.f()) : null, swipeableInterstitialRequest != null ? fn.a(swipeableInterstitialRequest.m()) : null, (swipeableInterstitialRequest == null || (swipeGestureDirectionJ = swipeableInterstitialRequest.j()) == null) ? null : fn.c(swipeGestureDirectionJ.d()), swipeableInterstitialRequest != null ? fn.a(swipeableInterstitialRequest.l()) : null));
    }
}
