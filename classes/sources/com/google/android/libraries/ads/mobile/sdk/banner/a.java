package com.google.android.libraries.ads.mobile.sdk.banner;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class a extends lt2 implements bn0 {
    public final /* synthetic */ AdView t;
    public final /* synthetic */ BannerAd u;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a(AdView adView, BannerAd bannerAd, r10 r10Var) {
        super(2, r10Var);
        this.t = adView;
        this.u = bannerAd;
    }

    public final r10 create(Object obj, r10 r10Var) {
        return new a(this.t, this.u, r10Var);
    }

    public final Object invoke(Object obj, Object obj2) {
        return new a(this.t, this.u, (r10) obj2).invokeSuspend(j03.a);
    }

    public final Object invokeSuspend(Object obj) {
        xz0.f();
        n32.b(obj);
        AdView.b(this.t, this.u);
        return j03.a;
    }
}
