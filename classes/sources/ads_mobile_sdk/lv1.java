package ads_mobile_sdk;

import com.google.android.gms.ads.mediation.MediationInterstitialAd;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class lv1 extends t71 implements nm0 {
    public final /* synthetic */ qv1 a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public lv1(qv1 qv1Var) {
        super(1);
        this.a = qv1Var;
    }

    public final Object invoke(Object obj) {
        j03 j03Var;
        MediationInterstitialAd mediationInterstitialAd = (MediationInterstitialAd) obj;
        mediationInterstitialAd.getClass();
        qv1 qv1Var = this.a;
        synchronized (qv1Var) {
            mediationInterstitialAd.getClass();
            qv1Var.d = mediationInterstitialAd;
            j03Var = j03.a;
        }
        return j03Var;
    }
}
