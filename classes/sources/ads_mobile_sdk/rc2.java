package ads_mobile_sdk;

import android.content.Context;
import android.view.View;
import com.google.android.gms.ads.AdError;
import com.google.android.gms.ads.mediation.MediationAdapter;
import com.google.android.gms.ads.mediation.MediationBannerAdapter;
import com.google.android.gms.ads.mediation.MediationInterstitialAdapter;
import com.google.android.gms.ads.mediation.MediationNativeAdapter;
import com.google.android.libraries.ads.mobile.sdk.banner.AdSize;
import com.google.android.libraries.ads.mobile.sdk.common.BaseRequest;
import com.google.android.libraries.ads.mobile.sdk.common.RequestConfiguration;
import com.google.android.libraries.ads.mobile.sdk.nativead.NativeRequest;
import com.google.gson.JsonObject;
import defpackage.c34;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class rc2 implements defpackage.du3 {
    public final MediationAdapter a;
    public View b;
    public c34 c;
    public MediationInterstitialAdapter d;

    public rc2(MediationAdapter mediationAdapter) {
        mediationAdapter.getClass();
        this.a = mediationAdapter;
    }

    public final void a(Context context, AdSize adSize, BaseRequest baseRequest, RequestConfiguration requestConfiguration, JsonObject jsonObject, defpackage.ch3 ch3Var, hm0 hm0Var) {
        context.getClass();
        adSize.getClass();
        baseRequest.getClass();
        requestConfiguration.getClass();
        jsonObject.getClass();
        ch3Var.getClass();
        hm0Var.getClass();
        if (this.a instanceof MediationBannerAdapter) {
            ((MediationBannerAdapter) this.a).requestBannerAd(context, new nc2(hm0Var, (do3) ch3Var, this), defpackage.ir3.b(jsonObject), defpackage.et3.a(adSize.g(), adSize.d(), adSize.c(), adSize.i(), adSize.k(), adSize.d()), new hv1(baseRequest.x(), requestConfiguration.j(context), requestConfiguration.g().d(), requestConfiguration.h().d(), defpackage.ir3.d(jsonObject, requestConfiguration)), defpackage.ir3.a(baseRequest, this.a));
            return;
        }
        ((do3) ch3Var).a(new AdError(0, "Failed to cast " + this.a.getClass().getCanonicalName() + " to " + MediationBannerAdapter.class.getCanonicalName() + ". Does " + this.a.getClass().getCanonicalName() + " implement " + MediationBannerAdapter.class.getCanonicalName() + "?", AdError.GOOGLE_MOBILE_ADS_DOMAIN));
    }

    public final void a(Context context, BaseRequest baseRequest, RequestConfiguration requestConfiguration, JsonObject jsonObject, defpackage.ch3 ch3Var, hm0 hm0Var) {
        context.getClass();
        baseRequest.getClass();
        requestConfiguration.getClass();
        jsonObject.getClass();
        ch3Var.getClass();
        hm0Var.getClass();
        if (!(this.a instanceof MediationInterstitialAdapter)) {
            ((do3) ch3Var).a(new AdError(0, "Failed to cast " + this.a.getClass().getCanonicalName() + " to " + MediationInterstitialAdapter.class.getCanonicalName() + ". Does " + this.a.getClass().getCanonicalName() + " implement " + MediationInterstitialAdapter.class.getCanonicalName() + "?", AdError.GOOGLE_MOBILE_ADS_DOMAIN));
            return;
        }
        ((MediationInterstitialAdapter) this.a).requestInterstitialAd(context, new oc2(hm0Var, (do3) ch3Var, this), defpackage.ir3.b(jsonObject), new hv1(baseRequest.x(), requestConfiguration.j(context), requestConfiguration.g().d(), requestConfiguration.h().d(), defpackage.ir3.d(jsonObject, requestConfiguration)), defpackage.ir3.a(baseRequest, this.a));
    }

    public final void a(Context context, BaseRequest baseRequest, NativeRequest nativeRequest, RequestConfiguration requestConfiguration, JsonObject jsonObject, defpackage.ch3 ch3Var, hm0 hm0Var) {
        context.getClass();
        baseRequest.getClass();
        nativeRequest.getClass();
        requestConfiguration.getClass();
        jsonObject.getClass();
        ch3Var.getClass();
        hm0Var.getClass();
        if (!(this.a instanceof MediationNativeAdapter)) {
            ((do3) ch3Var).a(new AdError(0, "Failed to cast " + this.a.getClass().getCanonicalName() + " to " + MediationNativeAdapter.class.getCanonicalName() + ". Does " + this.a.getClass().getCanonicalName() + " implement " + MediationNativeAdapter.class.getCanonicalName() + "?", AdError.GOOGLE_MOBILE_ADS_DOMAIN));
            return;
        }
        ((MediationNativeAdapter) this.a).requestNativeAd(context, new pc2(hm0Var, (do3) ch3Var, new qc2(this)), defpackage.ir3.b(jsonObject), new a72(baseRequest.x(), requestConfiguration.j(context), requestConfiguration.g().d(), requestConfiguration.h().d(), defpackage.ir3.d(jsonObject, requestConfiguration), defpackage.ir3.c(nativeRequest)), defpackage.ir3.a(baseRequest, this.a));
    }

    @Override // defpackage.du3
    public final Object a(Context context, be beVar, r10 r10Var) {
        return new m01("Old mediation adapters do not implement initialize method.", kk1.a);
    }
}
