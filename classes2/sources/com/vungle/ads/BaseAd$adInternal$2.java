package com.vungle.ads;

import com.vungle.ads.internal.r;
import defpackage.lm0;
import defpackage.t71;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes2.dex */
public final class BaseAd$adInternal$2 extends t71 implements lm0 {
    public final /* synthetic */ BaseAd a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public BaseAd$adInternal$2(BaseAd baseAd) {
        super(0);
        this.a = baseAd;
    }

    @Override // defpackage.lm0
    public final r invoke() {
        BaseAd baseAd = this.a;
        r rVarConstructAdInternal$vungle_ads_release = baseAd.constructAdInternal$vungle_ads_release(baseAd.getContext());
        rVarConstructAdInternal$vungle_ads_release.m = this.a.getLogEntry$vungle_ads_release();
        return rVarConstructAdInternal$vungle_ads_release;
    }
}
