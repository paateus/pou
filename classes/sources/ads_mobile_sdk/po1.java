package ads_mobile_sdk;

import ads_mobile_sdk.po1;
import android.app.Activity;
import android.content.Context;
import com.google.android.gms.ads.mediation.Adapter;
import com.google.android.gms.ads.mediation.MediationInterstitialAd;
import com.google.android.gms.ads.mediation.MediationInterstitialAdConfiguration;
import com.google.android.libraries.ads.mobile.sdk.common.BaseRequest;
import com.google.android.libraries.ads.mobile.sdk.common.RequestConfiguration;
import com.google.gson.JsonObject;
import defpackage.t04;
import defpackage.y54;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class po1 implements y54 {
    public final BaseRequest a;
    public final l43 b;
    public final Context c;
    public final f0 d;
    public final hm0 e;
    public final defpackage.kj3 f;

    public po1(BaseRequest baseRequest, l43 l43Var, Context context, f0 f0Var, hm0 hm0Var, defpackage.vl3 vl3Var) {
        baseRequest.getClass();
        l43Var.getClass();
        context.getClass();
        f0Var.getClass();
        hm0Var.getClass();
        vl3Var.getClass();
        this.a = baseRequest;
        this.b = l43Var;
        this.c = context;
        this.d = f0Var;
        this.e = hm0Var;
        this.f = vl3Var;
    }

    @Override // defpackage.y54
    public final void a(ec3 ec3Var, i2 i2Var, defpackage.du3 du3Var, do3 do3Var) {
        qv1 qv1Var = (qv1) du3Var;
        ec3Var.getClass();
        i2Var.getClass();
        qv1Var.getClass();
        do3Var.getClass();
        Context contextG = this.d.g();
        if (contextG == null) {
            contextG = this.c;
        }
        Context context = contextG;
        BaseRequest baseRequest = this.a;
        RequestConfiguration requestConfigurationA = this.b.a();
        JsonObject jsonObject = i2Var.c;
        hm0 hm0Var = this.e;
        qv1Var.getClass();
        context.getClass();
        baseRequest.getClass();
        requestConfigurationA.getClass();
        jsonObject.getClass();
        do3Var.getClass();
        hm0Var.getClass();
        Adapter adapter = qv1Var.a;
        MediationInterstitialAdConfiguration mediationInterstitialAdConfiguration = new MediationInterstitialAdConfiguration(context, com.google.android.gms.ads.RequestConfiguration.MAX_AD_CONTENT_RATING_UNSPECIFIED, defpackage.ir3.b(jsonObject), defpackage.ir3.a(baseRequest, qv1Var.a), requestConfigurationA.j(context), null, requestConfigurationA.g().d(), requestConfigurationA.h().d(), defpackage.ir3.d(jsonObject, requestConfigurationA), com.google.android.gms.ads.RequestConfiguration.MAX_AD_CONTENT_RATING_UNSPECIFIED);
        lv1 lv1Var = new lv1(qv1Var);
        do3Var.getClass();
        hm0Var.getClass();
        adapter.loadInterstitialAd(mediationInterstitialAdConfiguration, new aw1(hm0Var, do3Var, lv1Var));
    }

    @Override // defpackage.y54
    public final defpackage.q24 a(ec3 ec3Var, i2 i2Var, final qv1 qv1Var) {
        ec3Var.getClass();
        i2Var.getClass();
        qv1Var.getClass();
        defpackage.q24 q24Var = (defpackage.q24) this.f.get();
        t04 t04Var = new t04() { // from class: r34
            @Override // defpackage.t04
            public final void showAd(Context context) {
                po1.a(qv1Var, this, context);
            }
        };
        gj0 gj0Var = (gj0) q24Var;
        gj0Var.getClass();
        gj0Var.p = t04Var;
        return gj0Var;
    }

    public static final void a(qv1 qv1Var, po1 po1Var, Context context) {
        qv1Var.getClass();
        po1Var.getClass();
        context.getClass();
        MediationInterstitialAd mediationInterstitialAd = null;
        Activity activity = context instanceof Activity ? (Activity) context : null;
        if (activity != null) {
            context = activity;
        } else {
            Activity activityG = po1Var.d.g();
            if (activityG != null) {
                context = activityG;
            }
        }
        qv1Var.getClass();
        context.getClass();
        MediationInterstitialAd mediationInterstitialAd2 = qv1Var.d;
        if (mediationInterstitialAd2 != null) {
            mediationInterstitialAd = mediationInterstitialAd2;
        } else {
            vz0.l("interstitialAd");
        }
        mediationInterstitialAd.showAd(context);
    }
}
