package ads_mobile_sdk;

import ads_mobile_sdk.ro1;
import android.content.Context;
import com.google.android.gms.ads.mediation.MediationInterstitialAdapter;
import com.google.android.libraries.ads.mobile.sdk.common.BaseRequest;
import defpackage.t04;
import defpackage.y54;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class ro1 implements y54 {
    public final BaseRequest a;
    public final l43 b;
    public final Context c;
    public final f0 d;
    public final hm0 e;
    public final defpackage.kj3 f;

    public ro1(BaseRequest baseRequest, l43 l43Var, Context context, f0 f0Var, hm0 hm0Var, defpackage.vl3 vl3Var) {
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
        rc2 rc2Var = (rc2) du3Var;
        ec3Var.getClass();
        i2Var.getClass();
        rc2Var.getClass();
        do3Var.getClass();
        Context contextG = this.d.g();
        if (contextG == null) {
            contextG = this.c;
        }
        rc2Var.a(contextG, this.a, this.b.a(), i2Var.c, do3Var, this.e);
    }

    @Override // defpackage.y54
    public final defpackage.q24 a(ec3 ec3Var, i2 i2Var, final rc2 rc2Var) {
        ec3Var.getClass();
        i2Var.getClass();
        rc2Var.getClass();
        defpackage.q24 q24Var = (defpackage.q24) this.f.get();
        t04 t04Var = new t04() { // from class: g64
            @Override // defpackage.t04
            public final void showAd(Context context) {
                ro1.a(rc2Var, context);
            }
        };
        gj0 gj0Var = (gj0) q24Var;
        gj0Var.getClass();
        gj0Var.p = t04Var;
        return gj0Var;
    }

    public static final void a(rc2 rc2Var, Context context) {
        rc2Var.getClass();
        context.getClass();
        MediationInterstitialAdapter mediationInterstitialAdapter = rc2Var.d;
        if (mediationInterstitialAdapter == null) {
            vz0.l("interstitialAd");
            mediationInterstitialAdapter = null;
        }
        mediationInterstitialAdapter.showInterstitial();
    }
}
