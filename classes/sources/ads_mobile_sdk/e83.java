package ads_mobile_sdk;

import ads_mobile_sdk.e83;
import android.app.Activity;
import android.content.Context;
import com.google.android.gms.ads.mediation.MediationRewardedAd;
import com.google.android.gms.ads.mediation.MediationRewardedAdConfiguration;
import com.google.android.gms.ads.mediation.rtb.RtbAdapter;
import com.google.android.libraries.ads.mobile.sdk.common.BaseRequest;
import com.google.android.libraries.ads.mobile.sdk.common.RequestConfiguration;
import defpackage.t04;
import defpackage.y54;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class e83 implements y54 {
    public final j53 a;
    public final BaseRequest b;
    public final l43 c;
    public final Context d;
    public final f0 e;
    public final hm0 f;
    public final defpackage.kj3 g;

    public e83(j53 j53Var, BaseRequest baseRequest, l43 l43Var, Context context, f0 f0Var, hm0 hm0Var, defpackage.vl3 vl3Var) {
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
        u83 u83Var = (u83) du3Var;
        ec3Var.getClass();
        i2Var.getClass();
        u83Var.getClass();
        do3Var.getClass();
        if (this.a == j53.k) {
            Context context = this.d;
            BaseRequest baseRequest = this.b;
            RequestConfiguration requestConfigurationA = this.c.a();
            hm0 hm0Var = this.f;
            u83Var.getClass();
            context.getClass();
            baseRequest.getClass();
            requestConfigurationA.getClass();
            i2Var.getClass();
            do3Var.getClass();
            hm0Var.getClass();
            RtbAdapter rtbAdapter = u83Var.b;
            MediationRewardedAdConfiguration mediationRewardedAdConfiguration = new MediationRewardedAdConfiguration(context, i2Var.r, defpackage.ir3.b(i2Var.c), defpackage.ir3.a(baseRequest, u83Var.a), requestConfigurationA.j(context), null, requestConfigurationA.g().d(), requestConfigurationA.h().d(), defpackage.ir3.d(i2Var.c, requestConfigurationA), com.google.android.gms.ads.RequestConfiguration.MAX_AD_CONTENT_RATING_UNSPECIFIED);
            s83 s83Var = new s83(u83Var);
            do3Var.getClass();
            hm0Var.getClass();
            rtbAdapter.loadRtbRewardedInterstitialAd(mediationRewardedAdConfiguration, new ew1(hm0Var, do3Var, s83Var));
            return;
        }
        Context contextG = this.e.g();
        if (contextG == null) {
            contextG = this.d;
        }
        Context context2 = contextG;
        BaseRequest baseRequest2 = this.b;
        RequestConfiguration requestConfigurationA2 = this.c.a();
        hm0 hm0Var2 = this.f;
        u83Var.getClass();
        context2.getClass();
        baseRequest2.getClass();
        requestConfigurationA2.getClass();
        i2Var.getClass();
        do3Var.getClass();
        hm0Var2.getClass();
        RtbAdapter rtbAdapter2 = u83Var.b;
        MediationRewardedAdConfiguration mediationRewardedAdConfiguration2 = new MediationRewardedAdConfiguration(context2, i2Var.r, defpackage.ir3.b(i2Var.c), defpackage.ir3.a(baseRequest2, u83Var.a), requestConfigurationA2.j(context2), null, requestConfigurationA2.g().d(), requestConfigurationA2.h().d(), defpackage.ir3.d(i2Var.c, requestConfigurationA2), com.google.android.gms.ads.RequestConfiguration.MAX_AD_CONTENT_RATING_UNSPECIFIED);
        t83 t83Var = new t83(u83Var);
        do3Var.getClass();
        hm0Var2.getClass();
        rtbAdapter2.loadRtbRewardedAd(mediationRewardedAdConfiguration2, new ew1(hm0Var2, do3Var, t83Var));
    }

    @Override // defpackage.y54
    public final defpackage.zq3 a(ec3 ec3Var, i2 i2Var, final u83 u83Var) {
        ec3Var.getClass();
        i2Var.getClass();
        u83Var.getClass();
        defpackage.zq3 zq3Var = (defpackage.zq3) this.g.get();
        t04 t04Var = new t04() { // from class: pm3
            @Override // defpackage.t04
            public final void showAd(Context context) {
                e83.a(u83Var, this, context);
            }
        };
        kj0 kj0Var = (kj0) zq3Var;
        kj0Var.getClass();
        kj0Var.p = t04Var;
        return kj0Var;
    }

    public static final void a(u83 u83Var, e83 e83Var, Context context) {
        u83Var.getClass();
        e83Var.getClass();
        context.getClass();
        MediationRewardedAd mediationRewardedAd = null;
        Activity activity = context instanceof Activity ? (Activity) context : null;
        if (activity != null) {
            context = activity;
        } else {
            Activity activityG = e83Var.e.g();
            if (activityG != null) {
                context = activityG;
            }
        }
        u83Var.getClass();
        context.getClass();
        synchronized (u83Var) {
            MediationRewardedAd mediationRewardedAd2 = u83Var.f;
            if (mediationRewardedAd2 != null) {
                mediationRewardedAd = mediationRewardedAd2;
            } else {
                vz0.l("rewardedAd");
            }
            mediationRewardedAd.showAd(context);
            j03 j03Var = j03.a;
        }
    }
}
