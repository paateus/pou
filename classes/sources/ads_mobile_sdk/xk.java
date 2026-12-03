package ads_mobile_sdk;

import ads_mobile_sdk.xk;
import android.app.Activity;
import android.content.Context;
import com.google.android.gms.ads.mediation.Adapter;
import com.google.android.gms.ads.mediation.MediationAppOpenAd;
import com.google.android.gms.ads.mediation.MediationAppOpenAdConfiguration;
import com.google.android.libraries.ads.mobile.sdk.common.BaseRequest;
import com.google.android.libraries.ads.mobile.sdk.common.RequestConfiguration;
import com.google.gson.JsonObject;
import defpackage.t04;
import defpackage.y54;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class xk implements y54 {
    public final BaseRequest a;
    public final l43 b;
    public final Context c;
    public final f0 d;
    public final hm0 e;
    public final defpackage.kj3 f;

    public xk(BaseRequest baseRequest, l43 l43Var, Context context, f0 f0Var, hm0 hm0Var, defpackage.vl3 vl3Var) {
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
        MediationAppOpenAdConfiguration mediationAppOpenAdConfiguration = new MediationAppOpenAdConfiguration(context, com.google.android.gms.ads.RequestConfiguration.MAX_AD_CONTENT_RATING_UNSPECIFIED, defpackage.ir3.b(jsonObject), defpackage.ir3.a(baseRequest, qv1Var.a), requestConfigurationA.j(context), null, requestConfigurationA.g().d(), requestConfigurationA.h().d(), defpackage.ir3.d(jsonObject, requestConfigurationA), com.google.android.gms.ads.RequestConfiguration.MAX_AD_CONTENT_RATING_UNSPECIFIED);
        jv1 jv1Var = new jv1(qv1Var);
        do3Var.getClass();
        hm0Var.getClass();
        adapter.loadAppOpenAd(mediationAppOpenAdConfiguration, new wv1(hm0Var, do3Var, jv1Var));
    }

    @Override // defpackage.y54
    public final defpackage.wv3 a(ec3 ec3Var, i2 i2Var, final qv1 qv1Var) {
        ec3Var.getClass();
        i2Var.getClass();
        qv1Var.getClass();
        defpackage.wv3 wv3Var = (defpackage.wv3) this.f.get();
        t04 t04Var = new t04() { // from class: hd4
            @Override // defpackage.t04
            public final void showAd(Context context) {
                xk.a(qv1Var, this, context);
            }
        };
        cj0 cj0Var = (cj0) wv3Var;
        cj0Var.getClass();
        cj0Var.p = t04Var;
        return cj0Var;
    }

    public static final void a(qv1 qv1Var, xk xkVar, Context context) {
        qv1Var.getClass();
        xkVar.getClass();
        context.getClass();
        MediationAppOpenAd mediationAppOpenAd = null;
        Activity activity = context instanceof Activity ? (Activity) context : null;
        if (activity != null) {
            context = activity;
        } else {
            Activity activityG = xkVar.d.g();
            if (activityG != null) {
                context = activityG;
            }
        }
        qv1Var.getClass();
        context.getClass();
        MediationAppOpenAd mediationAppOpenAd2 = qv1Var.f;
        if (mediationAppOpenAd2 != null) {
            mediationAppOpenAd = mediationAppOpenAd2;
        } else {
            vz0.l("appOpenAd");
        }
        mediationAppOpenAd.showAd(context);
    }
}
