package com.vungle.ads;

import defpackage.j03;
import defpackage.lm0;
import defpackage.t71;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes2.dex */
public final class BannerAd$adPlayCallback$1$onAdLeftApplication$1 extends t71 implements lm0 {
    public final /* synthetic */ BannerAd a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public BannerAd$adPlayCallback$1$onAdLeftApplication$1(BannerAd bannerAd) {
        super(0);
        this.a = bannerAd;
    }

    /* renamed from: invoke, reason: collision with other method in class */
    public final void m72invoke() {
        BaseAdListener adListener = this.a.getAdListener();
        if (adListener != null) {
            adListener.onAdLeftApplication(this.a);
        }
    }

    @Override // defpackage.lm0
    public /* bridge */ /* synthetic */ Object invoke() {
        m72invoke();
        return j03.a;
    }
}
