package com.vungle.ads;

import android.content.Context;
import android.os.Handler;
import com.vungle.ads.VungleAdSize;
import com.vungle.ads.internal.AnalyticsClient;
import com.vungle.ads.internal.h;
import com.vungle.ads.internal.i0;
import com.vungle.ads.internal.i2;
import com.vungle.ads.internal.j0;
import com.vungle.ads.internal.model.j3;
import com.vungle.ads.internal.o1;
import com.vungle.ads.internal.presenter.b;
import com.vungle.ads.internal.protos.Sdk;
import com.vungle.ads.internal.r;
import com.vungle.ads.internal.signals.j;
import com.vungle.ads.internal.util.t;
import com.vungle.ads.internal.util.u;
import com.vungle.ads.internal.util.y;
import defpackage.j03;
import defpackage.lm0;
import defpackage.t71;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes2.dex */
public final class BannerAd extends BaseAd {
    public final VungleAdSize s;
    public BannerView t;
    public final i0 u;

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[BannerAdSize.values().length];
            iArr[BannerAdSize.BANNER.ordinal()] = 1;
            iArr[BannerAdSize.BANNER_SHORT.ordinal()] = 2;
            iArr[BannerAdSize.BANNER_LEADERBOARD.ordinal()] = 3;
            iArr[BannerAdSize.VUNGLE_MREC.ordinal()] = 4;
            $EnumSwitchMapping$0 = iArr;
        }
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public BannerAd(Context context, String str, BannerAdSize bannerAdSize) {
        VungleAdSize vungleAdSize;
        context.getClass();
        str.getClass();
        bannerAdSize.getClass();
        VungleAdSize.Companion companion = VungleAdSize.Companion;
        int i = WhenMappings.$EnumSwitchMapping$0[bannerAdSize.ordinal()];
        if (i == 1) {
            vungleAdSize = VungleAdSize.BANNER;
        } else if (i == 2) {
            vungleAdSize = VungleAdSize.BANNER_SHORT;
        } else if (i == 3) {
            vungleAdSize = VungleAdSize.BANNER_LEADERBOARD;
        } else {
            if (i != 4) {
                iq3.a();
                throw null;
            }
            vungleAdSize = VungleAdSize.MREC;
        }
        this(context, str, vungleAdSize, new AdConfig());
    }

    @Override // com.vungle.ads.BaseAd
    public j0 constructAdInternal$vungle_ads_release(Context context) {
        context.getClass();
        return new j0(context, this.s);
    }

    public final void finishAd() {
        Handler handler = y.a;
        y.a(new AnonymousClass1());
    }

    public final VungleAdSize getAdViewSize() {
        r adInternal$vungle_ads_release = getAdInternal$vungle_ads_release();
        adInternal$vungle_ads_release.getClass();
        return ((j0) adInternal$vungle_ads_release).k();
    }

    public final BannerView getBannerView() throws Throwable {
        j3 j3Var;
        AnalyticsClient analyticsClient = AnalyticsClient.INSTANCE;
        AnalyticsClient.a(analyticsClient, new i2(Sdk.SDKMetric.SDKMetricType.PLAY_AD_API), getLogEntry$vungle_ads_release(), 4);
        BannerView bannerView = this.t;
        if (bannerView != null) {
            return bannerView;
        }
        getAdInternal$vungle_ads_release().k.e();
        VungleError vungleErrorA = getAdInternal$vungle_ads_release().a(true);
        if (vungleErrorA != null) {
            if (getAdInternal$vungle_ads_release().a(vungleErrorA.getCode())) {
                getAdInternal$vungle_ads_release().a(h.g);
            }
            Handler handler = y.a;
            y.a(new C01721(vungleErrorA));
            return null;
        }
        com.vungle.ads.internal.model.i0 i0Var = getAdInternal$vungle_ads_release().c;
        if (i0Var == null || (j3Var = getAdInternal$vungle_ads_release().d) == null) {
            return null;
        }
        getAdInternal$vungle_ads_release().a();
        try {
            try {
                this.t = new BannerView(getContext(), j3Var, i0Var, getAdViewSize(), getAdConfig(), this.u);
                getResponseToShowMetric$vungle_ads_release().d();
                o1 responseToShowMetric$vungle_ads_release = getResponseToShowMetric$vungle_ads_release();
                analyticsClient.a(responseToShowMetric$vungle_ads_release, getLogEntry$vungle_ads_release(), responseToShowMetric$vungle_ads_release.b);
                getAdInternal$vungle_ads_release().k.d();
                o1 o1Var = getAdInternal$vungle_ads_release().k;
                analyticsClient.a(o1Var, getLogEntry$vungle_ads_release(), o1Var.b);
                getAdInternal$vungle_ads_release().l.e();
                return this.t;
            } catch (InstantiationException e) {
                boolean z = u.a;
                t.a("BannerAd", "Can not create banner view: " + e.getMessage(), e);
                getResponseToShowMetric$vungle_ads_release().d();
                AnalyticsClient analyticsClient2 = AnalyticsClient.INSTANCE;
                o1 responseToShowMetric$vungle_ads_release2 = getResponseToShowMetric$vungle_ads_release();
                analyticsClient2.a(responseToShowMetric$vungle_ads_release2, getLogEntry$vungle_ads_release(), responseToShowMetric$vungle_ads_release2.b);
                return null;
            }
        } catch (Throwable th) {
            getResponseToShowMetric$vungle_ads_release().d();
            AnalyticsClient analyticsClient3 = AnalyticsClient.INSTANCE;
            o1 responseToShowMetric$vungle_ads_release3 = getResponseToShowMetric$vungle_ads_release();
            analyticsClient3.a(responseToShowMetric$vungle_ads_release3, getLogEntry$vungle_ads_release(), responseToShowMetric$vungle_ads_release3.b);
            throw th;
        }
    }

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    /* renamed from: com.vungle.ads.BannerAd$finishAd$1, reason: invalid class name */
    public static final class AnonymousClass1 extends t71 implements lm0 {
        public AnonymousClass1() {
            super(0);
        }

        /* renamed from: invoke, reason: collision with other method in class */
        public final void m75invoke() {
            BannerView bannerView = BannerAd.this.t;
            if (bannerView != null) {
                bannerView.finishAdInternal(true);
            }
        }

        @Override // defpackage.lm0
        public /* bridge */ /* synthetic */ Object invoke() {
            m75invoke();
            return j03.a;
        }
    }

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    /* renamed from: com.vungle.ads.BannerAd$getBannerView$1, reason: invalid class name and case insensitive filesystem */
    public static final class C01721 extends t71 implements lm0 {
        public final /* synthetic */ VungleError b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C01721(VungleError vungleError) {
            super(0);
            this.b = vungleError;
        }

        /* renamed from: invoke, reason: collision with other method in class */
        public final void m76invoke() {
            BaseAdListener adListener = BannerAd.this.getAdListener();
            if (adListener != null) {
                adListener.onAdFailedToPlay(BannerAd.this, this.b);
            }
        }

        @Override // defpackage.lm0
        public /* bridge */ /* synthetic */ Object invoke() {
            m76invoke();
            return j03.a;
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public BannerAd(Context context, String str, VungleAdSize vungleAdSize) {
        this(context, str, vungleAdSize, new AdConfig());
        context.getClass();
        str.getClass();
        vungleAdSize.getClass();
    }

    public BannerAd(Context context, String str, VungleAdSize vungleAdSize, AdConfig adConfig) throws Throwable {
        super(context, str, adConfig);
        this.s = vungleAdSize;
        AnalyticsClient.INSTANCE.a(new i2(Sdk.SDKMetric.SDKMetricType.DEPRECATED_API_USED), getLogEntry$vungle_ads_release(), "BannerAd is deprecated");
        r adInternal$vungle_ads_release = getAdInternal$vungle_ads_release();
        adInternal$vungle_ads_release.getClass();
        this.u = ((j0) adInternal$vungle_ads_release).a(new b() { // from class: com.vungle.ads.BannerAd$adPlayCallback$1
            @Override // com.vungle.ads.internal.presenter.b
            public void onAdClick(String str2) throws Throwable {
                Handler handler = y.a;
                y.a(new BannerAd$adPlayCallback$1$onAdClick$1(this.a));
                this.a.getDisplayToClickMetric$vungle_ads_release().d();
                AnalyticsClient analyticsClient = AnalyticsClient.INSTANCE;
                o1 displayToClickMetric$vungle_ads_release = this.a.getDisplayToClickMetric$vungle_ads_release();
                analyticsClient.a(displayToClickMetric$vungle_ads_release, this.a.getLogEntry$vungle_ads_release(), displayToClickMetric$vungle_ads_release.b);
            }

            @Override // com.vungle.ads.internal.presenter.b
            public void onAdEnd(String str2) {
                Handler handler = y.a;
                y.a(new BannerAd$adPlayCallback$1$onAdEnd$1(this.a));
            }

            @Override // com.vungle.ads.internal.presenter.b
            public void onAdImpression(String str2) throws Throwable {
                Handler handler = y.a;
                y.a(new BannerAd$adPlayCallback$1$onAdImpression$1(this.a));
                this.a.getPresentToDisplayMetric$vungle_ads_release().d();
                AnalyticsClient analyticsClient = AnalyticsClient.INSTANCE;
                o1 presentToDisplayMetric$vungle_ads_release = this.a.getPresentToDisplayMetric$vungle_ads_release();
                analyticsClient.a(presentToDisplayMetric$vungle_ads_release, this.a.getLogEntry$vungle_ads_release(), presentToDisplayMetric$vungle_ads_release.b);
                this.a.getDisplayToClickMetric$vungle_ads_release().e();
            }

            @Override // com.vungle.ads.internal.presenter.b
            public void onAdLeftApplication(String str2) {
                Handler handler = y.a;
                y.a(new BannerAd$adPlayCallback$1$onAdLeftApplication$1(this.a));
            }

            @Override // com.vungle.ads.internal.presenter.b
            public void onAdStart(String str2) throws Throwable {
                j signalManager$vungle_ads_release = this.a.getSignalManager$vungle_ads_release();
                synchronized (signalManager$vungle_ads_release) {
                    signalManager$vungle_ads_release.h.f++;
                }
                this.a.getAdInternal$vungle_ads_release().l.d();
                AnalyticsClient analyticsClient = AnalyticsClient.INSTANCE;
                o1 o1Var = this.a.getAdInternal$vungle_ads_release().l;
                analyticsClient.a(o1Var, this.a.getLogEntry$vungle_ads_release(), o1Var.b);
                this.a.getPresentToDisplayMetric$vungle_ads_release().e();
                Handler handler = y.a;
                y.a(new BannerAd$adPlayCallback$1$onAdStart$1(this.a));
            }

            @Override // com.vungle.ads.internal.presenter.b
            public void onFailure(VungleError vungleError) throws Throwable {
                vungleError.getClass();
                this.a.getShowToFailMetric$vungle_ads_release().d();
                AnalyticsClient.INSTANCE.a(this.a.getShowToFailMetric$vungle_ads_release(), this.a.getLogEntry$vungle_ads_release(), String.valueOf(vungleError.getCode()));
                Handler handler = y.a;
                y.a(new BannerAd$adPlayCallback$1$onFailure$1(this.a, vungleError));
            }

            @Override // com.vungle.ads.internal.presenter.b
            public void onAdRewarded(String str2) {
            }
        });
    }
}
