package com.vungle.ads;

import android.content.Context;
import android.os.Handler;
import com.vungle.ads.internal.i2;
import com.vungle.ads.internal.load.a;
import com.vungle.ads.internal.model.i0;
import com.vungle.ads.internal.model.l;
import com.vungle.ads.internal.o1;
import com.vungle.ads.internal.protos.Sdk;
import com.vungle.ads.internal.r;
import com.vungle.ads.internal.signals.j;
import com.vungle.ads.internal.signals.m;
import com.vungle.ads.internal.util.s;
import com.vungle.ads.internal.util.y;
import defpackage.i81;
import defpackage.k81;
import defpackage.nk;
import defpackage.v21;
import java.util.List;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes2.dex */
public abstract class BaseAd implements Ad, VungleAdType {
    public final Context a;
    public final String b;
    public final AdConfig c;
    public BaseAdListener d;
    public final g81 e;
    public final g81 f;
    public final s g;
    public final o1 h;
    public final o1 i;
    public final o1 j;
    public final o1 k;
    public final i2 l;
    public final i2 m;
    public final o1 n;
    public m o;
    public String p;
    public String q;
    public String r;

    public BaseAd(Context context, String str, AdConfig adConfig) {
        context.getClass();
        str.getClass();
        adConfig.getClass();
        this.a = context;
        this.b = str;
        this.c = adConfig;
        this.e = i81.a(new BaseAd$adInternal$2(this));
        this.f = i81.b(k81.a, new BaseAd$special$$inlined$inject$1(context));
        s sVar = new s();
        sVar.g(str);
        this.g = sVar;
        this.h = new o1(Sdk.SDKMetric.SDKMetricType.AD_RESPONSE_TO_SHOW_DURATION_MS);
        this.i = new o1(Sdk.SDKMetric.SDKMetricType.AD_PRESENT_TO_DISPLAY_DURATION_MS);
        this.j = new o1(Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_FAIL_DURATION_MS);
        this.k = new o1(Sdk.SDKMetric.SDKMetricType.AD_DISPLAY_TO_CLICK_DURATION_MS);
        this.l = new i2(Sdk.SDKMetric.SDKMetricType.AD_LEAVE_APPLICATION);
        this.m = new i2(Sdk.SDKMetric.SDKMetricType.AD_REWARD_USER);
        this.n = new o1(Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_CLOSE_DURATION_MS);
    }

    public static /* synthetic */ void sendLossURL$default(BaseAd baseAd, double d, int i, Object obj) {
        if (obj != null) {
            nk.a("Super calls with default arguments not supported in this target, function: sendLossURL");
            return;
        }
        if ((i & 1) != 0) {
            d = 0.0d;
        }
        baseAd.sendLossURL(d);
    }

    public static /* synthetic */ void sendWinURL$default(BaseAd baseAd, double d, int i, Object obj) {
        if (obj != null) {
            nk.a("Super calls with default arguments not supported in this target, function: sendWinURL");
            return;
        }
        if ((i & 1) != 0) {
            d = 0.0d;
        }
        baseAd.sendWinURL(d);
    }

    @Override // com.vungle.ads.Ad
    public Boolean canPlayAd() {
        r adInternal$vungle_ads_release = getAdInternal$vungle_ads_release();
        v21 v21Var = r.o;
        return Boolean.valueOf(adInternal$vungle_ads_release.a(false) == null);
    }

    public abstract r constructAdInternal$vungle_ads_release(Context context);

    public final AdConfig getAdConfig() {
        return this.c;
    }

    public final r getAdInternal$vungle_ads_release() {
        return (r) this.e.getValue();
    }

    public final BaseAdListener getAdListener() {
        return this.d;
    }

    @Override // com.vungle.ads.VungleAdType
    public String getAdapterAdFormat() {
        return this.r;
    }

    public final Context getContext() {
        return this.a;
    }

    public final String getCreativeId() {
        return this.p;
    }

    public final o1 getDisplayToClickMetric$vungle_ads_release() {
        return this.k;
    }

    public final String getEventId() {
        return this.q;
    }

    public final i2 getLeaveApplicationMetric$vungle_ads_release() {
        return this.l;
    }

    public final s getLogEntry$vungle_ads_release() {
        return this.g;
    }

    public final String getPlacementId() {
        return this.b;
    }

    public final o1 getPresentToDisplayMetric$vungle_ads_release() {
        return this.i;
    }

    public final o1 getResponseToShowMetric$vungle_ads_release() {
        return this.h;
    }

    public final i2 getRewardedMetric$vungle_ads_release() {
        return this.m;
    }

    public final o1 getShowToCloseMetric$vungle_ads_release() {
        return this.n;
    }

    public final o1 getShowToFailMetric$vungle_ads_release() {
        return this.j;
    }

    public final j getSignalManager$vungle_ads_release() {
        return (j) this.f.getValue();
    }

    public final m getSignaledAd$vungle_ads_release() {
        return this.o;
    }

    public final double getWinningPrice() {
        l lVar;
        i0 i0Var = getAdInternal$vungle_ads_release().c;
        if (i0Var == null) {
            return 0.0d;
        }
        com.vungle.ads.internal.model.s sVarI = i0Var.i();
        Double d = (sVarI == null || (lVar = sVarI.c) == null) ? null : lVar.a;
        if (d != null) {
            return d.doubleValue();
        }
        return 0.0d;
    }

    @Override // com.vungle.ads.Ad
    public void load(VungleCSBData vungleCSBData) {
        vungleCSBData.getClass();
        getAdInternal$vungle_ads_release().a(this.b, (String) null, vungleCSBData, new a() { // from class: com.vungle.ads.BaseAd.load.2
            @Override // com.vungle.ads.internal.load.a
            public void onFailure(VungleError vungleError) {
                vungleError.getClass();
                BaseAd baseAd = BaseAd.this;
                baseAd.onLoadFailure$vungle_ads_release(baseAd, vungleError);
            }

            @Override // com.vungle.ads.internal.load.a
            public void onSuccess(i0 i0Var) {
                i0Var.getClass();
                BaseAd.this.onAdLoaded$vungle_ads_release(i0Var);
                BaseAd baseAd = BaseAd.this;
                baseAd.onLoadSuccess$vungle_ads_release(baseAd, null);
            }
        });
    }

    public void onAdLoaded$vungle_ads_release(i0 i0Var) {
        i0Var.getClass();
        i0Var.a(this.c);
        this.p = i0Var.n();
        String strH = i0Var.h();
        this.q = strH;
        m mVar = this.o;
        if (mVar == null) {
            return;
        }
        mVar.a(strH);
    }

    public void onLoadFailure$vungle_ads_release(BaseAd baseAd, VungleError vungleError) {
        baseAd.getClass();
        vungleError.getClass();
        this.h.e();
        Handler handler = y.a;
        y.a(new BaseAd$onLoadFailure$1(this, vungleError));
    }

    public void onLoadSuccess$vungle_ads_release(BaseAd baseAd, String str) {
        baseAd.getClass();
        this.h.e();
        Handler handler = y.a;
        y.a(new BaseAd$onLoadSuccess$1(this));
    }

    public final void sendLossURL(double d) {
        l lVar;
        r adInternal$vungle_ads_release = getAdInternal$vungle_ads_release();
        i0 i0Var = adInternal$vungle_ads_release.c;
        if (i0Var != null) {
            com.vungle.ads.internal.model.s sVarI = i0Var.i();
            List list = (sVarI == null || (lVar = sVarI.c) == null) ? null : lVar.c;
            if (list == null) {
                return;
            }
            adInternal$vungle_ads_release.a(list, "${AUCTION_PRICE}", d, "lurl");
        }
    }

    public final void sendWinURL(double d) {
        l lVar;
        r adInternal$vungle_ads_release = getAdInternal$vungle_ads_release();
        i0 i0Var = adInternal$vungle_ads_release.c;
        if (i0Var != null) {
            com.vungle.ads.internal.model.s sVarI = i0Var.i();
            List list = (sVarI == null || (lVar = sVarI.c) == null) ? null : lVar.b;
            if (list == null) {
                return;
            }
            adInternal$vungle_ads_release.a(list, "${AUCTION_MIN_TO_WIN}", d, "nurl");
        }
    }

    public final void setAdListener(BaseAdListener baseAdListener) {
        this.d = baseAdListener;
    }

    @Override // com.vungle.ads.VungleAdType
    public void setAdapterAdFormat(String str) {
        this.r = str;
        this.g.l = str;
    }

    public final void setSignaledAd$vungle_ads_release(m mVar) {
        this.o = mVar;
    }

    @Override // com.vungle.ads.Ad
    public void load(final String str) {
        getAdInternal$vungle_ads_release().a(this.b, str, (VungleCSBData) null, new a() { // from class: com.vungle.ads.BaseAd.load.1
            @Override // com.vungle.ads.internal.load.a
            public void onFailure(VungleError vungleError) {
                vungleError.getClass();
                BaseAd baseAd = BaseAd.this;
                baseAd.onLoadFailure$vungle_ads_release(baseAd, vungleError);
            }

            @Override // com.vungle.ads.internal.load.a
            public void onSuccess(i0 i0Var) {
                i0Var.getClass();
                BaseAd.this.onAdLoaded$vungle_ads_release(i0Var);
                BaseAd baseAd = BaseAd.this;
                baseAd.onLoadSuccess$vungle_ads_release(baseAd, str);
            }
        });
    }

    @Override // com.vungle.ads.Ad
    public void load() {
        load((String) null);
    }

    public final void sendLossURL() {
        sendLossURL$default(this, 0.0d, 1, null);
    }

    public final void sendWinURL() {
        sendWinURL$default(this, 0.0d, 1, null);
    }
}
