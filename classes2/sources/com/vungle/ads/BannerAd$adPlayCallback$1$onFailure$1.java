package com.vungle.ads;

import defpackage.j03;
import defpackage.lm0;
import defpackage.t71;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes2.dex */
public final class BannerAd$adPlayCallback$1$onFailure$1 extends t71 implements lm0 {
    public final /* synthetic */ BannerAd a;
    public final /* synthetic */ VungleError b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public BannerAd$adPlayCallback$1$onFailure$1(BannerAd bannerAd, VungleError vungleError) {
        super(0);
        this.a = bannerAd;
        this.b = vungleError;
    }

    /* renamed from: invoke, reason: collision with other method in class */
    public final void m74invoke() {
        BaseAdListener adListener = this.a.getAdListener();
        if (adListener != null) {
            adListener.onAdFailedToPlay(this.a, this.b);
        }
    }

    @Override // defpackage.lm0
    public /* bridge */ /* synthetic */ Object invoke() {
        m74invoke();
        return j03.a;
    }
}
