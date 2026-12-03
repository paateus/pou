package com.google.android.libraries.ads.mobile.sdk.nativead;

import ads_mobile_sdk.pm1;
import ads_mobile_sdk.tz2;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class d extends lt2 implements nm0 {
    public final /* synthetic */ NativeAdLoaderCallback t;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d(tz2 tz2Var, NativeAdLoaderCallback nativeAdLoaderCallback, r10 r10Var) {
        super(1, r10Var);
        this.t = nativeAdLoaderCallback;
    }

    public final r10 create(r10 r10Var) {
        return new d(null, this.t, r10Var);
    }

    public final Object invoke(Object obj) {
        return new d(null, this.t, (r10) obj).invokeSuspend(j03.a);
    }

    public final Object invokeSuspend(Object obj) {
        xz0.f();
        n32.b(obj);
        new pm1(this.t);
        throw null;
    }
}
