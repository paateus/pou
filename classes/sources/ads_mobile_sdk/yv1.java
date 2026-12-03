package ads_mobile_sdk;

import com.google.android.gms.ads.AdError;
import com.google.android.gms.ads.mediation.MediationAdLoadCallback;
import com.google.android.gms.ads.mediation.MediationBannerAd;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class yv1 implements MediationAdLoadCallback {
    public final /* synthetic */ nm0 a;
    public final /* synthetic */ defpackage.ch3 b;
    public final /* synthetic */ hm0 c;

    public yv1(hm0 hm0Var, do3 do3Var, nm0 nm0Var) {
        this.a = nm0Var;
        this.b = do3Var;
        this.c = hm0Var;
    }

    @Override // com.google.android.gms.ads.mediation.MediationAdLoadCallback
    public final void onFailure(String str) {
        str.getClass();
        ((do3) this.b).a(new AdError(0, str, AdError.UNDEFINED_DOMAIN));
    }

    @Override // com.google.android.gms.ads.mediation.MediationAdLoadCallback
    public final Object onSuccess(Object obj) {
        MediationBannerAd mediationBannerAd = (MediationBannerAd) obj;
        mediationBannerAd.getClass();
        this.a.invoke(mediationBannerAd.getView());
        ((do3) this.b).f();
        return new xv1(this.c);
    }

    @Override // com.google.android.gms.ads.mediation.MediationAdLoadCallback
    public final void onFailure(AdError adError) {
        adError.getClass();
        ((do3) this.b).a(adError);
    }
}
