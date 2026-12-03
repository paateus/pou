package ads_mobile_sdk;

import com.google.android.gms.ads.AdError;
import com.google.android.gms.ads.mediation.MediationAdLoadCallback;
import com.google.android.gms.ads.mediation.MediationRewardedAd;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class ew1 implements MediationAdLoadCallback {
    public final /* synthetic */ defpackage.ch3 a;
    public final /* synthetic */ nm0 b;
    public final /* synthetic */ hm0 c;

    public ew1(hm0 hm0Var, do3 do3Var, nm0 nm0Var) {
        this.a = do3Var;
        this.b = nm0Var;
        this.c = hm0Var;
    }

    @Override // com.google.android.gms.ads.mediation.MediationAdLoadCallback
    public final void onFailure(String str) {
        str.getClass();
        ((do3) this.a).a(new AdError(0, str, AdError.UNDEFINED_DOMAIN));
    }

    @Override // com.google.android.gms.ads.mediation.MediationAdLoadCallback
    public final Object onSuccess(Object obj) {
        MediationRewardedAd mediationRewardedAd = (MediationRewardedAd) obj;
        mediationRewardedAd.getClass();
        ((do3) this.a).f();
        this.b.invoke(mediationRewardedAd);
        return new dw1(this.c);
    }

    @Override // com.google.android.gms.ads.mediation.MediationAdLoadCallback
    public final void onFailure(AdError adError) {
        adError.getClass();
        ((do3) this.a).a(adError);
    }
}
