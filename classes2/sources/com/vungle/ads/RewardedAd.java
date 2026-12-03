package com.vungle.ads;

import android.content.Context;
import com.vungle.ads.internal.p1;
import com.vungle.ads.internal.r;
import defpackage.d50;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes2.dex */
public final class RewardedAd extends BaseFullscreenAd {
    public /* synthetic */ RewardedAd(Context context, String str, AdConfig adConfig, int i, d50 d50Var) {
        this(context, str, (i & 4) != 0 ? new AdConfig() : adConfig);
    }

    @Override // com.vungle.ads.BaseAd
    public p1 constructAdInternal$vungle_ads_release(Context context) {
        context.getClass();
        return new p1(context);
    }

    public final void setAlertBodyText(String str) {
        str.getClass();
        r adInternal$vungle_ads_release = getAdInternal$vungle_ads_release();
        adInternal$vungle_ads_release.getClass();
        ((p1) adInternal$vungle_ads_release).a(str);
    }

    public final void setAlertCloseButtonText(String str) {
        str.getClass();
        r adInternal$vungle_ads_release = getAdInternal$vungle_ads_release();
        adInternal$vungle_ads_release.getClass();
        ((p1) adInternal$vungle_ads_release).b(str);
    }

    public final void setAlertContinueButtonText(String str) {
        str.getClass();
        r adInternal$vungle_ads_release = getAdInternal$vungle_ads_release();
        adInternal$vungle_ads_release.getClass();
        ((p1) adInternal$vungle_ads_release).c(str);
    }

    public final void setAlertTitleText(String str) {
        str.getClass();
        r adInternal$vungle_ads_release = getAdInternal$vungle_ads_release();
        adInternal$vungle_ads_release.getClass();
        ((p1) adInternal$vungle_ads_release).d(str);
    }

    public final void setUserId(String str) {
        str.getClass();
        r adInternal$vungle_ads_release = getAdInternal$vungle_ads_release();
        adInternal$vungle_ads_release.getClass();
        ((p1) adInternal$vungle_ads_release).e(str);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public RewardedAd(Context context, String str, AdConfig adConfig) {
        super(context, str, adConfig);
        context.getClass();
        str.getClass();
        adConfig.getClass();
    }
}
