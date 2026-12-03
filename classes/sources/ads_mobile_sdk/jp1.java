package ads_mobile_sdk;

import ads_mobile_sdk.jp1;
import android.app.Activity;
import android.content.Context;
import com.google.android.gms.ads.mediation.MediationInterstitialAd;
import com.google.android.gms.ads.mediation.MediationInterstitialAdConfiguration;
import com.google.android.gms.ads.mediation.rtb.RtbAdapter;
import com.google.android.libraries.ads.mobile.sdk.common.BaseRequest;
import com.google.android.libraries.ads.mobile.sdk.common.RequestConfiguration;
import defpackage.t04;
import defpackage.y54;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class jp1 implements y54 {
    public final BaseRequest a;
    public final l43 b;
    public final Context c;
    public final f0 d;
    public final hm0 e;
    public final defpackage.kj3 f;

    public jp1(BaseRequest baseRequest, l43 l43Var, Context context, f0 f0Var, hm0 hm0Var, defpackage.vl3 vl3Var) {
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
        u83 u83Var = (u83) du3Var;
        ec3Var.getClass();
        i2Var.getClass();
        u83Var.getClass();
        do3Var.getClass();
        Context contextG = this.d.g();
        if (contextG == null) {
            contextG = this.c;
        }
        Context context = contextG;
        BaseRequest baseRequest = this.a;
        RequestConfiguration requestConfigurationA = this.b.a();
        hm0 hm0Var = this.e;
        u83Var.getClass();
        context.getClass();
        baseRequest.getClass();
        requestConfigurationA.getClass();
        i2Var.getClass();
        do3Var.getClass();
        hm0Var.getClass();
        RtbAdapter rtbAdapter = u83Var.b;
        MediationInterstitialAdConfiguration mediationInterstitialAdConfiguration = new MediationInterstitialAdConfiguration(context, i2Var.r, defpackage.ir3.b(i2Var.c), defpackage.ir3.a(baseRequest, u83Var.a), requestConfigurationA.j(context), null, requestConfigurationA.g().d(), requestConfigurationA.h().d(), defpackage.ir3.d(i2Var.c, requestConfigurationA), com.google.android.gms.ads.RequestConfiguration.MAX_AD_CONTENT_RATING_UNSPECIFIED);
        p83 p83Var = new p83(u83Var);
        do3Var.getClass();
        hm0Var.getClass();
        rtbAdapter.loadRtbInterstitialAd(mediationInterstitialAdConfiguration, new aw1(hm0Var, do3Var, p83Var));
    }

    @Override // defpackage.y54
    public final defpackage.q24 a(ec3 ec3Var, i2 i2Var, final u83 u83Var) {
        ec3Var.getClass();
        i2Var.getClass();
        u83Var.getClass();
        defpackage.q24 q24Var = (defpackage.q24) this.f.get();
        t04 t04Var = new t04() { // from class: ou3
            @Override // defpackage.t04
            public final void showAd(Context context) {
                jp1.a(u83Var, this, context);
            }
        };
        gj0 gj0Var = (gj0) q24Var;
        gj0Var.getClass();
        gj0Var.p = t04Var;
        return gj0Var;
    }

    public static final void a(u83 u83Var, jp1 jp1Var, Context context) {
        u83Var.getClass();
        jp1Var.getClass();
        context.getClass();
        MediationInterstitialAd mediationInterstitialAd = null;
        Activity activity = context instanceof Activity ? (Activity) context : null;
        if (activity != null) {
            context = activity;
        } else {
            Activity activityG = jp1Var.d.g();
            if (activityG != null) {
                context = activityG;
            }
        }
        u83Var.getClass();
        context.getClass();
        synchronized (u83Var) {
            MediationInterstitialAd mediationInterstitialAd2 = u83Var.e;
            if (mediationInterstitialAd2 != null) {
                mediationInterstitialAd = mediationInterstitialAd2;
            } else {
                vz0.l("interstitialAd");
            }
            mediationInterstitialAd.showAd(context);
            j03 j03Var = j03.a;
        }
    }
}
