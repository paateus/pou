package com.google.android.libraries.ads.mobile.sdk.banner;

import com.google.android.libraries.ads.mobile.sdk.common.AdLoadResult;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class b extends lt2 implements bn0 {
    public final /* synthetic */ AdView t;
    public final /* synthetic */ AdLoadResult u;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b(AdView adView, AdLoadResult adLoadResult, r10 r10Var) {
        super(2, r10Var);
        this.t = adView;
        this.u = adLoadResult;
    }

    public final r10 create(Object obj, r10 r10Var) {
        return new b(this.t, this.u, r10Var);
    }

    public final Object invoke(Object obj, Object obj2) {
        return new b(this.t, this.u, (r10) obj2).invokeSuspend(j03.a);
    }

    public final Object invokeSuspend(Object obj) {
        xz0.f();
        n32.b(obj);
        AdView.b(this.t, (BannerAd) ((AdLoadResult.Success) this.u).a());
        return j03.a;
    }
}
