package ads_mobile_sdk;

import ads_mobile_sdk.x63;
import android.app.Activity;
import android.content.Context;
import com.google.android.gms.ads.mediation.Adapter;
import com.google.android.gms.ads.mediation.MediationRewardedAd;
import com.google.android.gms.ads.mediation.MediationRewardedAdConfiguration;
import com.google.android.libraries.ads.mobile.sdk.common.BaseRequest;
import com.google.android.libraries.ads.mobile.sdk.common.RequestConfiguration;
import com.google.gson.JsonObject;
import defpackage.t04;
import defpackage.y54;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class x63 implements y54 {
    public final j53 a;
    public final BaseRequest b;
    public final l43 c;
    public final Context d;
    public final f0 e;
    public final hm0 f;
    public final defpackage.kj3 g;

    public x63(j53 j53Var, BaseRequest baseRequest, l43 l43Var, Context context, f0 f0Var, hm0 hm0Var, defpackage.vl3 vl3Var) {
        j53Var.getClass();
        baseRequest.getClass();
        l43Var.getClass();
        context.getClass();
        f0Var.getClass();
        hm0Var.getClass();
        vl3Var.getClass();
        this.a = j53Var;
        this.b = baseRequest;
        this.c = l43Var;
        this.d = context;
        this.e = f0Var;
        this.f = hm0Var;
        this.g = vl3Var;
    }

    @Override // defpackage.y54
    public final void a(ec3 ec3Var, i2 i2Var, defpackage.du3 du3Var, do3 do3Var) {
        qv1 qv1Var = (qv1) du3Var;
        ec3Var.getClass();
        i2Var.getClass();
        qv1Var.getClass();
        do3Var.getClass();
        if (this.a == j53.k) {
            Context context = this.d;
            BaseRequest baseRequest = this.b;
            RequestConfiguration requestConfigurationA = this.c.a();
            JsonObject jsonObject = i2Var.c;
            hm0 hm0Var = this.f;
            qv1Var.getClass();
            context.getClass();
            baseRequest.getClass();
            requestConfigurationA.getClass();
            jsonObject.getClass();
            do3Var.getClass();
            hm0Var.getClass();
            Adapter adapter = qv1Var.a;
            MediationRewardedAdConfiguration mediationRewardedAdConfiguration = new MediationRewardedAdConfiguration(context, com.google.android.gms.ads.RequestConfiguration.MAX_AD_CONTENT_RATING_UNSPECIFIED, defpackage.ir3.b(jsonObject), defpackage.ir3.a(baseRequest, qv1Var.a), requestConfigurationA.j(context), null, requestConfigurationA.g().d(), requestConfigurationA.h().d(), defpackage.ir3.d(jsonObject, requestConfigurationA), com.google.android.gms.ads.RequestConfiguration.MAX_AD_CONTENT_RATING_UNSPECIFIED);
            pv1 pv1Var = new pv1(qv1Var);
            do3Var.getClass();
            hm0Var.getClass();
            adapter.loadRewardedInterstitialAd(mediationRewardedAdConfiguration, new ew1(hm0Var, do3Var, pv1Var));
            return;
        }
        Context contextG = this.e.g();
        if (contextG == null) {
            contextG = this.d;
        }
        Context context2 = contextG;
        BaseRequest baseRequest2 = this.b;
        RequestConfiguration requestConfigurationA2 = this.c.a();
        JsonObject jsonObject2 = i2Var.c;
        hm0 hm0Var2 = this.f;
        qv1Var.getClass();
        context2.getClass();
        baseRequest2.getClass();
        requestConfigurationA2.getClass();
        jsonObject2.getClass();
        do3Var.getClass();
        hm0Var2.getClass();
        Adapter adapter2 = qv1Var.a;
        MediationRewardedAdConfiguration mediationRewardedAdConfiguration2 = new MediationRewardedAdConfiguration(context2, com.google.android.gms.ads.RequestConfiguration.MAX_AD_CONTENT_RATING_UNSPECIFIED, defpackage.ir3.b(jsonObject2), defpackage.ir3.a(baseRequest2, qv1Var.a), requestConfigurationA2.j(context2), null, requestConfigurationA2.g().d(), requestConfigurationA2.h().d(), defpackage.ir3.d(jsonObject2, requestConfigurationA2), com.google.android.gms.ads.RequestConfiguration.MAX_AD_CONTENT_RATING_UNSPECIFIED);
        ov1 ov1Var = new ov1(qv1Var);
        do3Var.getClass();
        hm0Var2.getClass();
        adapter2.loadRewardedAd(mediationRewardedAdConfiguration2, new ew1(hm0Var2, do3Var, ov1Var));
    }

    @Override // defpackage.y54
    public final defpackage.zq3 a(ec3 ec3Var, i2 i2Var, final qv1 qv1Var) {
        ec3Var.getClass();
        i2Var.getClass();
        qv1Var.getClass();
        defpackage.zq3 zq3Var = (defpackage.zq3) this.g.get();
        t04 t04Var = new t04() { // from class: ad4
            @Override // defpackage.t04
            public final void showAd(Context context) {
                x63.a(qv1Var, this, context);
            }
        };
        kj0 kj0Var = (kj0) zq3Var;
        kj0Var.getClass();
        kj0Var.p = t04Var;
        return kj0Var;
    }

    public static final void a(qv1 qv1Var, x63 x63Var, Context context) {
        qv1Var.getClass();
        x63Var.getClass();
        context.getClass();
        MediationRewardedAd mediationRewardedAd = null;
        Activity activity = context instanceof Activity ? (Activity) context : null;
        if (activity != null) {
            context = activity;
        } else {
            Activity activityG = x63Var.e.g();
            if (activityG != null) {
                context = activityG;
            }
        }
        qv1Var.getClass();
        context.getClass();
        MediationRewardedAd mediationRewardedAd2 = qv1Var.e;
        if (mediationRewardedAd2 != null) {
            mediationRewardedAd = mediationRewardedAd2;
        } else {
            vz0.l("rewardedAd");
        }
        mediationRewardedAd.showAd(context);
    }
}
