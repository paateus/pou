package com.google.android.libraries.ads.mobile.sdk.nativead;

import ads_mobile_sdk.pm1;
import ads_mobile_sdk.px2;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class c extends lt2 implements nm0 {
    public final /* synthetic */ px2 t;
    public final /* synthetic */ NativeAdLoaderCallback u;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c(px2 px2Var, NativeAdLoaderCallback nativeAdLoaderCallback, r10 r10Var) {
        super(1, r10Var);
        this.t = px2Var;
        this.u = nativeAdLoaderCallback;
    }

    public final r10 create(r10 r10Var) {
        return new c(this.t, this.u, r10Var);
    }

    public final Object invoke(Object obj) {
        return new c(this.t, this.u, (r10) obj).invokeSuspend(j03.a);
    }

    public final Object invokeSuspend(Object obj) {
        xz0.f();
        n32.b(obj);
        this.t.a(new pm1(this.u));
        return j03.a;
    }
}
